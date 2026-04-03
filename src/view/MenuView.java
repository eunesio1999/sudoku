package view;

import interfaces.Printable;

/**
 * Responsável por renderizar os menus no terminal.
 * Implementa Printable (Interface).
 */
public class MenuView implements Printable {

    private static final String RESET  = "\u001B[0m";
    private static final String BOLD   = "\u001B[1m";
    private static final String BLUE   = "\u001B[34m";
    private static final String CYAN   = "\u001B[36m";
    private static final String YELLOW = "\u001B[33m";
    private static final String DIM    = "\u001B[2m";

    @Override
    public void print() {
        printMainMenu();
    }

    public void printMainMenu() {
        System.out.println();
        System.out.println(BOLD + BLUE + "  ┌─────────────────────────────┐" + RESET);
        System.out.println(BOLD + BLUE + "  │         MENU PRINCIPAL      │" + RESET);
        System.out.println(BOLD + BLUE + "  ├─────────────────────────────┤" + RESET);
        System.out.println(BOLD + BLUE + "  │ " + RESET + CYAN  + " 1. " + RESET + "Iniciar novo jogo        " + BOLD + BLUE + "│" + RESET);
        System.out.println(BOLD + BLUE + "  │ " + RESET + CYAN  + " 2. " + RESET + "Inserir número           " + BOLD + BLUE + "│" + RESET);
        System.out.println(BOLD + BLUE + "  │ " + RESET + CYAN  + " 3. " + RESET + "Remover número           " + BOLD + BLUE + "│" + RESET);
        System.out.println(BOLD + BLUE + "  │ " + RESET + CYAN  + " 4. " + RESET + "Verificar status         " + BOLD + BLUE + "│" + RESET);
        System.out.println(BOLD + BLUE + "  │ " + RESET + CYAN  + " 5. " + RESET + "Visualizar tabuleiro     " + BOLD + BLUE + "│" + RESET);
        System.out.println(BOLD + BLUE + "  │ " + RESET + CYAN  + " 6. " + RESET + "Limpar tabuleiro         " + BOLD + BLUE + "│" + RESET);
        System.out.println(BOLD + BLUE + "  │ " + RESET + YELLOW + " 7. " + RESET + "Finalizar jogo           " + BOLD + BLUE + "│" + RESET);
        System.out.println(BOLD + BLUE + "  │ " + RESET + DIM   + " 0. " + RESET + "Sair                     " + BOLD + BLUE + "│" + RESET);
        System.out.println(BOLD + BLUE + "  └─────────────────────────────┘" + RESET);
        System.out.print(BOLD + "  Escolha uma opção: " + RESET);
    }

    public void printSuccess(String msg) {
        System.out.println("\u001B[32m  ✔  " + msg + RESET);
    }

    public void printError(String msg) {
        System.out.println("\u001B[31m  ✘  " + msg + RESET);
    }

    public void printInfo(String msg) {
        System.out.println(CYAN + "  ℹ  " + msg + RESET);
    }

    public void printWin() {
        System.out.println();
        System.out.println("\u001B[32m\u001B[1m" +
            "  ╔══════════════════════════════════╗\n" +
            "  ║  🎉  PARABÉNS! VOCÊ VENCEU!  🎉  ║\n" +
            "  ╚══════════════════════════════════╝" + RESET);
        System.out.println();
    }
}
