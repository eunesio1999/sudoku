package model;

/**
 * Representa uma célula individual do tabuleiro Sudoku.
 *
 * Conceitos: Encapsulamento — todos os atributos são privados,
 * acessados apenas via getters/setters.
 */
public class Cell {

    private Integer actual;   // valor atual inserido pelo jogador (null = vazio)
    private Integer expected; // valor correto da solução
    private boolean fixed;    // true = célula dada pelo puzzle (não editável)

    public Cell(Integer expected, boolean fixed) {
        this.expected = expected;
        this.fixed    = fixed;
        this.actual   = fixed ? expected : null; // células fixas já têm valor
    }

    // ─── Getters ──────────────────────────────────────────────────────────────

    public Integer getActual()   { return actual; }
    public Integer getExpected() { return expected; }
    public boolean isFixed()     { return fixed; }
    public boolean isEmpty()     { return actual == null; }

    public boolean isCorrect() {
        return actual != null && actual.equals(expected);
    }

    // ─── Mutação ──────────────────────────────────────────────────────────────

    /**
     * Define o valor atual da célula.
     * Retorna false se a célula for fixa (não permite alteração).
     */
    public boolean setActual(int value) {
        if (fixed) return false;
        this.actual = value;
        return true;
    }

    /** Limpa o valor atual (apenas células não fixas). */
    public boolean clear() {
        if (fixed) return false;
        this.actual = null;
        return true;
    }

    @Override
    public String toString() {
        if (actual == null) return " ";
        return String.valueOf(actual);
    }
}
