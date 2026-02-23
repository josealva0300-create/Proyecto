package Modulo.Modulo_Usuario;

import java.util.ArrayList;
import java.util.List;


public class Tabla_Usuario {
    private List<Usuario> usuarios;
    public Tabla_Usuario(){
        usuarios = new ArrayList<>();
        inicializaTablaUsuarios();    }

    private void inicializaTablaUsuarios(){

        //Usuarios
        usuarios.add(new Usuario("sandi", "Roblero", "11 - 10- 1997", 27,"02130221202", "sandi@gmail.com", "Sandi0311" ));

        //ADmnistrador
        usuarios.add(new Usuario("ADMIN","Admin", "admin1"));


    }

    // Método para agregar un nuevo usuario a la tabla
    public void agregarUsuario(Usuario usuario) {

        usuarios.add(usuario);
    }

    public Usuario buscarUsuario(String correo, String contraseña) {
        for (Usuario usuario : usuarios) {
            if (usuario.getCorreo().equals(correo) && usuario.getContraseña().equals(contraseña)) {
                return usuario;
            }
        }
        return null; // Devuelve null si no se encuentra el usuario
    }
}
