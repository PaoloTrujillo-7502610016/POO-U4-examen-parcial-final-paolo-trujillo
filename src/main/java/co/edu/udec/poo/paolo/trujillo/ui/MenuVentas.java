package co.edu.udec.poo.paolo.trujillo.ui;

import co.edu.udec.poo.paolo.trujillo.domain.model.*;

import java.time.LocalDate;
import java.time.LocalTime;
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
            System.out.println("\n**** Registro de Ventas ****");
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
        System.out.println("\n* Registrar nueva venta ");

        //Seleccionar el vehículo
        System.out.print("Numero de bastidor del vehiculo: ");
        String bastidor = entrada.nextLine();

        Vehiculo vehiculo = concesionario.buscarVehiculoPorBastidor(bastidor);

        if (vehiculo == null) {
            System.out.println("No se encontro el vehiculo con ese bastidor.");
            return;
        }

        if (!vehiculo.getEstado().equalsIgnoreCase("Disponible")) {
            System.out.println("El vehiculo no esta disponible para la venta.");
            return;
        }

        // Seleccionar un vendedor
        if (concesionario.getVendedores().isEmpty()) {
            System.out.println("No hay vendedores registrados. Registre uno antes de continuar.");
            return;
        }

        System.out.println("\nVendedores registrados:");
        for (Vendedor vendedor : concesionario.getVendedores()) {
            System.out.println(vendedor.getNIF()+" - "+vendedor.getNombres()+" "+vendedor.getApellidos());
        }

        System.out.print("Ingrese el NIF del vendedor: ");
        String nifVendedor = entrada.nextLine();

        Vendedor vendedorSeleccionado = null;

        for (Vendedor vendedor : concesionario.getVendedores()) {
            if (vendedor.getNIF().equalsIgnoreCase(nifVendedor)) {
                vendedorSeleccionado = vendedor;
                break;
            }
        }

        if (vendedorSeleccionado == null) {
            System.out.println("No se encontro el vendedor.");
            return;
        }

        // Registrar el cliente durante la venta
        System.out.println("\n* Datos del cliente ");
        System.out.print("Nombres: ");
        String nombres = entrada.nextLine();
        System.out.print("Apellidos: ");
        String apellidos = entrada.nextLine();
        System.out.print("NIF: ");
        String nifCliente = entrada.nextLine();
        System.out.print("Email: ");
        String email = entrada.nextLine();
        System.out.print("Telefono: ");
        String telefono = entrada.nextLine();
        System.out.print("Direccion: ");
        String direccion = entrada.nextLine();
        System.out.print("Tipo de cliente (Persona o Empresa): ");
        String tipoCliente = entrada.nextLine();

        Cliente cliente = new Cliente(
                nombres,
                apellidos,
                nifCliente,
                email,
                telefono,
                direccion,
                tipoCliente
        );

        // Datos de la venta
        System.out.println("\n* Datos de la venta ");
        System.out.print("Medio de pago: ");
        String medioPago = entrada.nextLine();
        System.out.print("Modalidad de pago (Contado o Credito): ");
        String modalidadPago = entrada.nextLine();
        System.out.print("Motivo de financiamiento (si aplica): ");
        String motivoFinanciamiento = entrada.nextLine();
        System.out.print("Metodo de contacto inicial: ");
        String metodoContactoInicial = entrada.nextLine();
        System.out.print("Fuente de referencia: ");
        String fuenteReferencia = entrada.nextLine();
        System.out.print("Motivo de compra: ");
        String motivoCompra = entrada.nextLine();
        System.out.print("Calificacion de satisfaccion (De 1 a 5): ");
        String calificacionSatisfaccion = entrada.nextLine();
        System.out.print("Fecha de entrega (AAAA-MM-DD): ");
        LocalDate fechaEntrega = LocalDate.parse(entrada.nextLine());

        Venta venta = new Venta(
                LocalDate.now(),
                LocalTime.now().toString(),
                medioPago,
                modalidadPago,
                motivoFinanciamiento,
                metodoContactoInicial,
                fuenteReferencia,
                motivoCompra,
                calificacionSatisfaccion,
                cliente,
                vendedorSeleccionado,
                concesionario
        );

        // Crear el detalle de venta con el precio del modelo
        double precio = vehiculo.getModelo().getPrecio();
        double descuento = vehiculo.getModelo().getDescuento();

        new DetalleVenta(
                precio,
                descuento,
                fechaEntrega,
                venta,
                vehiculo
        );

        // Actualizar el estado del vehículo
        vehiculo.cambiarEstado("Vendido");

        System.out.println("\nVenta registrada correctamente.");
        System.out.println("Cliente: "+cliente.getNombres()+" "+ cliente.getApellidos());
        System.out.println("Vehiculo: "+vehiculo.getNumeroBastidor());
        System.out.println("Vendedor: "+vendedorSeleccionado.getNombres()+" "+vendedorSeleccionado.getApellidos());
        System.out.println("Total de la venta: "+ venta.calcularTotal());
    }

    private void consultarVentas() {
        System.out.println("\n* Ventas registradas: ");

        if (concesionario.getVentas().isEmpty()) {
            System.out.println("No hay ventas registradas.");
            return;
        }

        int numeroVenta = 1;

        for (Venta venta : concesionario.getVentas()) {
            System.out.println("\nVenta " + numeroVenta+ ": ");
            System.out.println("\nCliente: " +venta.getCliente().getNombres()+" "+ venta.getCliente().getApellidos());
            System.out.println("\nVendedor: " +venta.getVendedor().getNombres()+" "+ venta.getVendedor().getApellidos());
            System.out.println("\nPunto de venta: " +venta.getPuntoVenta().getNombre());
            System.out.println("\nFecha de venta: " +venta.getFechaVenta());
            for (DetalleVenta detalle : venta.getDetallesVenta()) {
                System.out.println("Vehículo vendido: "+ detalle.getVehiculo().getNumeroBastidor());
            }
            System.out.println("\nMedio de pago: " +venta.getMedioPago());
            System.out.println("\nModalidad de pago: " +venta.getModalidadPago());
            System.out.println("Total de la venta: $" + venta.calcularTotal());

            numeroVenta++;
        }
    }

}