package com.example.demoappgal;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
public class Gallina extends Ave implements Serializable{
    private List<Integer> hijos;
    public Gallina(){
        this.hijos = new ArrayList<>();
    }

    public void setHijos(List<Integer> hijos) {
        this.hijos = hijos;
    }

    public List<Integer> getHijos() {
        return hijos;
    }

}
