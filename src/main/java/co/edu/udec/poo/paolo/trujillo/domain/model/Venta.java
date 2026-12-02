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
    private PuntoVenta puntoVenta;
    List<Vehiculo>  vehiculos = new ArrayList<>();
    List<Equipamiento>  equipamientos = new ArrayList<>();




}
