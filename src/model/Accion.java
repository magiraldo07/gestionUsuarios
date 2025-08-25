package model;

import java.time.LocalDateTime;

/**
 * Representa una accionn realizada por el usuario en el sistema
 * guarda una descripcion de la accion realizada, la fecha y el usuario que la
 * ejecuto.
 */

public class Accion {
    private String descripcion;
    private LocalDateTime fecha;
    private Usuario usuario;

    /**
     * Crea una nueva accion con la descripcion y el usuario responsable
     * Lafecha se asigna automaticamente al momento ee crear la accion
     * 
     * @param descripcion describe la accion
     * @param usuario     el usuario que la realizo
     */
    public Accion(String descripcion, Usuario usuario) {
        this.descripcion = descripcion;
        this.fecha = LocalDateTime.now(); // genera fecha automática
        this.usuario = usuario;
    }

    @Override
    public String toString() {
        return fecha + " -> " + descripcion + " (por " + usuario.getNombreUsuario() + ")";
    }
}