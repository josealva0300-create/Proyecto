package Controlador;

import Modulo.Modulo_Usuario.Gestor_Usuario;
import Modulo.Modulo_Usuario.Usuario;
import Modulo.Modulo_Usuario.Usuarios;
import javafx.stage.Stage;
import vista.IU_Seleccion_juegos;

public class Controlador_Inicio_secion {
    private Usuarios controladorIS;
    private Stage stagePrincipal;

    public Controlador_Inicio_secion(Stage stage) {
        controladorIS = new Gestor_Usuario();
        this.stagePrincipal = stage;
    }

    public void iniciarSesion(String correo, String contraseña) {

        Usuario usuario = controladorIS.nuevoInicioSecion(correo, contraseña);

        if (usuario != null) {

            if ("ADMIN".equals(usuario.getRol())) {
                System.out.println("Entrando como ADMIN");
                // Aquí luego abres vista admin
            } else {
                try {
                    IU_Seleccion_juegos juego = new IU_Seleccion_juegos();
                    juego.start(stagePrincipal);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }

        } else {
            System.out.println("Credenciales incorrectas");
        }
    }


}



