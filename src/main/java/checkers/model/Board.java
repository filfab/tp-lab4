package checkers.model;

public final class Board {
    public static final int SIZE = 8;
    private final Field[][] fields = new Field[SIZE][SIZE];

    public Board() {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                fields[row][col] = new Field(new Position(row, col));
            }
        }
        initialize();
    }

    public void initialize() {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                fields[row][col].setPiece(null);
                if ((row + col) % 2 == 1) {
                    if (row <= 2) {
                        fields[row][col].setPiece(new Piece(PlayerColor.BLACK));
                    } else if (row >= 5) {
                        fields[row][col].setPiece(new Piece(PlayerColor.WHITE));
                    }
                }
            }
        }
    }

    public Field getField(Position position) {
        return fields[position.row()][position.column()];
    }

    public Piece getPiece(Position position) {
        return getField(position).getPiece();
    }

    public boolean isEmpty(Position position) {
        return getField(position).isEmpty();
    }

    public void movePiece(Position from, Position to) {
        Piece piece = getPiece(from);
        if (piece == null) {
            throw new IllegalStateException("Na polu źródłowym nie ma pionka.");
        }
        getField(to).setPiece(piece);
        getField(from).setPiece(null);
    }

    public void removePiece(Position position) {
        getField(position).setPiece(null);
    }

    public int countPieces(PlayerColor color) {
        int count = 0;
        for (Field[] row : fields) {
            for (Field field : row) {
                Piece piece = field.getPiece();
                if (piece != null && piece.getColor() == color) {
                    count++;
                }
            }
        }
        return count;
    }

    /** 64 znaki w kolejności od górnego lewego pola: '.', 'w', 'b'. */
    public String toProtocolString() {
        StringBuilder result = new StringBuilder(64);
        for (Field[] row : fields) {
            for (Field field : row) {
                Piece piece = field.getPiece();
                result.append(piece == null ? '.' : piece.protocolCode());
            }
        }
        return result.toString();
    }

    public String render() {
        StringBuilder out = new StringBuilder();
        out.append("    A   B   C   D   E   F   G   H\n");
        out.append("  +---+---+---+---+---+---+---+---+\n");
        for (int row = 0; row < SIZE; row++) {
            out.append(8 - row).append(" |");
            for (int col = 0; col < SIZE; col++) {
                Piece piece = fields[row][col].getPiece();
                char symbol = piece == null ? ' ' :
                        (piece.getColor() == PlayerColor.WHITE ? 'W' : 'B');
                out.append(' ').append(symbol).append(" |");
            }
            out.append(' ').append(8 - row).append("\n");
            out.append("  +---+---+---+---+---+---+---+---+\n");
        }
        out.append("    A   B   C   D   E   F   G   H");
        return out.toString();
    }
}
