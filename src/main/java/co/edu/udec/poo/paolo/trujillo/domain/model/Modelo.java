package co.edu.udec.poo.paolo.trujillo.domain.model;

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
    public Modelo(String nombre, Marca marca){
        this.nombre = nombre;
        this.marca = marca;

        if(marca != null){
            marca.agregarModelo(this); //Se obliga a modelo de pertenecer a una marca.
        }
    }






}

