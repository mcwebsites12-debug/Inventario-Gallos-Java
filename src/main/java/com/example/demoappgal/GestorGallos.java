package com.example.demoappgal;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
public class GestorGallos{
    public List<Ave> listaAves;
    public String archivo = "inventarioGallos.dat";
    public GestorGallos(){
        this.listaAves = new ArrayList<>();
        leerArchivo();
    }
    public void agregarAve(Ave a){
        int n = listaAves.size();
        boolean comparacion = false;
        for (int A = 0; A < n; A++){
            if(a.getID() == listaAves.get(A).getID()) {
                comparacion = true;
                break;
            }
        }
        if(!comparacion){
            listaAves.add(a);
            ordenar(listaAves);
            guardarLista();
        }



    }
    public void ordenar(List a){
        int n = listaAves.size();
        boolean intercambiar;
        for(int i = 0; i < n - 1; i++){
            intercambiar = false;
            for(int j = 0; j < n - 1 - i; j++) {
                Ave aveActual = (Ave) listaAves.get(j);
                Ave siguienteAve = (Ave) listaAves.get(j + 1);
                if (aveActual.getID() > siguienteAve.getID()) {
                    listaAves.set(j, siguienteAve);
                    listaAves.set(j+1, aveActual);
                    intercambiar = true;

                }
            }
            if(!intercambiar){
                break;
            }
        }

    }
    public void eliminarAves(int IDAve){
        int coincidencia = busquedaEliminar(IDAve);
        boolean eliminar = true;
        if(coincidencia == -1){
            eliminar = false;
        }
        if(eliminar){
            listaAves.remove(coincidencia);
            guardarLista();
        }
    }
    public List Tipo(String t){
        List<Ave> Tipo = new ArrayList<>();
        for(int i = 0; i < listaAves.size(); i++){
            if (listaAves.get(i).getTipo().equalsIgnoreCase(t)){
                Tipo.add(listaAves.get(i));
            }
        }
        return Tipo;
    }
    public List Raza(String r){
        List<Ave> Raza = new ArrayList<>();
        for(int i = 0; i < listaAves.size(); i++){
            if (listaAves.get(i).getCruzasLinea().equalsIgnoreCase(r)){
                Raza.add(listaAves.get(i));
            }
        }
        return Raza;
    }
    public int busquedaEliminar(int ID){
        int izquierda = 0;
        int derecha = listaAves.size() - 1;
        while (izquierda <= derecha){
            int medio = izquierda + (derecha - izquierda) /2;
            if (listaAves.get(medio).getID() == ID){
                return medio;
            } else if (listaAves.get(medio).getID() < ID) {
                izquierda = medio + 1;
            }else{
                derecha = medio - 1;
            }

        }
        return -1;

    }

    public int busqueda(int ID){
        int izquierda = 0;
        int derecha = listaAves.size() - 1;
        while (izquierda <= derecha){
            int medio = izquierda + (derecha - izquierda) /2;
            if (listaAves.get(medio).getID() == ID){
                return listaAves.get(medio).getID();
            } else if (listaAves.get(medio).getID() < ID) {
                izquierda = medio + 1;
            }else{
                derecha = medio - 1;
            }

        }
        return -1;

    }
    public void guardarLista(){
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(archivo))){
            oos.writeObject(listaAves);
        }catch (IOException e){
            e.printStackTrace();
        }
    }
    public void leerArchivo(){
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))){
            this.listaAves = (List<Ave>) ois.readObject();
        }catch (IOException | ClassNotFoundException e){
            e.printStackTrace();
        }
    }
}
