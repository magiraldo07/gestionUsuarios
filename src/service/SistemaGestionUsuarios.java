package service;

import model.Historial;
import model.Rol;
import model.Usuario;

/**
 * Servicio principal que maneja las operaciones relacionadas con los usuarios,
 * incluyendo su creación, búsqueda, actualización, eliminación y autenticación.
 */
public class SistemaGestionUsuarios {
    // Arreglo de usuarios este arreglo representa los usuarios
    private Usuario[] usuarios;
    // se encarga de crear un maximo de usuarios que en este caso son 50
    private int MAX_USUARIOS = 50;
    private int cantidadUsuarios = 0;
    private Historial historial;

    /** Crea un sistema de gestión vacío con capacidad máxima de 50 usuarios. */
    public SistemaGestionUsuarios() {
        this.usuarios = new Usuario[MAX_USUARIOS];
        this.historial = new Historial();
    }

    /**
     * Agrega un usuario al sistema si hay espacio disponible.
     * 
     * @param usuario usuario a agregar
     */
    public void addUsuario(Usuario usuario) {
        for (int i = 0; i < cantidadUsuarios; i++) {
            if (usuarios[i].getId() == usuario.getId() ||
                    usuarios[i].getNombreUsuario().equalsIgnoreCase(usuario.getNombreUsuario())) {
                System.out.println("Error: Usuario con mismo ID o Nombre de usuario ya existe.");
            }
        }

        if (cantidadUsuarios < MAX_USUARIOS) {
            usuarios[cantidadUsuarios++] = usuario;
            System.out.println("Usuario agregado exitosamente " + usuario.getNombre());
            historial.registrarAccion("Se creó usuario " + usuario.getNombreUsuario(), usuario);
        } else {
            System.out.println("No hay más espacios para agregar usuarios");
        }
    }

    /**
     * Busca un usuario por su nombre de usuario.
     * 
     * @param nombreUsuario nombre de usuario a buscar
     * @return el usuario si existe, null en caso contrario
     */
    public Usuario buscarUsuarioUsername(String nombreUsuario) {

        for (int i = 0; i < cantidadUsuarios; i++) {
            if (usuarios[i].getNombreUsuario().equals(nombreUsuario)) {
                return usuarios[i];
            }
        }
        return null; // si no existe
    }

    /**
     * Actualiza el nombre real de un usuario.
     * 
     * @param name      nombre de usuario actual
     * @param nuevoName nuevo nombre a asignar
     */
    public void actualizarNombreUsuario(Usuario solicitante, String name, String nuevoName) {

        Usuario u = buscarUsuarioUsername(name);
        if (u != null) {
            if (solicitante.getRol() == Rol.ADMIN || solicitante.getId() == u.getId()) {
                if (u.cambiarNombre(nuevoName)) {
                    System.out.println("Nombre actualizado correctamente.");
                    historial.registrarAccion("Se actualizó el nombre del usuario " + name, u);
                } else {
                    System.out
                            .println("No se pudo actualizar el nombre. Verifica que no sea vacío o igual al anterior.");
                }
            } else {
                System.out.println("No tienes permisos para actualizar este usuario..");
            }
        } else {
            System.out.println("Usuario no encontrado.");
        }

    }

    /**
     * Actualiza la contraseña de un usuario.
     * 
     * @param cliente       rol del solicitante
     * @param nombreUsuario nombre de usuario al que se le cambia la contraseña
     * @param password      contraseña actual
     * @param nuevaPassword nueva contraseña
     */
    public void actualizarPassword(Usuario solicitante, String nombreUsuario, String password, String nuevaPassword) {
        Usuario u = buscarUsuarioUsername(nombreUsuario);
        if (u != null) {
            if (solicitante.getRol() == Rol.ADMIN || solicitante.getId() == u.getId()) {

                if (u.cambiarContraseña(password, nuevaPassword)) {
                    System.out.println("Contraseña actualizada con éxito.");
                    historial.registrarAccion("Se actualizó la contraseña del usuario " + nombreUsuario, u);
                } else {
                    System.out.println("No se pudo actualizar la contraseña. Verifica los datos.");
                }
            } else {
                System.out.println("Usuario no cuenta con los permisos para editar la contraseña.");
            }
        } else {
            System.out.println("Usuario no encontrado.");
        }
    }

    /**
     * Elimina un usuario del sistema (solo permitido si el solicitante es ADMIN).
     * 
     * @param userAdmin     usuario que intenta eliminar
     * @param nombreUsuario nombre de usuario a eliminar
     */
    public void eliminarUsuario(Usuario userAdmin, String nombreUsuario) {
        if (userAdmin.getRol() != Rol.ADMIN) {
            System.out.println("No tienes permisos para eliminar usuarios.");
            return;
        }

        for (int i = 0; i < cantidadUsuarios; i++) {
            if (usuarios[i].getNombreUsuario().equals(nombreUsuario)) {
                Usuario eliminado = usuarios[i];
                for (int j = i; j < cantidadUsuarios - 1; j++) {
                    usuarios[j] = usuarios[j + 1];
                }
                usuarios[cantidadUsuarios - 1] = null;
                cantidadUsuarios = cantidadUsuarios - 1;

                System.out.println("Usuario eliminado: " + eliminado.getNombre());
                historial.registrarAccion("Se eliminó usuario " + nombreUsuario, eliminado);
                return;
            }
        }
        System.out.println("Usuario no encontrado para eliminar.");
    }

    /** Muestra todos los usuarios registrados en el sistema. */
    public void mostrarUsuarios() {
        System.out.println("Usuarios en el sistema:");
        for (int i = 0; i < cantidadUsuarios; i++) {
            System.out.println(usuarios[i]);
        }
    }

    /**
     * Permite iniciar sesión validando credenciales.
     * 
     * @param nombreUsuario nombre de usuario
     * @param password      contraseña
     * @return el usuario si las credenciales son correctas, null en caso contrario
     */
    public Usuario login(String nombreUsuario, String password) {
        for (int i = 0; i < cantidadUsuarios; i++) {
            Usuario actual = usuarios[i];
            if (actual != null && actual.getNombreUsuario().equals(nombreUsuario)) {
                if (actual.validarPassword(password)) {
                    System.out.println("El inicio de sesion ha sido exitoso: " + actual.getNombre());
                    return actual;
                } else {
                    System.out.println("Contraseña incorrecta");
                    return null;
                }

            }

        }
        System.out.println("El usuario no ha sido encontrado.");
        return null;
    }

    /** Muestra el historial de acciones del sistema. */
    public void mostrarHistorial() {
        historial.displayAcciones();
    }
}
