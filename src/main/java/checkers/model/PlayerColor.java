package checkers.model;

public enum PlayerColor {
    WHITE, BLACK;

    public PlayerColor opposite() {
        return this == WHITE ? BLACK : WHITE;
    }

    public int forwardDirection() {
        // Wewnętrzny wiersz 0 odpowiada górnemu rzędowi planszy (8).
        return this == WHITE ? -1 : 1;
    }

    public char protocolCode() {
        return this == WHITE ? 'w' : 'b';
    }
}
