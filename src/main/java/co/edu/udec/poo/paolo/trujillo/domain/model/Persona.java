package co.edu.udec.poo.paolo.trujillo.domain.model;

public abstract class Persona {
    //Atributos:
    private String nombres;
    private String apellidos;
    private String NIF;
    private String email;
    private String telefono;
    private String direccion;

    //Constructor:
    public Persona(String nombres, String apellidos, String NIF, String email, String telefono, String direccion) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.NIF = NIF;
        this.email = email;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    //getter
    public String getDireccion() {
        return direccion;
    }
    public String getTelefono() {
        return telefono;
    }
    public String getEmail() {
        return email;
    }
    public String getNIF() {
        return NIF;
    }
    public String getApellidos() {
        return apellidos;
    }
    public String getNombres() {
        return nombres;
    }

}
