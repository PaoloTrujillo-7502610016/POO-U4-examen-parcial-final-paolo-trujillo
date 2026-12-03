package co.edu.udec.poo.paolo.trujillo.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Cliente extends Persona {
    //Atributos propios de Cliente:
    private String tipoCliente;
    private List<Venta> Ventas = new ArrayList<>();

    //Constructor:
    public Cliente(String nombres, String apellidos, String NIF, String email, String telefono, String direccion, String tipoCliente) {
        super(nombres, apellidos, NIF, email, telefono, direccion);
        this.tipoCliente = tipoCliente;

    }

    //Metodos
    public void agregarVenta(Venta venta){
        if(venta !=null && !Ventas.contains(venta)){
            Ventas.add(venta);
        }
    }


}
