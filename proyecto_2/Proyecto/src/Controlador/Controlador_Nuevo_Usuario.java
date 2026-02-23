package Controlador;

import Modulo.Modulo_Usuario.Gestor_Usuario;
import Modulo.Modulo_Usuario.Usuarios;

public class Controlador_Nuevo_Usuario {
    private Usuarios gestorUsuario;

    public  Controlador_Nuevo_Usuario(){
        gestorUsuario = new Gestor_Usuario();
    }
    public boolean registrarUsuario(String nombre, String apellido, String fecha_Nac, int edad, String id_Ine, String correo, String contrasena) {
        gestorUsuario.registrarUsuario(nombre, apellido, fecha_Nac, edad, id_Ine, correo, contrasena);
        // Puedes realizar acciones adicionales, como mostrar un mensaje de éxito o redirigir a otra vista.
        return true;
    }
}
