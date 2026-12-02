package co.edu.udec.poo.paolo.trujillo.domain.model;

public class Vendedor extends Persona {
    //Atributos:
    private PuntoVenta puntoVenta;

    //Constructor:
    public Vendedor(String nombre, String apellido, String NIF, String email, String telefono, String direccion) {
        super(nombre, apellido, NIF, email, telefono, direccion);
        this.puntoVenta = puntoVenta;

    }


}
