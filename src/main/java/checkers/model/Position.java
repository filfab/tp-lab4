package checkers.model;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public record Position(int row, int column) {
    private static final Pattern NOTATION = Pattern.compile("([A-H])([1-8])");

    public Position {
        if (row < 0 || row > 7 || column < 0 || column > 7) {
            throw new IllegalArgumentException("Pozycja poza planszą.");
        }
    }

    public static Position fromNotation(String notation) {
        if (notation == null) {
            throw new IllegalArgumentException("Brak współrzędnych.");
        }
        Matcher matcher = NOTATION.matcher(notation.trim().toUpperCase(Locale.ROOT));
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Niepoprawne współrzędne: " + notation);
        }
        int column = matcher.group(1).charAt(0) - 'A';
        int rank = Integer.parseInt(matcher.group(2));
        int row = 8 - rank;
        return new Position(row, column);
    }

    public String toNotation() {
        return String.valueOf((char) ('A' + column)) + (8 - row);
    }

    public boolean isDarkSquare() {
        return (row + column) % 2 == 1;
    }
}
