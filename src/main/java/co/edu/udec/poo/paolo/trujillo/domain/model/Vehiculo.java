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
        this.mantenimientos = new ArrayList<>(); //Un vehiculo tiene una coleccion de mantenimientos

        if (modelo != null){ //Se obliga al vehiculo a pertenecer a un modelo
            modelo.agregarVehiculo(this);
        }
    }



}
