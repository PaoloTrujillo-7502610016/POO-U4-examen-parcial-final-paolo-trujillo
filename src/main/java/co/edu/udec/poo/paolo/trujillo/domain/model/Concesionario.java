package co.edu.udec.poo.paolo.trujillo.domain.model;

public class Concesionario extends PuntoVenta {
    //Atributos:
    private PuntoVenta puntoVenta;

    //Constructor:
    public Concesionario(String nombre, String NIF, String direccion, String ciudad, String departamento) {
        super(nombre, NIF, direccion, ciudad, departamento);
        this.puntoVenta = puntoVenta;
    }

}
