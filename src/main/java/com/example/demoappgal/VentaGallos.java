package com.example.demoappgal;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class VentaGallos extends Ave implements Serializable {
    private List<Integer> hijos;
    private int valorDeVenta;

    public VentaGallos(){
        this.hijos = new ArrayList<>();
    }
    public List<Integer> getHijos() {
        return hijos;
    }


    public int getValorDeVenta() {
        return valorDeVenta;
    }
    public void setValorDeVenta(int valorDeVenta) {
        this.valorDeVenta = valorDeVenta;
    }
}

