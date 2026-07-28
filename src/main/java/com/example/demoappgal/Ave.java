package com.example.demoappgal;

import java.io.Serializable;

public class Ave implements Serializable{
    private static final long serialVersionUID = 1L;
    private int ID;
    private String CruzasLinea;
    private String Tipo;
    private String RutaFoto;
    private int IDPadre;
    private int IDMadre;




    public int getID(){return ID;}
    public void setID(int ID){this.ID = ID;}

    public void setCruzasLinea(String cruzasLinea) {CruzasLinea = cruzasLinea;}
    public String getCruzasLinea() {return CruzasLinea;}

    public void setRutaFoto(String rutaFoto) {RutaFoto = rutaFoto;}
    public String getRutaFoto() {return RutaFoto;}

    public void setTipo(String tipo) {Tipo = tipo;}
    public String getTipo() {return Tipo;}

    public void setIDMadre(int IDMadre) {this.IDMadre = IDMadre;}
    public int getIDMadre() {return IDMadre;}

    public void setIDPadre(int IDPadre) {this.IDPadre = IDPadre;}
    public int getIDPadre() {return IDPadre;}
}
