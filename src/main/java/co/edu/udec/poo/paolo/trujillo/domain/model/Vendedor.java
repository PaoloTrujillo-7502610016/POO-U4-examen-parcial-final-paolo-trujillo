package co.edu.udec.poo.paolo.trujillo.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Vendedor extends Persona {
    //Atributos:
    private PuntoVenta puntoVenta; //Un vendedor pertenece a un punto de venta
    private List<Venta> ventas = new ArrayList<Venta>(); //Un vendedor tiene una coleccion de ventas

    //Constructor:
    public Vendedor(String nombres, String apellidos, String NIF, String email, String telefono, String direccion, PuntoVenta puntoVenta) {
        super(nombres, apellidos, NIF, email, telefono, direccion);
        this.puntoVenta = puntoVenta;

        if (puntoVenta != null) { //Se obliga al vendedor a pertenecer a un punto de venta
            puntoVenta.agregarVendedor(this);
        }

    }

    public void agregarVenta(Venta venta) {
        if(venta != null
                && venta.getVendedor() == this
                && !ventas.contains(venta)){
            ventas.add(venta);
        }
    }

    //getter
    public PuntoVenta getPuntoVenta() {
        return puntoVenta;
    }


}
