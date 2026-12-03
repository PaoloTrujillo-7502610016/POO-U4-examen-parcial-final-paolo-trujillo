package co.edu.udec.poo.paolo.trujillo.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Vendedor extends Persona {
    //Atributos:
    private PuntoVenta puntoVenta;
    private List<Venta> ventas = new ArrayList<Venta>();

    //Constructor:
    public Vendedor(String nombres, String apellidos, String NIF, String email, String telefono, String direccion, PuntoVenta puntoVenta) {
        super(nombres, apellidos, NIF, email, telefono, direccion);
        this.puntoVenta = puntoVenta;

        if (puntoVenta != null) { //Se obliga al vendedor a pertenecer a un punto de venta
            puntoVenta.agregarVendedor(this);
        }

    }

    public void agregarVenta(Venta venta) {
        if(venta != null && !ventas.contains(venta)){
            ventas.add(venta);
        }
    }


}
