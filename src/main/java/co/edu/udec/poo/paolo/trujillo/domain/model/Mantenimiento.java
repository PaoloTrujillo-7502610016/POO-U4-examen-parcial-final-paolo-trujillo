package co.edu.udec.poo.paolo.trujillo.domain.model;

import java.time.LocalDate;

public class Mantenimiento {
    //Atributos:
    private LocalDate fechaMantenimiento;
    private String descripcion;
    private String tipoMantenimiento;
    private Vehiculo vehiculo;

    //Cosntrcutor:
    public Mantenimiento(LocalDate fechaMantenimiento, String descripcion, String tipoMantenimiento, Vehiculo vehiculo) {
      this.fechaMantenimiento = fechaMantenimiento;
      this.descripcion = descripcion;
      this.tipoMantenimiento = tipoMantenimiento;
      this.vehiculo = vehiculo;

      if(vehiculo != null){
          vehiculo.agregarMantenimiento(this);
      }
    }

    //getter
    public Vehiculo getVehiculo() {
        return vehiculo;
    }


}
