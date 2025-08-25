package model;

/**
 * Representa un usuario del sistema.
 * Contiene información básica como id, nombre, nombre de usuario, contraseña y
 * rol.
 * Además permite validar credenciales y realizar cambios de nombre o
 * contraseña.
 */

public class Usuario {
    private int id;
    private String nombre;
    private String nombreUsuario;
    private String password;
    private Rol rol;

    /**
     * Crea un nuevo usuario con los datos dados.
     *
     * @param id            identificador único del usuario
     * @param nombre        nombre del usuario
     * @param nombreUsuario nombre de usuario único
     * @param password      contraseña asociada
     * @param rol           rol del usuario (ADMIN o ESTANDAR)
     */

    public Usuario(int id, String nombre, String nombreUsuario, String password, Rol rol) {
        this.id = id;
        this.nombre = nombre;
        this.password = password;
        this.rol = rol;
        this.nombreUsuario = nombreUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public int getId() {
        return id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getPassword() {
        return password;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    /**
     * Verifica si la contraseña proporcionada coincide con la del usuario.
     * 
     * @param pass contraseña a validar
     * @return true si coincide, false en caso contrario
     */
    public boolean validarPassword(String pass) {
        return password != null && password.equals(pass);
    }

    /**
     * Cambia la contraseña del usuario si la actual es correcta.
     * 
     * @param password      contraseña actual
     * @param nuevaPassword nueva contraseña a establecer
     * @return true si el cambio fue exitoso, false en caso contrario
     */
    public boolean cambiarContraseña(String password, String nuevaPassword) {
        if (validarPassword(password) && nuevaPassword != null && !nuevaPassword.isEmpty()) {
            this.password = nuevaPassword;
            return true;
        }
        return false;
    }

    /**
     * Cambia el nombre real del usuario
     * 
     * @param nuevoNombre nuevo nombre del usuario
     * @return true si el cambio del nombre fue exitoso, false si es nulo, vacio o
     *         igual al anterior
     */
    public boolean cambiarNombre(String nuevoNombre) {
        if (nuevoNombre != null && !nuevoNombre.isEmpty() && !nuevoNombre.equals(this.nombre)) {
            this.nombre = nuevoNombre;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "El username es: " + nombreUsuario +
                " | Nombre: " + nombre +
                " | Rol: " + rol;
    }

}
