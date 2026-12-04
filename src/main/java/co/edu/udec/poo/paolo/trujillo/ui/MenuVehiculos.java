package co.edu.udec.poo.paolo.trujillo.ui;

import java.util.Scanner;

public class MenuVehiculos {

    private Scanner entrada;

    public MenuVehiculos(Scanner entrada){
        this.entrada =  entrada;
    }

    public void menuVehiculo(){

        int opcion;

        do {
            System.out.println("\n**** Gestion de Vehiculos ***\n");
            System.out.println("1. Agregar Vehiculo");
            System.out.println("2. Consultar Vehiculos");
            System.out.println("0. Volver a menu principal");
            System.out.print("Selecciones una opcion del menu:");
            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("Se ha seleccionado agragar Vehiculos.");
                    break;

                case 2:
                    System.out.println("Se ha seleccionado consultar vehiculos.");
                    break;

                case 0:
                    System.out.println("Volviendo al menu principal.");
                    break;
                default:
                    System.out.println("\n!!Opcion no valida, intente de nuevo...");
            }

        }while(opcion!=0);

    }
}
