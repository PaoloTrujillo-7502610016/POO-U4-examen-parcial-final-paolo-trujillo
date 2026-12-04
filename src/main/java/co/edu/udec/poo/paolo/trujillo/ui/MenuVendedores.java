package co.edu.udec.poo.paolo.trujillo.ui;
import co.edu.udec.poo.paolo.trujillo.domain.model.Concesionario;
import co.edu.udec.poo.paolo.trujillo.domain.model.Vendedor;
import java.util.Scanner;

public class MenuVendedores {

    private Scanner entrada;
    private Concesionario concesionario;

    public MenuVendedores(Scanner entrada, Concesionario concesionario) {
        this.entrada = entrada;
        this.concesionario = concesionario;
    }

    public void menuVendedores() {
        int opcion;

        do {
            System.out.println("\n**** Gestion de Vendedores ****");
            System.out.println("1. Registrar vendedor");
            System.out.println("2. Consultar vendedores");
            System.out.println("0. Volver al menu principal");
            System.out.print("Seleccione una opcion: ");

            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {
                case 1:
                    registrarVendedor();
                    break;
                case 2:
                    consultarVendedores();
                    break;
                case 0:
                    System.out.println("Volviendo al menu principal.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    private void registrarVendedor() {
        System.out.println("\n* Registrar vendedor");
        System.out.print("Nombres: ");
        String nombres = entrada.nextLine();
        System.out.print("Apellidos: ");
        String apellidos = entrada.nextLine();
        System.out.print("NIF: ");
        String nif = entrada.nextLine();
        for (Vendedor vendedor : concesionario.getVendedores()) {
            if (vendedor.getNIF().equalsIgnoreCase(nif)) {
                System.out.println("Ya existe un vendedor con ese NIF.");
                return;
            }
            /*Validacion para evitar NIF de vendedores duplicado*/
        }
        System.out.print("Email: ");
        String email = entrada.nextLine();
        System.out.print("Telefono: ");
        String telefono = entrada.nextLine();
        System.out.print("Direccion: ");
        String direccion = entrada.nextLine();

        new Vendedor(
                nombres,
                apellidos,
                nif,
                email,
                telefono,
                direccion,
                concesionario
        );

        System.out.println("Vendedor registrado correctamente.");
    }

    private void consultarVendedores() {
        System.out.println("\n* Vendedores registrados: ");

        if (concesionario.getVendedores().isEmpty()) {
            System.out.println("No hay vendedores registrados.");
            return;
        }

        for (Vendedor vendedor : concesionario.getVendedores()) {
            System.out.println("\nNombres: " + vendedor.getNombres());
            System.out.println("Apellidos: " + vendedor.getApellidos());
            System.out.println("NIF: " + vendedor.getNIF());
            System.out.println("Email: " + vendedor.getEmail());
            System.out.println("Telefono: " + vendedor.getTelefono());
            System.out.println("Direccion: " + vendedor.getDireccion());
        }
    }

}
