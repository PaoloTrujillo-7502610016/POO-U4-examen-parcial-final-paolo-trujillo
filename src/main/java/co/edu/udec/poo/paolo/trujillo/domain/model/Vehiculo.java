package co.edu.udec.poo.paolo.trujillo.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Vehiculo {
    //Atributos:
    private Modelo modelo;
    private Venta venta;
    private PuntoVenta puntoVenta;
    private String numeroBastidor;
    private String numeroPlaca;
    private String tipoVehiculo;
    private int anioFabricacion;
    private String color;
    private String condicion; /*Nuevo o usado*/
    private String estado; /*Disponible, Vendido, Agotado, Encargado a tienda*/
    private String origen; /*Stock o encargado a tienda*/
    List<Mantenimiento> mantenimientos = new ArrayList<>();

}
