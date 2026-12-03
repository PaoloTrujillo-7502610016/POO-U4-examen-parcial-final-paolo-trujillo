package co.edu.udec.poo.paolo.trujillo.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Marca {
    //Atributos
    private String nombre;
    private List<Modelo> modelos; //Marca tiene una coleccion de modelos

    public Marca(String nombre) {
        this.nombre = nombre;
        this.modelos = new ArrayList<Modelo>();
    }

    //Metodos:
    public void agregarModelo(Modelo modelo){ //Agrega un modelo a la coleccion modelos
        if(modelo != null && !modelos.contains(modelo)){
            modelos.add(modelo); //Se agrega un modelo nuevo a la coleccion de modelos que pertenece a la Marca
        }
    }



}
