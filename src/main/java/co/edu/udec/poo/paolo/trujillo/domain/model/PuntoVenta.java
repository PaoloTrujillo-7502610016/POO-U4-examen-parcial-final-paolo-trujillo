package co.edu.udec.poo.paolo.trujillo.domain.model;

import java.util.ArrayList;
import java.util.List;

public abstract class PuntoVenta {
    //Atributos:
    private String nombre;
    private String NIF;
    private String direccion;
    private String ciudad;
    private String departamento;
    private List<Venta> ventas = new ArrayList<>();
    private List<Vehiculo> vehiculos = new ArrayList<>();
    private List<Vendedor> vendedores = new ArrayList<>();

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
        if(venta != null
                && venta.getPuntoVenta() == this
                && !ventas.contains(venta)){
            ventas.add(venta);
        }
    }
    public void agregarVehiculo(Vehiculo vehiculo) {
        if(vehiculo != null
                && vehiculo.getPuntoVenta() == this
                && !vehiculos.contains(vehiculo)){ //Evita duplicados de vehiculo
            vehiculos.add(vehiculo);
        }
    }
    public boolean eliminarVehiculo(Vehiculo vehiculo) {
        return vehiculo != null
                && vehiculo.getPuntoVenta() == this
                && vehiculos.remove(vehiculo); //Elimina el vehiculo de la coleccion
    }

    public void agregarVendedor(Vendedor vendedor) {
        if(vendedor != null
                && vendedor.getPuntoVenta() == this //Comprueba que el vendedor si pertenezca a ese punto de venta
                && !vendedores.contains(vendedor)){
            vendedores.add(vendedor);
        }
    }

    public List<Vehiculo> getVehiculos() {
        return vehiculos;
    }

    public Vehiculo buscarVehiculoPorBastidor(String numeroBastidor) {
        for (Vehiculo vehiculo : vehiculos) {/*para un objeto de la coleccion de vehiculos*/
            if (vehiculo.getNumeroBastidor().equalsIgnoreCase(numeroBastidor)) {/*comparacacion de valor del parametro ingresado con el atributo*/
                return vehiculo;/*devuelve el vehiculo consultado*/
            }
        }
        return null;
    }

    //getter

    public List<Vendedor> getVendedores() {
        return vendedores;
    }
    public List<Venta> getVentas() {
        return ventas;
    }
    public String getNombre() {
        return nombre;
    }


}
