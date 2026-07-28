package com.example.demoappgal;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class GalloJugado extends Ave implements Serializable {
    private List<String> lugaresDePelea;
    private List<String> heridas;
    private List<String> vacunasYMedicamentos;

    // Atributos de un solo elemento
    private int edadJugado;
    private double porcentajeGanada;
    private int vecesJugado;

    // Constructor
    public GalloJugado() {
        this.lugaresDePelea = new ArrayList<>();
        this.heridas = new ArrayList<>();
        this.vacunasYMedicamentos = new ArrayList<>();
    }

    //agregar elementos

    public void agregarVacuna(String vacuna) {
        this.vacunasYMedicamentos.add(vacuna);
    }

    public void agregarLugaresDePelea(String lugar) {
        this.lugaresDePelea.add(lugar);
    }

    public void agregarHeridas(String Heridas) {
        this.heridas.add(Heridas);
    }

    //Setters y Getters
    public List<String> getLugaresDePelea() {
        return lugaresDePelea;
    }
    public List<String> getHeridas() {
        return heridas;
    }
    public List<String> getVacunasYMedicamentos() {
        return vacunasYMedicamentos;
    }

}
