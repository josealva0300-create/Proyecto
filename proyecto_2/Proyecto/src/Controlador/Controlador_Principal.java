package Controlador;

import Modulo.Modulo_Aviso_privacidad.Aviso_privasidad;
import Modulo.Modulo_Aviso_privacidad.Gestor_avisoP;
import javafx.stage.Stage;
import vista.IU_InicioS;
import vista.IU_Registro;

public class Controlador_Principal {
    private Stage stagePrincipal;
    private Gestor_avisoP gestorAviso;

    public Controlador_Principal(Stage stage){
        this.stagePrincipal = stage;
        this.gestorAviso = new Gestor_avisoP();
    }

    public void IU_Inicio_sec() {
        try {
            IU_InicioS sesion = new IU_InicioS();
            sesion.start(stagePrincipal); // reutiliza el mismo stage
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void IU_Reg() {
        try {
            IU_Registro registro = new IU_Registro();
            registro.start(stagePrincipal); // reutiliza el mismo stage
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Aviso_privasidad buscarAviso(int ID_Aviso){
        return gestorAviso.buscaraviso(ID_Aviso);
    }

}
