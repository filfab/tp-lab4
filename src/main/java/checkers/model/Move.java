package checkers.model;

import java.util.Objects;

public record Move(Position from, Position to) {
    public Move {
        Objects.requireNonNull(from);
        Objects.requireNonNull(to);
    }

    public static Move parse(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Brak ruchu.");
        }
        String[] parts = input.trim().toUpperCase().split("\\s*-\\s*");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Oczekiwany format ruchu: A3-B4");
        }
        return new Move(Position.fromNotation(parts[0]), Position.fromNotation(parts[1]));
    }

    @Override
    public String toString() {
        return from.toNotation() + "-" + to.toNotation();
    }
}
