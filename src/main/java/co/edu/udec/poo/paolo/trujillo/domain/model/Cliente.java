package co.edu.udec.poo.paolo.trujillo.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Cliente extends Persona {
    //Atributos propios de Cliente:
    private String tipoCliente;
    private List<Venta> ventas = new ArrayList<>();

    //Constructor:
    public Cliente(String nombres, String apellidos, String NIF, String email, String telefono, String direccion, String tipoCliente) {
        super(nombres, apellidos, NIF, email, telefono, direccion);
        this.tipoCliente = tipoCliente;

    }

    //Metodos
    public void agregarVenta(Venta venta){
        if(venta !=null
                && venta.getCliente() == this
                && !ventas.contains(venta)){
            ventas.add(venta);
        }
    }

    //getter
    public String getTipoCliente() {
        return tipoCliente;
    }
    public List<Venta> getVentas() {
        return ventas;
    }


}
