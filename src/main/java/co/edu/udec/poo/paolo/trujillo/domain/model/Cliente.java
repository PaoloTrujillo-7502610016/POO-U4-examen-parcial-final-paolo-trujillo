package co.edu.udec.poo.paolo.trujillo.domain.model;

public class Cliente extends Persona {
    //Atributos propios de Cliente:
    private String tipoCliente;

    //Constructor:
    public Cliente(String nombres, String apellidos, String NIF, String email, String telefono, String direccion, String tipoCliente) {
        super(nombres, apellidos, NIF, email, telefono, direccion);
        this.tipoCliente = tipoCliente;
    }

}
