package checkers.logic;

import checkers.model.*;

public final class MoveValidator {

    public boolean isValid(Board board, Move move, PlayerColor movingColor) {
        if (board == null || move == null || movingColor == null) return false;

        Position from = move.from();
        Position to = move.to();

        if (!from.isDarkSquare() || !to.isDarkSquare()) return false;
        Piece movingPiece = board.getPiece(from);
        if (movingPiece == null || movingPiece.getColor() != movingColor) return false;
        if (!board.isEmpty(to)) return false;

        int rowDiff = to.row() - from.row();
        int colDiff = to.column() - from.column();

        // Zwykły ruch: jedno pole po przekątnej do przodu.
        if (Math.abs(rowDiff) == 1 && Math.abs(colDiff) == 1) {
            return Integer.signum(rowDiff) == movingColor.forwardDirection();
        }

        // Pojedyncze bicie: przeskok o dwa pola po przekątnej.
        if (Math.abs(rowDiff) == 2 && Math.abs(colDiff) == 2) {
            Position middle = new Position(
                    (from.row() + to.row()) / 2,
                    (from.column() + to.column()) / 2
            );
            Piece jumped = board.getPiece(middle);
            return jumped != null && jumped.getColor() != movingColor;
        }

        return false;
    }
}
