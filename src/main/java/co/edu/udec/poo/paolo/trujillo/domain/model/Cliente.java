package co.edu.udec.poo.paolo.trujillo.domain.model;

public class Cliente extends Persona {
    //Atributos propios de Cliente:
    private String tipoCliente;

    //Constructor:
    public Cliente(String nombre, String apellido, String NIF, String email, String telefono, String direccion, String tipoCliente) {
        super(nombre, apellido, NIF, email, telefono, direccion);
        this.tipoCliente = tipoCliente;
    }

}
