package controller;

import model.*;
import view.*;
import java.util.Scanner;

/**
 * Controller principal do jogo.
 * Gerencia o loop do menu e as ações do jogador.
 *
 * Conceitos:
 * - Polimorfismo via GameStatus (enum)
 * - Separação de responsabilidades (MVC)
 * - Encapsulamento das ações
 */
public class GameController {

    private Board     board;
    private BoardView boardView;
    private MenuView  menuView;
    private Scanner   scanner;
    private boolean   running;
    private boolean   gameStarted;

    public GameController(Board board) {
        this.board       = board;
        this.boardView   = new BoardView(board);
        this.menuView    = new MenuView();
        this.scanner     = new Scanner(System.in);
        this.running     = true;
        this.gameStarted = false;
    }

    /** Loop principal do jogo. */
    public void run() {
        menuView.printInfo("Tabuleiro carregado com sucesso! Use o menu para jogar.");

        while (running) {
            menuView.printMainMenu();
            String input = scanner.nextLine().trim();

            switch (input) {
                case "1" -> startGame();
                case "2" -> insertNumber();
                case "3" -> removeNumber();
                case "4" -> checkStatus();
                case "5" -> showBoard();
                case "6" -> clearBoard();
                case "7" -> finishGame();
                case "0" -> exit();
                default  -> menuView.printError("Opção inválida. Tente novamente.");
            }
        }
    }

    // ─── Ações do menu ────────────────────────────────────────────────────────

    private void startGame() {
        if (gameStarted) {
            menuView.printError("Jogo já está em andamento. Finalize antes de recomeçar.");
            return;
        }
        gameStarted = true;
        board.reset();
        boardView.print();
        menuView.printSuccess("Jogo iniciado! Boa sorte!");
    }

    private void insertNumber() {
        if (!checkGameStarted()) return;

        try {
            System.out.print("  Coluna (0-8): ");
            int col = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("  Linha   (0-8): ");
            int row = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("  Valor   (1-9): ");
            int val = Integer.parseInt(scanner.nextLine().trim());

            if (col < 0 || col > 8 || row < 0 || row > 8) {
                menuView.printError("Coluna e linha devem estar entre 0 e 8.");
                return;
            }
            if (val < 1 || val > 9) {
                menuView.printError("Valor deve estar entre 1 e 9.");
                return;
            }

            Cell cell = board.getCell(col, row);
            if (cell.isFixed()) {
                menuView.printError("Esta célula é fixa e não pode ser alterada.");
                return;
            }

            board.setCell(col, row, val);
            boardView.print();

            if (!board.isValid()) {
                menuView.printError("Atenção: existem conflitos no tabuleiro!");
            } else {
                menuView.printSuccess("Número inserido com sucesso!");
            }

            if (board.isComplete()) {
                menuView.printWin();
                running = false;
            }

        } catch (NumberFormatException e) {
            menuView.printError("Entrada inválida. Digite apenas números.");
        }
    }

    private void removeNumber() {
        if (!checkGameStarted()) return;

        try {
            System.out.print("  Coluna (0-8): ");
            int col = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("  Linha   (0-8): ");
            int row = Integer.parseInt(scanner.nextLine().trim());

            if (col < 0 || col > 8 || row < 0 || row > 8) {
                menuView.printError("Coluna e linha devem estar entre 0 e 8.");
                return;
            }

            Cell cell = board.getCell(col, row);
            if (cell.isFixed()) {
                menuView.printError("Esta célula é fixa e não pode ser removida.");
                return;
            }
            if (cell.isEmpty()) {
                menuView.printInfo("Célula já está vazia.");
                return;
            }

            board.clearCell(col, row);
            boardView.print();
            menuView.printSuccess("Número removido com sucesso!");

        } catch (NumberFormatException e) {
            menuView.printError("Entrada inválida. Digite apenas números.");
        }
    }

    private void checkStatus() {
        if (!checkGameStarted()) return;
        boardView.print();
        boardView.printStatus();

        long empty   = countEmpty();
        long filled  = 81 - countFixed() - empty;
        long fixed   = countFixed();

        System.out.println("  Células fixas:    " + fixed);
        System.out.println("  Células inseridas: " + filled);
        System.out.println("  Células vazias:   " + empty);
        System.out.println();
    }

    private void showBoard() {
        if (!checkGameStarted()) return;
        boardView.print();
    }

    private void clearBoard() {
        if (!checkGameStarted()) return;
        System.out.print("  Confirma limpar tabuleiro? (s/n): ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        if (confirm.equals("s")) {
            board.reset();
            boardView.print();
            menuView.printSuccess("Tabuleiro limpo! Células fixas mantidas.");
        } else {
            menuView.printInfo("Operação cancelada.");
        }
    }

    private void finishGame() {
        if (!checkGameStarted()) return;

        if (board.isComplete()) {
            menuView.printWin();
        } else if (!board.isValid()) {
            menuView.printError("O tabuleiro tem conflitos. Corrija antes de finalizar.");
            boardView.printStatus();
        } else {
            menuView.printError("O tabuleiro ainda não está completo.");
            boardView.printStatus();
        }
    }

    private void exit() {
        menuView.printInfo("Saindo do jogo. Até logo!");
        running = false;
    }

    // ─── Helpers ──────────────────────────────────────────────────────────────

    private boolean checkGameStarted() {
        if (!gameStarted) {
            menuView.printError("O jogo ainda não foi iniciado. Escolha a opção 1.");
            return false;
        }
        return true;
    }

    private long countEmpty() {
        int count = 0;
        for (int col = 0; col < 9; col++)
            for (int row = 0; row < 9; row++)
                if (board.getCell(col, row).isEmpty()) count++;
        return count;
    }

    private long countFixed() {
        int count = 0;
        for (int col = 0; col < 9; col++)
            for (int row = 0; row < 9; row++)
                if (board.getCell(col, row).isFixed()) count++;
        return count;
    }
}
