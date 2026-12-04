package co.edu.udec.poo.paolo.trujillo.domain.model;


import java.util.ArrayList;
import java.util.List;

public class Modelo {
    //Atributos:
    private String nombre;
    private double precio;
    private double descuento;
    private String potenciaFiscal;
    private int cilindrada;
    private int capacidadPasajeros;
    private double capacidadCarga;
    private String tamanio;
    private int potenciaHP;
    private String tipoTransmision;
    private String eficienciaCombustible;
    private String caracteristicasEntretenimiento;
    private String tipoGarantia;
    private Marca marca; //Se relaciona a una marca de Marca

    //Constructo:
    public Modelo(String nombre, double precio, double descuento,
                  String potenciaFiscal, int cilindrada,
                  int capacidadPasajeros, double capacidadCarga,
                  String tamanio, int potenciaHP,
                  String tipoTransmision, String eficienciaCombustible,
                  String caracteristicasEntretenimiento, String tipoGarantia,
                  Marca marca) {
        this.nombre = nombre;
        this.precio = precio;
        this.descuento = descuento;
        this.potenciaFiscal = potenciaFiscal;
        this.cilindrada = cilindrada;
        this.capacidadPasajeros = capacidadPasajeros;
        this.capacidadCarga = capacidadCarga;
        this.tamanio = tamanio;
        this.potenciaHP = potenciaHP;
        this.tipoTransmision = tipoTransmision;
        this.eficienciaCombustible = eficienciaCombustible;
        this.caracteristicasEntretenimiento = caracteristicasEntretenimiento;
        this.tipoGarantia = tipoGarantia;
        this.marca = marca;

        if(marca != null){
            marca.agregarModelo(this); //Se obliga a modelo de pertenecer a una marca.
        }

    }

    //Metodos:
    private List<Vehiculo> vehiculos = new ArrayList<>(); //un modelo tiene una coleccion de vehiculos
    public void agregarVehiculo(Vehiculo vehiculo) {
        if(vehiculo != null
                && vehiculo.getModelo() == this //verifica que sea el mismo objeto modelo
                && !vehiculos.contains(vehiculo)){ //evita registrar el mismo vehiculo mas de una vez
            vehiculos.add(vehiculo); //Se agrega un vehiculo a la coleccion, que pertene al modelo
        }
    }
    public boolean eliminarVehiculo(Vehiculo vehiculo) {
        return vehiculo != null
                && vehiculo.getModelo() == this
                && vehiculos.remove(vehiculo); //Se elimina un vehiculo de la coleccion
    }

    private List<EquipamientoModelo> equipamientos = new ArrayList<>();
    public void agregarEquipamientoModelo(EquipamientoModelo equipamientoModelo) {
        if (equipamientoModelo != null
                && equipamientoModelo.getModelo() == this
                && !equipamientos.contains(equipamientoModelo)) {
            equipamientos.add(equipamientoModelo);
        }
    }

    //getter:
    public String getNombre() {
        return nombre;
    }
    public Marca getMarca() {
        return marca;
    }
    public double getPrecio() {
        return precio;
    }
    public double getDescuento() {
        return descuento;
    }
    public List<EquipamientoModelo> getEquipamientos() {
        return equipamientos;
    }
    public List<Vehiculo> getVehiculos() {
        return vehiculos;
    }
    public String getTipoGarantia() {
        return tipoGarantia;
    }
    public String getCaracteristicasEntretenimiento() {
        return caracteristicasEntretenimiento;
    }
    public String getEficienciaCombustible() {
        return eficienciaCombustible;
    }
    public String getTipoTransmision() {
        return tipoTransmision;
    }
    public int getPotenciaHP() {
        return potenciaHP;
    }
    public String getTamanio() {
        return tamanio;
    }
    public double getCapacidadCarga() {
        return capacidadCarga;
    }
    public int getCapacidadPasajeros() {
        return capacidadPasajeros;
    }
    public int getCilindrada() {
        return cilindrada;
    }
    public String getPotenciaFiscal() {
        return potenciaFiscal;
    }
}

