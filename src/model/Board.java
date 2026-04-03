package model;

import interfaces.Validatable;
import java.util.*;

/**
 * Representa o tabuleiro 9x9 do Sudoku.
 *
 * Conceitos:
 * - Implementa Validatable (Interface)
 * - Encapsulamento da grade e regras
 * - Composição com Cell
 */
public class Board implements Validatable {

    private static final int SIZE = 9;

    // grade[col][row] — mesmo formato dos argumentos da DIO
    private final List<List<Cell>> grid;

    public Board(List<List<Cell>> grid) {
        this.grid = grid;
    }

    // ─── Ações do jogador ─────────────────────────────────────────────────────

    /**
     * Insere um valor numa célula.
     * Retorna false se a célula for fixa ou o índice for inválido.
     */
    public boolean setCell(int col, int row, int value) {
        if (!isInBounds(col, row)) return false;
        return grid.get(col).get(row).setActual(value);
    }

    /**
     * Remove o valor de uma célula.
     * Retorna false se a célula for fixa.
     */
    public boolean clearCell(int col, int row) {
        if (!isInBounds(col, row)) return false;
        return grid.get(col).get(row).clear();
    }

    public Cell getCell(int col, int row) {
        return grid.get(col).get(row);
    }

    // ─── Validação ────────────────────────────────────────────────────────────

    /**
     * Verifica se o tabuleiro atual não tem conflitos visíveis.
     * Implementação da interface Validatable.
     */
    @Override
    public boolean isValid() {
        // Verifica linhas
        for (int row = 0; row < SIZE; row++) {
            Set<Integer> seen = new HashSet<>();
            for (int col = 0; col < SIZE; col++) {
                Integer val = grid.get(col).get(row).getActual();
                if (val != null && !seen.add(val)) return false;
            }
        }
        // Verifica colunas
        for (int col = 0; col < SIZE; col++) {
            Set<Integer> seen = new HashSet<>();
            for (int row = 0; row < SIZE; row++) {
                Integer val = grid.get(col).get(row).getActual();
                if (val != null && !seen.add(val)) return false;
            }
        }
        // Verifica blocos 3x3
        for (int boxCol = 0; boxCol < 3; boxCol++) {
            for (int boxRow = 0; boxRow < 3; boxRow++) {
                Set<Integer> seen = new HashSet<>();
                for (int c = boxCol * 3; c < boxCol * 3 + 3; c++) {
                    for (int r = boxRow * 3; r < boxRow * 3 + 3; r++) {
                        Integer val = grid.get(c).get(r).getActual();
                        if (val != null && !seen.add(val)) return false;
                    }
                }
            }
        }
        return true;
    }

    /**
     * Verifica se todas as células estão corretas e preenchidas.
     * Implementação da interface Validatable.
     */
    @Override
    public boolean isComplete() {
        for (int col = 0; col < SIZE; col++)
            for (int row = 0; row < SIZE; row++)
                if (!grid.get(col).get(row).isCorrect()) return false;
        return true;
    }

    /** Verifica se há alguma célula ainda vazia. */
    public boolean hasEmptyCells() {
        for (int col = 0; col < SIZE; col++)
            for (int row = 0; row < SIZE; row++)
                if (grid.get(col).get(row).isEmpty()) return true;
        return false;
    }

    /** Retorna o status atual do jogo. */
    public GameStatus getStatus() {
        if (isComplete())    return GameStatus.COMPLETE;
        if (hasEmptyCells()) return GameStatus.INCOMPLETE;
        return GameStatus.NON_STARTED;
    }

    /** Reseta todas as células não fixas. */
    public void reset() {
        for (int col = 0; col < SIZE; col++)
            for (int row = 0; row < SIZE; row++)
                grid.get(col).get(row).clear();
    }

    private boolean isInBounds(int col, int row) {
        return col >= 0 && col < SIZE && row >= 0 && row < SIZE;
    }

    public int getSize() { return SIZE; }
    public List<List<Cell>> getGrid() { return grid; }
}
