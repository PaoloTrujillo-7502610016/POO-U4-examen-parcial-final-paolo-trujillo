package co.edu.udec.poo.paolo.trujillo.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Equipamiento {
    //Atributos:
    private String nombre;
    private String descripcion;
    private List<EquipamientoModelo>  modelos = new ArrayList<>();
    private List<DetalleVentaEquipamiento>  detallesVenta = new ArrayList<>();

    //Constructor:
    public Equipamiento(String nombre, String descripcion){
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    //Metodos:
    public void agregarModelo(EquipamientoModelo equipamientoModelo){
        if (equipamientoModelo != null
                && equipamientoModelo.getEquipamiento() == this
                && !modelos.contains(equipamientoModelo)){//Un equipamiento tiene una coleccion de modelos
            modelos.add(equipamientoModelo); //Se agrega un equipamiento a una coleccion de modelos
        }
    }

    public void agregarDetalleVenta(DetalleVentaEquipamiento detalle){
        if (detalle != null
                && detalle.getEquipamiento() == this
                && !detallesVenta.contains(detalle)){ //Un equipamiento tiene una coleccion de detalles de venta de equipamiento
            detallesVenta.add(detalle);//Se agrega el detalle de venta de un equipamiento
        }
    }

    //getter
    public String getNombre() {
        return nombre;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public List<EquipamientoModelo> getModelos() {
        return modelos;
    }
    public List<DetalleVentaEquipamiento> getDetallesVenta() {
        return detallesVenta;
    }
}
