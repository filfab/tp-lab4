package checkers.game;

import checkers.logic.MoveValidator;
import checkers.model.*;

import java.util.Objects;

public final class Game {
    private final Board board;
    private final MoveValidator validator;
    private PlayerColor currentPlayer;
    private GameStatus status;

    public Game() {
        this(new Board(), new MoveValidator());
    }

    public Game(Board board, MoveValidator validator) {
        this.board = Objects.requireNonNull(board);
        this.validator = Objects.requireNonNull(validator);
        this.currentPlayer = PlayerColor.WHITE;
        this.status = GameStatus.IN_PROGRESS;
    }

    public synchronized boolean makeMove(Move move, PlayerColor player) {
        if (status != GameStatus.IN_PROGRESS || player != currentPlayer) return false;
        if (!validator.isValid(board, move, player)) return false;

        int rowDiff = move.to().row() - move.from().row();
        if (Math.abs(rowDiff) == 2) {
            Position middle = new Position(
                    (move.from().row() + move.to().row()) / 2,
                    (move.from().column() + move.to().column()) / 2
            );
            board.removePiece(middle);
        }

        board.movePiece(move.from(), move.to());
        currentPlayer = currentPlayer.opposite();
        return true;
    }

    public Board getBoard() {
        return board;
    }

    public synchronized PlayerColor getCurrentPlayer() {
        return currentPlayer;
    }

    public GameStatus getStatus() {
        return status;
    }

    public synchronized String stateMessage() {
        return "STATE " + currentPlayer.name() + " " + board.toProtocolString();
    }
}
