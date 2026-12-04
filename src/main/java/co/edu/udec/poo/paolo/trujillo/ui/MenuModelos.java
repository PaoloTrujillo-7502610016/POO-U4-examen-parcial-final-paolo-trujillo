package co.edu.udec.poo.paolo.trujillo.ui;

import co.edu.udec.poo.paolo.trujillo.domain.model.Concesionario;
import co.edu.udec.poo.paolo.trujillo.domain.model.Marca;
import co.edu.udec.poo.paolo.trujillo.domain.model.Modelo;
import co.edu.udec.poo.paolo.trujillo.domain.model.Equipamiento;
import co.edu.udec.poo.paolo.trujillo.domain.model.EquipamientoModelo;

import java.util.Scanner;

public class MenuModelos {

    private Scanner entrada;
    private Concesionario concesionario;

    public MenuModelos(Scanner entrada, Concesionario concesionario) {
        this.entrada = entrada;
        this.concesionario = concesionario;
    }

    public void agregarModelo() {
        if (concesionario.getMarcas().isEmpty()) {
            System.out.println("Primero debe registrar una marca.");
            return;
        }

        System.out.println("\nSeleccione la marca:");
        for (int i = 0; i < concesionario.getMarcas().size(); i++) {
            System.out.println((i + 1) + ". "
                    + concesionario.getMarcas().get(i).getNombre());
        }

        int opcion = entrada.nextInt();
        entrada.nextLine();

        if (opcion < 1 || opcion > concesionario.getMarcas().size()) {
            System.out.println("Opción no válida.");
            return;
        }

        Marca marcaSeleccionada = concesionario.getMarcas().get(opcion - 1);
        agregarModelo(marcaSeleccionada);
    }

    public Modelo agregarModelo(Marca marca) {
        System.out.println("\nRegistrar modelo para la marca " + marca.getNombre());
        System.out.print("Nombre del modelo: ");
        String nombre = entrada.nextLine();
        System.out.print("Precio: ");
        double precio = entrada.nextDouble();
        System.out.print("Descuento: ");
        double descuento = entrada.nextDouble();
        System.out.print("Potencia fiscal: ");
        entrada.nextLine();
        String potenciaFiscal = entrada.nextLine();
        System.out.print("Cilindrada: ");
        int cilindrada = entrada.nextInt();
        System.out.print("Capacidad de pasajeros: ");
        int capacidadPasajeros = entrada.nextInt();
        System.out.print("Capacidad de carga: ");
        double capacidadCarga = entrada.nextDouble();
        System.out.print("Tamaño: ");
        entrada.nextLine();
        String tamanio = entrada.nextLine();
        System.out.print("Potencia HP: ");
        int potenciaHP = entrada.nextInt();
        System.out.print("Tipo de transmisión: ");
        entrada.nextLine();
        String tipoTransmision = entrada.nextLine();
        System.out.print("Eficiencia de combustible: ");
        String eficienciaCombustible = entrada.nextLine();
        System.out.print("Características de entretenimiento: ");
        String caracteristicasEntretenimiento = entrada.nextLine();
        System.out.print("Tipo de garantía: ");
        String tipoGarantia = entrada.nextLine();

        Modelo nuevoModelo = new Modelo(
                nombre,
                precio,
                descuento,
                potenciaFiscal,
                cilindrada,
                capacidadPasajeros,
                capacidadCarga,
                tamanio,
                potenciaHP,
                tipoTransmision,
                eficienciaCombustible,
                caracteristicasEntretenimiento,
                tipoGarantia,
                marca
        );
        agregarEquipamientos(nuevoModelo);
        System.out.println("Modelo asociado a la marca " + marca.getNombre());
        return nuevoModelo;
    }

    private void agregarEquipamientos(Modelo modelo) {
        int opcion;

        do {
            System.out.println("\n¿Desea agregar equipamientos al modelo?");
            System.out.println("1. Sí");
            System.out.println("2. No");
            System.out.print("Seleccione una opción: ");

            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre del equipamiento: ");
                    String nombre = entrada.nextLine();
                    System.out.print("Descripción: ");
                    String descripcion = entrada.nextLine();
                    System.out.print("Tipo de equipamiento: ");
                    String tipo = entrada.nextLine();
                    System.out.print("Precio: ");
                    double precio = entrada.nextDouble();
                    entrada.nextLine();
                    Equipamiento equipamiento =
                            new Equipamiento(nombre, descripcion);
                    new EquipamientoModelo(
                            tipo,
                            precio,
                            equipamiento,
                            modelo
                    );
                    System.out.println("Equipamiento agregado al modelo.");
                    break;
                case 2:
                    System.out.println("No se agregarán más equipamientos.");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 2);
    }
}
