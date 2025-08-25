package model;

/**
 * REpresenta el historial de las acciones realizadas en el sistema
 * cada accion incluye fecha,descriocion y un usuario responsable.
 */
public class Historial {
    private static final int MAX_ACCIONES = 100;
    private Accion[] acciones;
    private int cantidadAcciones = 0;

    /** Crea un historial vacio con capacidadd maxima de 100 acciones */
    public Historial() {
        this.acciones = new Accion[MAX_ACCIONES];
    }

    /**
     * Registra una acción en el historial
     * 
     * @param descripcion describe la accion que realizo el usuario
     * @param usuario     el usuario que realizo la accion
     */
    public void registrarAccion(String descripcion, Usuario usuario) {
        if (cantidadAcciones < MAX_ACCIONES) {
            acciones[cantidadAcciones++] = new Accion(descripcion, usuario);
        } else {
            System.out.println("Historial lleno, no se pueden guardar más acciones");
        }
    }

    /**
     * // muestra todas las acciones registradas en el historiak
     */
    public void displayAcciones() {
        System.out.println("Historial de acciones:");
        for (int i = 0; i < cantidadAcciones; i++) {
            System.out.println(acciones[i]);
        }
    }
}
