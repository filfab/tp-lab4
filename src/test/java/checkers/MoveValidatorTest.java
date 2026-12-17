package checkers;

import org.junit.jupiter.api.Test;
import checkers.logic.MoveValidator;
import checkers.model.*;

import static org.junit.jupiter.api.Assertions.*;

class MoveValidatorTest {
    private final MoveValidator validator = new MoveValidator();

    @Test
    void allowsWhiteForwardMove() {
        Board board = new Board();
        assertTrue(validator.isValid(board, Move.parse("A3-B4"), PlayerColor.WHITE));
    }

    @Test
    void rejectsWhiteBackwardMove() {
        Board board = new Board();
        assertFalse(validator.isValid(board, Move.parse("A3-B2"), PlayerColor.WHITE));
    }

    @Test
    void rejectsMoveToOccupiedSquare() {
        Board board = new Board();
        assertFalse(validator.isValid(board, Move.parse("A3-B4"), PlayerColor.BLACK));
    }

    @Test
    void allowsSingleCaptureInEitherDirection() {
        Board board = new Board();
        board.movePiece(Position.fromNotation("B6"), Position.fromNotation("C5"));
        board.movePiece(Position.fromNotation("A3"), Position.fromNotation("B4"));
        assertTrue(validator.isValid(board, Move.parse("C5-A3"), PlayerColor.BLACK));
    }

    @Test
    void rejectsCaptureOfOwnPiece() {
        Board board = new Board();
        board.movePiece(Position.fromNotation("C3"), Position.fromNotation("B4"));
        board.getField(Position.fromNotation("A5")).setPiece(new Piece(PlayerColor.WHITE));
        assertFalse(validator.isValid(board, Move.parse("A5-C3"), PlayerColor.WHITE));
    }
}
