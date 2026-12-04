package co.edu.udec.poo.paolo.trujillo.ui;
import co.edu.udec.poo.paolo.trujillo.domain.model.Cliente;
import co.edu.udec.poo.paolo.trujillo.domain.model.Concesionario;
import co.edu.udec.poo.paolo.trujillo.domain.model.Vendedor;
import java.util.Scanner;

public class MenuVentas {

    private Scanner entrada;
    private Concesionario concesionario;

    public MenuVentas(Scanner entrada, Concesionario concesionario) {
        this.entrada = entrada;
        this.concesionario = concesionario;
    }

    public void menuVentas() {
        int opcion;

        do {
            System.out.println("\n**** Gestion de Ventas ****");
            System.out.println("1. Registrar venta");
            System.out.println("2. Consultar ventas");
            System.out.println("0. Volver al menu principal");
            System.out.print("Seleccione una opcion: ");

            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {
                case 1:
                    registrarVenta();
                    break;
                case 2:
                    consultarVentas();
                    break;
                case 0:
                    System.out.println("Volviendo al menu principal.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    private void registrarVenta() {
        System.out.println("\n* Registrar venta: ");
    }

    private void consultarVentas() {
        System.out.println("\n* Ventas registrados: ");
    }

}
