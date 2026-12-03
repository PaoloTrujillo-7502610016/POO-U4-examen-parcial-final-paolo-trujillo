package co.edu.udec.poo.paolo.trujillo.domain.model;

public class Vendedor extends Persona {
    //Atributos:
    private PuntoVenta puntoVenta;

    //Constructor:
    public Vendedor(String nombres, String apellidos, String NIF, String email, String telefono, String direccion, PuntoVenta puntoVenta) {
        super(nombres, apellidos, NIF, email, telefono, direccion);
        this.puntoVenta = puntoVenta;

    }


}
