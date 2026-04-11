// Ejercicio: Crear una matriz 3x3 de enteros
// Lenguaje: Java

public class MatrizEjercicio {
    public static void main(String[] args) {
        // Declaración e inicialización de una matriz 3x3
        int[][] matriz = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 }
        };

        // Mostrar la matriz
        System.out.println("Matriz 3x3:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println(); // Salto de línea por cada fila
        }
    }
}
