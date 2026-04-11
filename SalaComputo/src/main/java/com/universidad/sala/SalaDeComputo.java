package SalaComputo.src.main.java.com.universidad.sala;

public class SalaDeComputo {
    private Computador[] equipos;

    public SalaDeComputo(int cantidad) {
        equipos = new Computador[cantidad];
        for (int i = 0; i < cantidad; i++) {
            equipos[i] = new Computador(i + 1); // IDs desde 1
        }
    }

    // Mostrar solo equipos disponibles
    public void mostrarDisponibles() {
        System.out.println("\n--- Equipos Disponibles ---");
        boolean hayDisponibles = false;
        for (Computador pc : equipos) {
            if (pc.isDisponible()) {
                System.out.println("Equipo #" + pc.getId());
                hayDisponibles = true;
            }
        }
        if (!hayDisponibles) {
            System.out.println("No hay equipos disponibles en este momento.");
        }
    }

    // Registrar el uso de un equipo por un usuario
    public void registrarUso(int id, String nombreUsuario) {
        if (id <= 0 || id > equipos.length) {
            System.out.println("Error: El equipo #" + id + " no existe.");
            return;
        }

        Computador pc = equipos[id - 1];
        if (pc.isDisponible()) {
            pc.setDisponible(false);
            pc.setUsuario(nombreUsuario);
            System.out.println("Exito: Equipo #" + id + " asignado a " + nombreUsuario);
        } else {
            System.out.println("Error: El equipo #" + id + " ya esta ocupado por " + pc.getUsuario());
        }
    }
}


