package controller;

import model.Cell;
import java.util.ArrayList;
import java.util.List;

/**
 * Responsável por interpretar os argumentos da linha de comando
 * e construir a grade de células do tabuleiro.
 *
 * Formato de cada argumento: col,row;value,fixed
 * Exemplo: 0,0;4,false  →  coluna 0, linha 0, valor 4, não fixo
 *
 * Conceitos: Encapsulamento da lógica de parsing
 */
public class InputParser {

    /**
     * Converte os argumentos em uma grade 9x9 de células.
     * Retorna null se os argumentos forem inválidos.
     */
    public static List<List<Cell>> parse(String[] args) {
        if (args == null || args.length != 81) {
            return null;
        }

        // Inicializa grade 9x9: grid[col][row]
        List<List<Cell>> grid = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            List<Cell> col = new ArrayList<>();
            for (int j = 0; j < 9; j++) col.add(null);
            grid.add(col);
        }

        for (String arg : args) {
            try {
                // Formato: "col,row;value,fixed"
                String[] parts    = arg.split(";");
                String[] position = parts[0].split(",");
                String[] data     = parts[1].split(",");

                int     col   = Integer.parseInt(position[0].trim());
                int     row   = Integer.parseInt(position[1].trim());
                int     value = Integer.parseInt(data[0].trim());
                boolean fixed = Boolean.parseBoolean(data[1].trim());

                grid.get(col).set(row, new Cell(value, fixed));
            } catch (Exception e) {
                System.err.println("Argumento inválido: " + arg);
                return null;
            }
        }

        return grid;
    }
}
