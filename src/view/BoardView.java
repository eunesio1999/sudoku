package view;

import interfaces.Printable;
import model.Board;
import model.Cell;

/**
 * Responsável por renderizar o tabuleiro no terminal.
 *
 * Conceitos:
 * - Implementa Printable (Interface)
 * - Separação entre Model (Board) e View (BoardView)
 */
public class BoardView implements Printable {

    private final Board board;

    // Códigos ANSI para colorir o terminal
    private static final String RESET  = "\u001B[0m";
    private static final String BOLD   = "\u001B[1m";
    private static final String BLUE   = "\u001B[34m";
    private static final String CYAN   = "\u001B[36m";
    private static final String YELLOW = "\u001B[33m";
    private static final String GREEN  = "\u001B[32m";
    private static final String RED    = "\u001B[31m";
    private static final String DIM    = "\u001B[2m";

    public BoardView(Board board) {
        this.board = board;
    }

    @Override
    public void print() {
        System.out.println();
        printHeader();
        printColumnNumbers();
        printSeparator(true);

        for (int row = 0; row < board.getSize(); row++) {
            printRow(row);
            if (row == 2 || row == 5) {
                printSeparator(true);
            } else if (row < 8) {
                printSeparator(false);
            }
        }

        printSeparator(true);
        System.out.println();
    }

    private void printHeader() {
        System.out.println(BOLD + BLUE + "  ╔══════════════════════════════╗" + RESET);
        System.out.println(BOLD + BLUE + "  ║       SUDOKU — DIO           ║" + RESET);
        System.out.println(BOLD + BLUE + "  ╚══════════════════════════════╝" + RESET);
        System.out.println();
    }

    private void printColumnNumbers() {
        System.out.print(DIM + "     ");
        for (int col = 0; col < 9; col++) {
            System.out.print("c" + col);
            if (col == 2 || col == 5) System.out.print("  ");
            else if (col < 8)         System.out.print(" ");
        }
        System.out.println(RESET);
    }

    private void printRow(int row) {
        // número da linha
        System.out.print(DIM + " r" + row + " " + RESET);
        System.out.print(BOLD + BLUE + "│" + RESET);

        for (int col = 0; col < 9; col++) {
            Cell cell = board.getCell(col, row);
            System.out.print(formatCell(cell));

            if (col == 2 || col == 5) {
                System.out.print(BOLD + BLUE + " ║ " + RESET);
            } else if (col < 8) {
                System.out.print(DIM + "│" + RESET);
            }
        }

        System.out.println(BOLD + BLUE + "│" + RESET);
    }

    private String formatCell(Cell cell) {
        if (cell.isEmpty()) return "   ";

        String val = " " + cell.getActual() + " ";

        if (cell.isFixed()) {
            return BOLD + YELLOW + val + RESET; // fixo = amarelo negrito
        } else if (cell.isCorrect()) {
            return GREEN + val + RESET;          // correto = verde
        } else {
            return CYAN + val + RESET;           // digitado = ciano
        }
    }

    private void printSeparator(boolean thick) {
        if (thick) {
            System.out.println(BOLD + BLUE +
                "    ╠═══╪═══╪═══╬═══╪═══╪═══╬═══╪═══╪═══╣" + RESET);
        } else {
            System.out.println(DIM +
                "    ├───┼───┼───┼───┼───┼───┼───┼───┼───┤" + RESET);
        }
    }

    /** Exibe o status de validação atual do tabuleiro. */
    public void printStatus() {
        System.out.println();
        switch (board.getStatus()) {
            case COMPLETE ->
                System.out.println(BOLD + GREEN + "  ✔  Parabéns! Tabuleiro completo e correto!" + RESET);
            case INCOMPLETE -> {
                if (!board.isValid()) {
                    System.out.println(BOLD + RED + "  ✘  Existem conflitos no tabuleiro!" + RESET);
                } else {
                    System.out.println(BOLD + CYAN + "  ◉  Jogo em andamento..." + RESET);
                }
            }
            case NON_STARTED ->
                System.out.println(DIM + "  ○  Jogo não iniciado." + RESET);
        }
        System.out.println();
    }
}
