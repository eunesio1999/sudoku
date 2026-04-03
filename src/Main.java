import controller.GameController;
import controller.InputParser;
import model.Board;
import model.Cell;
import java.util.List;

/**
 * Ponto de entrada do jogo Sudoku — versão terminal (DIO).
 *
 * Como executar:
 *   javac -d out -sourcepath src $(find src -name "*.java")
 *   java -cp out Main [81 argumentos no formato "col,row;value,fixed"]
 *
 * Exemplo de argumento:
 *   0,0;4,false  →  coluna 0, linha 0, valor 4, editável
 *   2,0;9,true   →  coluna 2, linha 0, valor 9, FIXO
 */
public class Main {

    public static void main(String[] args) {

        // ─── Carrega o tabuleiro via argumentos ───────────────────────────────
        List<List<Cell>> grid = InputParser.parse(args);

        if (grid == null) {
            System.err.println("""
                ╔══════════════════════════════════════════════════════╗
                ║  ERRO: Forneça exatamente 81 argumentos no formato:  ║
                ║  col,row;value,fixed                                  ║
                ║  Exemplo:  0,0;4,false 1,0;7,false ...               ║
                ╚══════════════════════════════════════════════════════╝
                """);
            System.exit(1);
        }

        // ─── Inicia o jogo ────────────────────────────────────────────────────
        Board          board      = new Board(grid);
        GameController controller = new GameController(board);
        controller.run();
    }
}
