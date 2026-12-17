package checkers.client;

import java.io.IOException;
import java.util.Scanner;

public final class ConsoleUI {
    private final NetworkClient client;
    private volatile boolean running = true;

    public ConsoleUI(NetworkClient client) {
        this.client = client;
    }

    public void start() {
        Thread listener = new Thread(this::listen, "server-listener");
        listener.setDaemon(true);
        listener.start();

        System.out.println("Wpisz ruch w formacie A3-B4. Wpisz /quit, aby wyjść.");
        try (Scanner scanner = new Scanner(System.in)) {
            while (running && scanner.hasNextLine()) {
                String input = scanner.nextLine().trim();
                if (input.equalsIgnoreCase("/quit")) {
                    running = false;
                    break;
                }
                if (!input.isBlank()) client.sendMove(input);
            }
        }
        try { client.close(); } catch (IOException ignored) {}
    }

    private void listen() {
        try {
            String message;
            while (running && (message = client.readMessage()) != null) {
                handleServerMessage(message);
            }
        } catch (IOException e) {
            if (running) System.out.println("Utracono połączenie z serwerem.");
        } finally {
            running = false;
        }
    }

    private void handleServerMessage(String message) {
        if (message.startsWith("STATE ")) {
            String[] parts = message.split(" ");
            if (parts.length == 3 && parts[2].length() == 64) {
                System.out.println("\nTura: " + parts[1]);
                printBoard(parts[2]);
            } else {
                System.out.println(message);
            }
        } else if (message.equals("OPPONENT_DISCONNECTED")) {
            System.out.println("Przeciwnik rozłączył się.");
        } else {
            System.out.println(message);
        }
    }

    private void printBoard(String encoded) {
        System.out.println("    A   B   C   D   E   F   G   H");
        System.out.println("  +---+---+---+---+---+---+---+---+");
        for (int row = 0; row < 8; row++) {
            System.out.print((8 - row) + " |");
            for (int col = 0; col < 8; col++) {
                char value = encoded.charAt(row * 8 + col);
                char symbol = value == 'w' ? 'W' : value == 'b' ? 'B' : ' ';
                System.out.print(" " + symbol + " |");
            }
            System.out.println(" " + (8 - row));
            System.out.println("  +---+---+---+---+---+---+---+---+");
        }
        System.out.println("    A   B   C   D   E   F   G   H");
    }
}
