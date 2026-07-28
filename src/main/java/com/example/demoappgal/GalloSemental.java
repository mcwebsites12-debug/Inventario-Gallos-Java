package com.example.demoappgal;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class GalloSemental extends Ave implements Serializable {
    private String criadero;
    private List<Integer> hijos;
    private int porcentajeHijosGanadores;
    private boolean transmiteEnfermedades;
    private boolean seDesechó;


    public GalloSemental(){
        this.hijos = new ArrayList<>();
    }
    public List<Integer> getHijos() {
        return hijos;
    }

    public void setCriadero(String criadero) {
        this.criadero = criadero;
    }
    public String getCriadero() {
        return criadero;
    }

    public void setPorcentajeHijosGanadores(int porcentajeHijosGanadores) {
        this.porcentajeHijosGanadores = porcentajeHijosGanadores;
    }
    public int getPorcentajeHijosGanadores() {
        return porcentajeHijosGanadores;
    }

    // booleanos
    public void setTransmiteEnfermedades(boolean transmiteEnfermedades) {
        this.transmiteEnfermedades = transmiteEnfermedades;
    }
    public boolean isTransmiteEnfermedades() {
        return transmiteEnfermedades;
    }

    public void setSeDesechó(boolean seDesechó) {
        this.seDesechó = seDesechó;
    }
    public boolean isSeDesechó() {
        return seDesechó;
    }
}
