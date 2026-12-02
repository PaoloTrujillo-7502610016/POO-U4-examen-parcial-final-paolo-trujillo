package co.edu.udec.poo.paolo.trujillo.domain.model;

import java.time.LocalDate;

public class DetalleVenta {
    //Atributos:
    private double precioVenta;
    private double descuentoAplicado;
    private LocalDate fechaEntrega;


    //Metodos:
    public void calcularSubtotal(){
        double subtotal = precioVenta - descuentoAplicado;
        return;
    }
}
