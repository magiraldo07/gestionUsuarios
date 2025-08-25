package app;

import model.Rol;
import model.Usuario;
import service.SistemaGestionUsuarios;

public class App {
    public static void main(String[] args) throws Exception {
        // sistema de gestion
        SistemaGestionUsuarios sistema = new SistemaGestionUsuarios();

        // creamos usuarios
        Usuario admin = new Usuario(1, "Maria", "magiraldo07", "123456", Rol.ADMIN);
        Usuario estandar = new Usuario(2, "Julian", "julii2002", "12345", Rol.ESTANDAR);
        Usuario estandar2 = new Usuario(3, "Andrea", "andreita01", "1478", Rol.ESTANDAR);

        // agregamos los usuarios
        System.out.println("****Usuarios Agregados");
        sistema.addUsuario(admin);
        sistema.addUsuario(estandar);
        sistema.addUsuario(estandar2);

        // espacio de login
        System.out.println("===Inicio de Sesion===");
        Usuario u1 = sistema.login("magiraldo", "12345");
        if (u1 != null) {
            System.out.println("El usuario logueado es: " + u1);
        }

        // mostramos usuarios
        sistema.mostrarUsuarios();

        // Buscar usuario
        System.out.println("\n=== Buscar ===");
        Usuario buscado = sistema.buscarUsuarioUsername("julii2002");
        if (buscado != null) {
            System.out.println("Usuario encontrado: " + buscado);
        } else {
            System.out.println("Usuario no encontrado.");
        }

        // Actualizar nombre
        System.out.println("\n=== Actualizar nombre de usuario===");
        sistema.actualizarNombreUsuario(admin, "Julian", "Julian Eduardo");

        // actualizar contraseña
        System.out.println("=== Actualizar contraseña");
        sistema.actualizarPassword(estandar, "andreita01", "12345", "54123");

        System.out.println("===Mostrar usuarios nuevamente===");
        sistema.mostrarUsuarios();

        System.out.println("===Eliminar Usuario===");
        sistema.eliminarUsuario(estandar, "julii2002");

        System.out.println("===Mostrar historial===");
        sistema.mostrarHistorial();

    }
}
