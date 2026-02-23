package Modulo.Modulo_Aviso_privacidad;

import java.util.ArrayList;
import java.util.List;

public class Tabla_avisos {

    private List<Aviso_privasidad> aviso;

    public Tabla_avisos() {
        aviso = new ArrayList<>();
        iniciarTablaAviso();
    }

    private void iniciarTablaAviso() {

        aviso.add(new Aviso_privasidad(1, "hola"));
    }


    public Aviso_privasidad buscaraviso(int ID_aviso) {

        for(Aviso_privasidad avisosPriv : aviso){
            if(avisosPriv.getID_aviso()  == ID_aviso){
                return avisosPriv;
            }

        }


        return  null;
    }
}
