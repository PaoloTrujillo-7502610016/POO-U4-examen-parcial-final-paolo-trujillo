package co.edu.udec.poo.paolo.trujillo.ui;
import co.edu.udec.poo.paolo.trujillo.domain.model.Cliente;
import co.edu.udec.poo.paolo.trujillo.domain.model.Concesionario;
import co.edu.udec.poo.paolo.trujillo.domain.model.Vendedor;
import co.edu.udec.poo.paolo.trujillo.domain.model.Venta;

import java.util.Scanner;

public class MenuClientes {

    private Scanner entrada;
    private Concesionario concesionario;

    public MenuClientes(Scanner entrada, Concesionario concesionario) {
        this.entrada = entrada;
        this.concesionario = concesionario;
    }

    public void menuClientes() {
        int opcion;

        do {
            System.out.println("\n**** Gestion de Clientes ****");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Consultar clientes");
            System.out.println("0. Volver al menu principal");
            System.out.print("Seleccione una opcion: ");

            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {
                case 1:
                    registrarCliente();
                    break;
                case 2:
                    consultarClientes();
                    break;
                case 0:
                    System.out.println("Volviendo al menu principal.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    private void registrarCliente() {
        System.out.println("\n* Registrar cliente: ");
        System.out.print("Nombres: ");
        String nombres = entrada.nextLine();
        System.out.print("Apellidos: ");
        String apellidos = entrada.nextLine();
    }

    private void consultarClientes() {
        System.out.println("\n* Clientes registrados en ventas:");

        if (concesionario.getVentas().isEmpty()) {
            System.out.println("No hay clientes registrados mediante ventas.");
            return;
        }

        for (Venta venta : concesionario.getVentas()) {
            Cliente cliente = venta.getCliente();
            System.out.println("\nCliente: "+ cliente.getNombres() +" " +cliente.getApellidos());
            System.out.println("NIF: " + cliente.getNIF());
            System.out.println("Tipo: " + cliente.getTipoCliente());
            System.out.println("Email: " + cliente.getEmail());
            System.out.println("Teléfono: " + cliente.getTelefono());
        }

    }

}