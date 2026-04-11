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

        // Recorrido por filas y cálculo de la suma total
        int sumaTotal = 0;
        System.out.println("Recorrido por filas:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
                sumaTotal += matriz[i][j];
            }
            System.out.println(); // Salto de línea después de cada fila
        }

        System.out.println("\nSuma de todos los elementos: " + sumaTotal);

        // Intercambiar filas
        intercambiarPrimeraYUltima(matriz);

        System.out.println("\nMatriz tras intercambiar primera y última fila:");
        mostrarMatriz(matriz);
    }

    // Función para intercambiar la primera fila por la última
    public static void intercambiarPrimeraYUltima(int[][] matriz) {
        if (matriz.length > 1) {
            int[] temp = matriz[0];
            matriz[0] = matriz[matriz.length - 1];
            matriz[matriz.length - 1] = temp;
        }
    }

    // Función auxiliar para mostrar la matriz
    public static void mostrarMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            for (int elemento : fila) {
                System.out.print(elemento + " ");
            }
            System.out.println();
        }
    }
}