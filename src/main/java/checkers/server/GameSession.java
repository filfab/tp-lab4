package checkers.server;

import checkers.game.Game;
import checkers.model.*;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class GameSession {
    private final Game game = new Game();
    private final Map<ClientHandler, PlayerColor> players = new ConcurrentHashMap<>();
    private boolean started;

    public synchronized void start(ClientHandler white, ClientHandler black) {
        players.put(white, PlayerColor.WHITE);
        players.put(black, PlayerColor.BLACK);
        white.attach(this);
        black.attach(this);
        started = true;

        white.send("START WHITE");
        black.send("START BLACK");
        broadcast(game.stateMessage());
        white.start();
        black.start();
        System.out.println("Rozpoczęto grę: " + white.getPlayerName() + " vs " + black.getPlayerName());
    }

    public synchronized void handleMessage(ClientHandler client, String message) {
        PlayerColor color = players.get(client);
        if (!started || color == null) return;

        if (!message.startsWith("MOVE ")) {
            client.send("ERROR Nieznany komunikat. Użyj MOVE A3-B4");
            return;
        }

        try {
            Move move = Move.parse(message.substring(5));
            if (game.makeMove(move, color)) {
                broadcast("MOVE_ACCEPTED " + move);
                broadcast(game.stateMessage());
            } else {
                client.send("MOVE_REJECTED Niepoprawny ruch lub nie Twoja kolej.");
                client.send(game.stateMessage());
            }
        } catch (IllegalArgumentException ex) {
            client.send("MOVE_REJECTED " + ex.getMessage());
        }
    }

    private void broadcast(String message) {
        for (ClientHandler client : players.keySet()) {
            client.send(message);
        }
    }

    public synchronized void clientDisconnected(ClientHandler client) {
        if (players.containsKey(client)) {
            for (ClientHandler other : players.keySet()) {
                if (other != client) other.send("OPPONENT_DISCONNECTED");
            }
            players.remove(client);
        }
    }
}
