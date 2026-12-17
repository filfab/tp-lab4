package checkers.server;

import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public final class ClientHandler implements Runnable {
    private final Socket socket;
    private final BufferedReader in;
    private final PrintWriter out;
    private GameSession session;
    private String playerName;

    public ClientHandler(Socket socket) throws IOException {
        this.socket = socket;
        this.in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
        this.out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
    }

    public String readJoinName() throws IOException {
        String line = in.readLine();
        if (line == null || !line.startsWith("JOIN ")) {
            throw new IOException("Pierwszy komunikat musi mieć format JOIN nazwa");
        }
        playerName = line.substring(5).trim();
        if (playerName.isBlank()) throw new IOException("Nazwa gracza jest pusta.");
        return playerName;
    }

    public String getPlayerName() { return playerName; }

    public void attach(GameSession session) {
        this.session = session;
    }

    public synchronized void send(String message) {
        out.println(message);
    }

    @Override
    public void run() {
        try {
            String line;
            while ((line = in.readLine()) != null) {
                if (session != null) session.handleMessage(this, line);
            }
        } catch (IOException e) {
            System.out.println("Rozłączono klienta: " + playerName);
        } finally {
            try { socket.close(); } catch (IOException ignored) {}
            if (session != null) session.clientDisconnected(this);
        }
    }

    public void start() {
        Thread thread = new Thread(this, "client-" + playerName);
        thread.start();
    }
}
