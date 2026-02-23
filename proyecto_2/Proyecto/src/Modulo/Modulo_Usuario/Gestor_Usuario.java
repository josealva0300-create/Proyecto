package Modulo.Modulo_Usuario;

public class Gestor_Usuario implements Usuarios{
    private Tabla_Usuario tabla_BD;


    public Gestor_Usuario() {
        tabla_BD = new Tabla_Usuario();
    }


    public void registrarUsuario(String nombre, String apellido, String fecha_Nac,
                                 int edad, String id_Ine, String correo, String contrasena) {

        Usuario nuevo = new Usuario(nombre, apellido, fecha_Nac,
                edad, id_Ine, correo, contrasena);

        tabla_BD.agregarUsuario(nuevo);
    }

    public Usuario nuevoInicioSecion(String correo, String contraseña){

        return tabla_BD.buscarUsuario(correo, contraseña);
    }


}
