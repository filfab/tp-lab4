package checkers.model;

import java.util.Objects;

public record Player(String name, PlayerColor color) {
    public Player {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nazwa gracza nie może być pusta.");
        }
        Objects.requireNonNull(color);
    }
}
