package model;

/**
 * Enum que representa os estados possíveis do jogo.
 */
public enum GameStatus {
    NON_STARTED,   // jogo ainda não iniciado
    INCOMPLETE,    // em andamento com erros ou campos vazios
    COMPLETE       // tabuleiro completo e correto
}
