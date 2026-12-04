package co.edu.udec.poo.paolo.trujillo.domain.model;

public class DetalleVentaEquipamiento {
    //Atributos:
    private int cantidad;
    private double precioUnitario;
    private Venta venta;
    private Equipamiento equipamiento;

    //Construcotr:
    public DetalleVentaEquipamiento(int cantidad, double precioUnitario, Venta venta, Equipamiento equipamiento) {
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.venta = venta;
        this.equipamiento = equipamiento;

        if(equipamiento != null){
            equipamiento.agregarDetalleVenta(this);
        }

        if (venta != null) {
            venta.agregarDetalleEquipamiento(this);
        }
    }

    //Metodos:
    public double calcularSubtotal(){
        return cantidad * precioUnitario;
    }

    //getter
    public Equipamiento getEquipamiento() {
        return equipamiento;
    }
    public Venta getVenta() {
        return venta;
    }
    public int getCantidad() {
        return cantidad;
    }
    public double getPrecioUnitario() {
        return precioUnitario;
    }


}
