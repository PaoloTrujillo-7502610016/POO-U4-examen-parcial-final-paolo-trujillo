package co.edu.udec.poo.paolo.trujillo.domain.model;

public class ServicioOficial extends PuntoVenta{
    private Concesionario concesionario; //Un servicio oficial pertenece a un concesionario

    //Constructor:
    public ServicioOficial(String nombre, String NIF, String direccion, String ciudad, String departamento, Concesionario concesionario) {
        super(nombre, NIF, direccion, ciudad, departamento);
        this.concesionario = concesionario;

        if(concesionario != null){ //Se obliga a servicio oficial a pertenecer a un concesionario
            concesionario.agregarServicioOficial(this);
        }

    }

    //Getter:
    public Concesionario getConcesionario() {
        return concesionario;
    }

}
