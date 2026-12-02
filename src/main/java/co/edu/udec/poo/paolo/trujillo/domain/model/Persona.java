package co.edu.udec.poo.paolo.trujillo.domain.model;

public abstract class Persona {
    //Atributos:
    private String nombre;
    private String apellido;
    private String NIF;
    private String email;
    private String telefono;
    private String direccion;

    //Constructor:
    public Persona(String nombre, String apellido, String NIF, String email, String telefono, String direccion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.NIF = NIF;
        this.email = email;
        this.telefono = telefono;
        this.direccion = direccion;
    }

}
