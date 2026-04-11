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

        // Mostrar el recorrido por columnas
        System.out.println("\nRecorrido por columnas:");
        for (int j = 0; j < matriz[0].length; j++) { // Iterar sobre columnas
            for (int i = 0; i < matriz.length; i++) { // Iterar sobre filas
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println(); // Salto después de cada columna procesada
        }
    }
}

