package interfaces;

/**
 * Interface que define o contrato de validação do Sudoku.
 * Implementada por Board.
 */
public interface Validatable {
    boolean isValid();
    boolean isComplete();
}
