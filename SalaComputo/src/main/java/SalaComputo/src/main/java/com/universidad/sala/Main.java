package SalaComputo.src.main.java.com.universidad.sala;

public class Main {
    public static void main(String[] args) {
        // Inicializar sala con 5 computadores
        SalaDeComputo miSala = new SalaDeComputo(5);

        // 1. Mostrar equipos iniciales
        miSala.mostrarDisponibles();

        // 2. Registrar algunos usos
        miSala.registrarUso(1, "Oscar Mercado");
        miSala.registrarUso(3, "Juan Perez");
        
        // Intentar registrar uno que ya esta ocupado
        miSala.registrarUso(1, "Maria Lopez");

        // 3. Mostrar equipos disponibles despues de los registros
        miSala.mostrarDisponibles();
    }
}

