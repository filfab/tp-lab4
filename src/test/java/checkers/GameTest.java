package checkers;

import org.junit.jupiter.api.Test;
import checkers.game.Game;
import checkers.model.*;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {
    @Test
    void whiteStartsAndTurnChangesAfterValidMove() {
        Game game = new Game();
        assertEquals(PlayerColor.WHITE, game.getCurrentPlayer());

        assertTrue(game.makeMove(Move.parse("A3-B4"), PlayerColor.WHITE));
        assertEquals(PlayerColor.BLACK, game.getCurrentPlayer());
    }

    @Test
    void invalidMoveDoesNotChangeTurnOrBoard() {
        Game game = new Game();
        String before = game.getBoard().toProtocolString();

        assertFalse(game.makeMove(Move.parse("A3-A4"), PlayerColor.WHITE));
        assertEquals(PlayerColor.WHITE, game.getCurrentPlayer());
        assertEquals(before, game.getBoard().toProtocolString());
    }

    @Test
    void rejectsMoveOutOfTurn() {
        Game game = new Game();
        assertFalse(game.makeMove(Move.parse("B6-A5"), PlayerColor.BLACK));
        assertEquals(PlayerColor.WHITE, game.getCurrentPlayer());
    }
}
