package co.edu.udec.poo.paolo.trujillo.ui;

import co.edu.udec.poo.paolo.trujillo.domain.model.Concesionario;
import co.edu.udec.poo.paolo.trujillo.domain.model.Marca;
import co.edu.udec.poo.paolo.trujillo.domain.model.Modelo;
import co.edu.udec.poo.paolo.trujillo.ui.MenuVendedores;
import co.edu.udec.poo.paolo.trujillo.domain.model.ServicioOficial;

import java.util.Scanner;

public class MenuPrincipal {

    private Scanner entrada;
    private Concesionario concesionario;
    private Modelo modelo;

    public MenuPrincipal(Scanner entrada, Concesionario concesionario, Modelo modelo) {
        this.entrada = entrada;
        this.concesionario = concesionario;
        this.modelo = modelo;
    }

    public void mostrarMenu(){

        int opcion;

        do {
            System.out.println("\n**** SISTEMA DE CONCESIONARIO ***\n");
            System.out.println("1. Gestionar Vehiculos");
            System.out.println("2. Gestionar Vendedores");
            System.out.println("3. Gestionar Clientes");
            System.out.println("4. Registrar Venta");
            System.out.println("0. Salir del programa");
            System.out.print("Selecciones una opcion del menu:");
            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {
                case 1:
                    MenuVehiculos menuVehiculos = new MenuVehiculos(entrada, concesionario, modelo);
                    menuVehiculos.menuVehiculo();
                    break;

                case 2:
                    MenuVendedores menuVendedores =
                            new MenuVendedores(entrada, concesionario);
                    menuVendedores.menuVendedores();
                    break;

                case 3:
                    MenuClientes menuClientes =
                            new MenuClientes(entrada, concesionario);
                    menuClientes.menuClientes();
                    break;

                case 4:
                    MenuVentas menuVentas =
                            new MenuVentas(entrada, concesionario);
                    menuVentas.menuVentas();
                    break;
                case 0:
                    System.out.println("Saliendo del programa.");
                    break;
                default:
                    System.out.println("\n!!Opcion no valida, intente de nuevo...");
            }

        }while(opcion!=0);

    }

}
