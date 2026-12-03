package co.edu.udec.poo.paolo.trujillo.domain.model;

public abstract class PuntoVenta {
    //Atributos:
    private String nombre;
    private String NIF;
    private String direccion;
    private String ciudad;
    private String departamento;

    //Constructor:
    public PuntoVenta(String nombre, String NIF, String direccion, String ciudad, String departamento) {
        this.nombre = nombre;
        this.NIF = NIF;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.departamento = departamento;
    }

    //Metodos
    public void agregarVenta(Venta venta) {

    }


}
