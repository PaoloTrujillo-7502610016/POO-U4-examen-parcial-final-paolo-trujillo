package co.edu.udec.poo.paolo.trujillo.domain.model;

import java.time.LocalDate;

public class DetalleVenta {
    //Atributos:
    private double precioVenta;
    private double descuentoAplicado;
    private LocalDate fechaEntrega;
    private Venta venta;
    private Vehiculo vehiculo;

    public DetalleVenta(double precioVenta, double descuentoAplicado, LocalDate fechaEntrega, Venta venta, Vehiculo vehiculo) {
        this.precioVenta = precioVenta;
        this.descuentoAplicado = descuentoAplicado;
        this.fechaEntrega = fechaEntrega;
        this.venta = venta;
        this.vehiculo = vehiculo;

        if(venta != null){
            venta.agregarDetalleVenta(this);
        }
        if (vehiculo != null) { //Vehiculo accede a detalle de venta  de DetalleVenta
            vehiculo.agregarDetalleVenta(this);
        }
    }

    //Metodos:
    public double calcularSubtotal() {
        double valorDescuento = precioVenta * descuentoAplicado / 100;
        return precioVenta - valorDescuento;
    }

    //getter
    public Venta getVenta() {
        return venta;
    }
    public Vehiculo getVehiculo() {
        return vehiculo;
    }
    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }
    public double getDescuentoAplicado() {
        return descuentoAplicado;
    }
    public double getPrecioVenta() {
        return precioVenta;
    }
}
