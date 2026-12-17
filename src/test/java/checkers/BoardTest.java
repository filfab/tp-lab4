package checkers;

import org.junit.jupiter.api.Test;
import checkers.model.*;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {
    @Test
    void initializesTwelvePiecesForEachPlayer() {
        Board board = new Board();
        assertEquals(12, board.countPieces(PlayerColor.WHITE));
        assertEquals(12, board.countPieces(PlayerColor.BLACK));
    }

    @Test
    void initializesOnlyDarkSquaresWithPieces() {
        Board board = new Board();
        assertNotNull(board.getPiece(Position.fromNotation("A1")));
        assertNull(board.getPiece(Position.fromNotation("A2")));
        assertNotNull(board.getPiece(Position.fromNotation("B8")));
    }
}
