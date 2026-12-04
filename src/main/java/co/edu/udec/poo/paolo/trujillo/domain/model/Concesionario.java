package co.edu.udec.poo.paolo.trujillo.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Concesionario extends PuntoVenta {

    private List<ServicioOficial> serviciosOficiales; //Un concesionario tiene una coleccion de servicios oficiales
    private List<Marca> marcas; //un concesionario tiene una coleccion de marcas


    //Constructor:
    public Concesionario(String nombre, String NIF, String direccion, String ciudad, String departamento) {
        super(nombre, NIF, direccion, ciudad, departamento);
        this.serviciosOficiales=new ArrayList<>();
        this.marcas=new ArrayList<>();
    }

    //Metodos:
    public void agregarServicioOficial(ServicioOficial servicioOficial){
        if(servicioOficial != null
                && servicioOficial.getConcesionario() == this
                && !serviciosOficiales.contains(servicioOficial)){
            serviciosOficiales.add(servicioOficial);
        }
    }

    public void agregarMarca(Marca marca){
        if(marca != null && !marcas.contains(marca)){
            marcas.add(marca);
            marca.agregarConcesionario(this);
        }
    }

    //getters
    public List<ServicioOficial> getServiciosOficiales() {
        return serviciosOficiales;
    }
    public List<Marca> getMarcas() {
        return marcas;
    }

}
