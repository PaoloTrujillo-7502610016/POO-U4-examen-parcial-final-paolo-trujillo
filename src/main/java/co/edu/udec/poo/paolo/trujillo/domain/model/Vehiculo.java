package co.edu.udec.poo.paolo.trujillo.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Vehiculo {
    //Atributos:
    private Modelo modelo;
    private PuntoVenta puntoVenta;
    private String numeroBastidor;
    private String numeroPlaca;
    private String tipoVehiculo;
    private int anioFabricacion;
    private String color;
    private String condicion; /*Nuevo o usado*/
    private String estado; /*Disponible, Vendido, Agotado, Encargado a tienda*/
    private String origen; /*Stock o encargado a tienda*/
    private List<Mantenimiento> mantenimientos = new ArrayList<>();
    private List<DetalleVenta> detallesVenta = new ArrayList<>();

    //Constructor:
    public Vehiculo (Modelo modelo, PuntoVenta puntoVenta, String numeroBastidor, String numeroPlaca, String tipoVehiculo, int anioFabricacion, String color, String condicion, String estado, String origen) {
        this.modelo = modelo;
        this.puntoVenta = puntoVenta;
        this.numeroBastidor = numeroBastidor;
        this.numeroPlaca = numeroPlaca;
        this.tipoVehiculo = tipoVehiculo;
        this.anioFabricacion = anioFabricacion;
        this.color = color;
        this.condicion = condicion;
        this.estado = estado;
        this.origen = origen;

        if (modelo != null){ //Se obliga al vehiculo a pertenecer a un modelo
            modelo.agregarVehiculo(this);
        }

        if (puntoVenta != null){ //Se obliga al vehiculo a pertenecer a un punto de venta
            puntoVenta.agregarVehiculo(this);
        }


    }

    //Metodos:
    public void agregarDetalleVenta(DetalleVenta detalle){ //Metodo para agregar detalle de venta de un vehiculo
        if (detalle != null
                && detalle.getVehiculo() == this
                && detallesVenta.isEmpty()){ //Metodo isEmpty limita el vehiculo a un solo detalle de venta
            detallesVenta.add(detalle);
        }
    }

    public void agregarMantenimiento(Mantenimiento mantenimiento){//Metodo para agregar un mantenimiento a un vehiculo
        if (mantenimiento != null
                && mantenimiento.getVehiculo() == this
                && !mantenimientos.contains(mantenimiento)){
            mantenimientos.add(mantenimiento);
        }
    }

    public void cambiarEstado(String nuevoEstado){
        this.estado = nuevoEstado;
    }

    //getter
    public Modelo getModelo() {
        return modelo;
    }
    public PuntoVenta getPuntoVenta() {
        return puntoVenta;
    }
    public String getNumeroBastidor() {
        return numeroBastidor;
    }
    public String getNumeroPlaca() {
        return numeroPlaca;
    }
    public String getTipoVehiculo() {
        return tipoVehiculo;
    }
    public int getAnioFabricacion() {
        return anioFabricacion;
    }
    public String getColor() {
        return color;
    }
    public String getCondicion() {
        return condicion;
    }
    public String getEstado() {
        return estado;
    }
    public String getOrigen() {
        return origen;
    }
    public List<Mantenimiento> getMantenimientos() {
        return mantenimientos;
    }


}
