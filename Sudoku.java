package sudoku;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Sudoku {
    int[][] grid = new int[9][9];

    public void cargarArchivo(String nombre) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(nombre))) {
            for (int i = 0; i < 9; i++) {
                String linea = br.readLine();
                if (linea == null) throw new IOException("Archivo incompleto: falta la línea " + (i+1));
                linea = linea.trim();
                if (linea.length() < 9) throw new IOException("Línea " + (i+1) + " demasiado corta: '" + linea + "'");
                for (int j = 0; j < 9; j++) {
                    char ch = linea.charAt(j);
                    if (ch < '0' || ch > '9') throw new IOException("Carácter inválido en fila " + (i+1) + " columna " + (j+1) + ": '" + ch + "'");
                    grid[i][j] = ch - '0';
                }
            }
            String extra = br.readLine();
            if (extra != null) throw new IOException("Archivo tiene más de 9 líneas (hay contenido extra).");
        }
    }

    public void imprimir() {
    for (int i = 0; i < 9; i++) {

        if (i % 3 == 0) {
            System.out.println("+-------+-------+-------+");
        }

        for (int j = 0; j < 9; j++) {
            if (j % 3 == 0) System.out.print("| ");
            System.out.print(grid[i][j] + " ");
        }

        System.out.println("|");
    }
    System.out.println("+-------+-------+-------+");
}

    public boolean resolver() {
        for (int fila = 0; fila < 9; fila++) {
            for (int col = 0; col < 9; col++) {
                if (grid[fila][col] == 0) {
                    for (int num = 1; num <= 9; num++) {
                        if (valido(fila, col, num)) {
                            grid[fila][col] = num;
                            if (resolver()) return true;
                            grid[fila][col] = 0;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public boolean valido(int fila, int col, int num) {
        for (int i = 0; i < 9; i++) {
            if (grid[fila][i] == num) return false;
            if (grid[i][col] == num) return false;
        }
        int f = (fila / 3) * 3;
        int c = (col / 3) * 3;
        for (int i = f; i < f + 3; i++)
            for (int j = c; j < c + 3; j++)
                if (grid[i][j] == num) return false;
        return true;
    }

public static void main(String[] args) {
    String nombre = args.length > 0 ? args[0] : "sudoku.sdk";
    Sudoku s = new Sudoku();
    System.out.println("== Sudoku cargado ==");
    try {
        s.cargarArchivo(nombre);
        s.imprimir();
        System.out.println("\n== Solucion ==");
        if (s.resolver()) s.imprimir();
        else System.out.println("No tiene solucion");

        System.out.println("\nNombre: Rodrigo Mejia Rocha");
        System.out.println("Matricula: T03028726");

    } catch (IOException e) {
        System.out.println("Error leyendo archivo: " + e.getMessage());
        }
}
}
   