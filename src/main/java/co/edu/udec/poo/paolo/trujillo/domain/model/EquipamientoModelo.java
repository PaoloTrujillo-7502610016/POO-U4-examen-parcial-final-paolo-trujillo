package co.edu.udec.poo.paolo.trujillo.domain.model;

public class EquipamientoModelo { //Esta clase conecta Equipamiento con Modelo
    //Atributos:
    private String tipo;
    private double precio;
    private Equipamiento equipamiento;
    private Modelo modelo;

    //Cosntrucotr:
    public EquipamientoModelo(String tipo, double precio, Equipamiento equipamiento, Modelo modelo) {
        this.tipo = tipo;
        this.precio = precio;
        this.equipamiento = equipamiento;
        this.modelo = modelo;

        if (equipamiento != null) {
            equipamiento.agregarModelo(this);
        }
        if(modelo != null){
            modelo.agregarEquipamientoModelo(this);
        }
    }

    //getter
    public Equipamiento getEquipamiento() {
        return equipamiento;
    }
    public Modelo getModelo() {
        return modelo;
    }
    public String getTipo() {
        return tipo;
    }
    public double getPrecio() {
        return precio;
    }





}
