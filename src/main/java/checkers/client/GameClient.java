package checkers.client;

import java.io.IOException;
import java.util.Scanner;

public final class GameClient {
    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : "localhost";
        int port = args.length > 1 ? Integer.parseInt(args[1]) : 5000;

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Podaj nazwę gracza: ");
            String name = scanner.nextLine().trim();
            if (name.isBlank()) name = "Gracz";

            NetworkClient networkClient = new NetworkClient(host, port, name);
            new ConsoleUI(networkClient).start();
        } catch (IOException e) {
            System.err.println("Nie można połączyć się z serwerem: " + e.getMessage());
        }
    }
}
