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
    }
}