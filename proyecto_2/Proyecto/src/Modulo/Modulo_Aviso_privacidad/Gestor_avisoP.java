package Modulo.Modulo_Aviso_privacidad;

public class Gestor_avisoP implements AvisoPrivacidad {

    private Tabla_avisos BD_Aviso;
    private  Gestor_avisoP gestorAvisoP;

    public Gestor_avisoP(){
        BD_Aviso = new Tabla_avisos();
    }

    @Override
    public Aviso_privasidad buscaraviso(int ID_aviso) {
        return BD_Aviso.buscaraviso(ID_aviso);
    }
}