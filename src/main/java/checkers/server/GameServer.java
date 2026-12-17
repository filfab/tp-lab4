package checkers.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public final class GameServer {
    private final int port;
    private final List<ClientHandler> waitingPlayers = new ArrayList<>();

    public GameServer(int port) {
        this.port = port;
    }

    public void start() throws IOException {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Serwer warcabów uruchomiony na porcie " + port);
            while (true) {
                Socket socket = serverSocket.accept();
                try {
                    ClientHandler client = new ClientHandler(socket);
                    client.readJoinName();
                    pairOrWait(client);
                } catch (IOException e) {
                    System.err.println("Nie udało się przyjąć klienta: " + e.getMessage());
                    try { socket.close(); } catch (IOException ignored) {}
                }
            }
        }
    }

    private synchronized void pairOrWait(ClientHandler client) {
        if (waitingPlayers.isEmpty()) {
            waitingPlayers.add(client);
            client.send("WAITING Oczekiwanie na drugiego gracza...");
            System.out.println(client.getPlayerName() + " oczekuje na przeciwnika.");
        } else {
            ClientHandler first = waitingPlayers.remove(0);
            new GameSession().start(first, client);
        }
    }

    public static void main(String[] args) throws IOException {
        int port = args.length > 0 ? Integer.parseInt(args[0]) : 5000;
        new GameServer(port).start();
    }
}
