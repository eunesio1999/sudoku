package model;

/**
 * Enum que representa os valores válidos do Sudoku (1-9).
 * Uso de Enum como tipo seguro para valores do tabuleiro.
 */
public enum SudokuNumber {
    ONE(1), TWO(2), THREE(3), FOUR(4), FIVE(5),
    SIX(6), SEVEN(7), EIGHT(8), NINE(9);

    private final int value;

    SudokuNumber(int value) { this.value = value; }

    public int getValue() { return value; }

    public static SudokuNumber fromInt(int v) {
        for (SudokuNumber n : values())
            if (n.value == v) return n;
        throw new IllegalArgumentException("Valor inválido: " + v);
    }

    @Override
    public String toString() { return String.valueOf(value); }
}
