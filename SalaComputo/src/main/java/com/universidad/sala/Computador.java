package SalaComputo.src.main.java.com.universidad.sala;

public class Computador {
    private int id;
    private boolean disponible;
    private String usuario;

    public Computador(int id) {
        this.id = id;
        this.disponible = true; // Por defecto inicia disponible
        this.usuario = ""; // Sin usuario asignado
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
}
