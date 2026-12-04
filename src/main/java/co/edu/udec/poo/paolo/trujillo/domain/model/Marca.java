package co.edu.udec.poo.paolo.trujillo.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Marca {
    //Atributos
    private String nombre;
    private List<Modelo> modelos; //Marca tiene una coleccion de modelos
    private List<Concesionario> concesionarios; //Marca tiene una coleccion de concesionarios

    public Marca(String nombre) {
        this.nombre = nombre;
        this.modelos = new ArrayList<>();
        this.concesionarios = new ArrayList<>();

    }

    //Metodos:
    public void agregarModelo(Modelo modelo){ //Agrega un modelo a la coleccion modelos
        if(modelo != null && !modelos.contains(modelo)){
            modelos.add(modelo); //Se agrega un modelo nuevo a la coleccion de modelos que pertenece a la Marca
        }
    }
    public void agregarConcesionario(Concesionario concesionario){
        if (concesionario != null && !concesionarios.contains(concesionario)){
            concesionarios.add(concesionario);
            concesionario.agregarMarca(this);
        }
    }

    //getter
    public String getNombre() {
        return nombre;
    }
    public List<Modelo> getModelos() {
        return modelos;
    }
    public List<Concesionario> getConcesionarios() {
        return concesionarios;
    }



}
