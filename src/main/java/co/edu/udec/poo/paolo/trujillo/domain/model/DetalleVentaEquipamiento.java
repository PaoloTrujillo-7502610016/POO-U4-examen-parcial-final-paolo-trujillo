package co.edu.udec.poo.paolo.trujillo.domain.model;

public class DetalleVentaEquipamiento {
    //Atributos:
    private int cantidad;
    private double precioUnitario;

    //Metodos:
    public void calcularSubtotal(){
        double subtotal = cantidad * precioUnitario;
        return;
    }


}
