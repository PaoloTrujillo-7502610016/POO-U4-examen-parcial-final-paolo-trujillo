package co.edu.udec.poo.paolo.trujillo.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Venta {
    //Atributos:
    private LocalDate fechaVenta;
    private String horaVenta;
    private String medioPago;
    private String modalidadPago;
    private String motivoFinanciamiento;
    private String metodoContactoInicial;
    private String fuenteReferencia;
    private String motivoCompra;
    private String calificacionSatisfaccion;
    private Cliente cliente;
    private Vendedor vendedor;
    private List<DetalleVenta>  detallesVenta = new ArrayList<>();
    private List<DetalleVentaEquipamiento>  detallesEquipamiento = new ArrayList<>();
    private PuntoVenta puntoVenta;

    //Constructor:
    public Venta(LocalDate fechaVenta, String horaVenta, String medioPago, String modalidadPago, String motivoFinanciamiento, String metodoContactoInicial, String fuenteReferencia, String motivoCompra, String calificacionSatisfaccion,Cliente cliente, Vendedor vendedor, PuntoVenta puntoVenta) {
        this.fechaVenta = fechaVenta;
        this.horaVenta = horaVenta;
        this.medioPago = medioPago;
        this.modalidadPago = modalidadPago;
        this.motivoFinanciamiento = motivoFinanciamiento;
        this.metodoContactoInicial = metodoContactoInicial;
        this.fuenteReferencia = fuenteReferencia;
        this.motivoCompra = motivoCompra;
        this.calificacionSatisfaccion = calificacionSatisfaccion;
        this.cliente = cliente;
        this.vendedor = vendedor;
        this.puntoVenta = puntoVenta;

        if (cliente != null) { //Una venta queda asociada a un cliente
            cliente.agregarVenta(this);
        }

        if (vendedor != null) { //Una venta queda asociada a un vendedor
            vendedor.agregarVenta(this);
        }

        if (puntoVenta != null) { //Una venta queda asociada a un punto de venta
            puntoVenta.agregarVenta(this);
        }

    }

    //Metodos
    public void agregarDetalleVenta(DetalleVenta detalle){
        if(detalle !=null
                && detalle.getVenta() == this
                && !detallesVenta.contains(detalle)){
            detallesVenta.add(detalle);
        }
    }
    public void agregarDetalleEquipamiento(DetalleVentaEquipamiento detalle){
        if(detalle !=null
                && detalle.getVenta() == this
                && !detallesEquipamiento.contains(detalle)){
            detallesEquipamiento.add(detalle);
        }
    }

    public double calcularTotal(){
        double total = 0; //Se inicializa con un valor de 0

        for (DetalleVentaEquipamiento detalle : detallesEquipamiento) {
            total = total + detalle.calcularSubtotal();
        }

        for (DetalleVenta detalle : detallesVenta) {
            total = total + detalle.calcularSubtotal();
        }
        return total;

    }

    public boolean validarDetalles(){
        return !detallesVenta.isEmpty() || !detallesEquipamiento.isEmpty();
    }

    //getters
    public Cliente getCliente() {
        return cliente;
    }
    public Vendedor getVendedor() {
        return vendedor;
    }
    public PuntoVenta getPuntoVenta() {
        return puntoVenta;
    }

    public LocalDate getFechaVenta() {
        return fechaVenta;
    }
    public String getMedioPago() {
        return medioPago;
    }
    public String getModalidadPago() {
        return modalidadPago;
    }
    public List<DetalleVenta> getDetallesVenta() {
        return detallesVenta;
    }
    public List<DetalleVentaEquipamiento> getDetallesEquipamiento() {
        return detallesEquipamiento;
    }


}
