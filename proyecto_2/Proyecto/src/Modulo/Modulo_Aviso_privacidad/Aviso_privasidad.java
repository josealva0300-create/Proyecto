package Modulo.Modulo_Aviso_privacidad;

public class Aviso_privasidad {

    private int ID_aviso;
    private String aviso;


    public Aviso_privasidad(int ID_aviso, String aviso){
        this.ID_aviso = ID_aviso;
        this.aviso = aviso;
    }

    public  int getID_aviso(){

        return  ID_aviso;
    }

    public  void setID_aviso(int ID_aviso){

        this.ID_aviso = ID_aviso;
    }
    public String getAviso() {

        return aviso;
    }

    public void setAviso(String aviso) {

        this.aviso = aviso;
    }
}
