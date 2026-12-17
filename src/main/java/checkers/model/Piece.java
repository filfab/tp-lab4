package checkers.model;

import java.util.Objects;

public final class Piece {
    private final PlayerColor color;

    public Piece(PlayerColor color) {
        this.color = Objects.requireNonNull(color);
    }

    public PlayerColor getColor() {
        return color;
    }

    public char protocolCode() {
        return color.protocolCode();
    }
}
