package co.edu.udec.poo.paolo.trujillo.ui;
import co.edu.udec.poo.paolo.trujillo.domain.model.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;
import java.util.List;
import java.text.NumberFormat;
import java.util.Locale;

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
            System.out.println("1. Registrar Venta");
            System.out.println("2. Consultar ventas del concesionario");
            System.out.println("0. Volver al menu principal");
            System.out.print("Seleccione una opcion: ");

            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {
                case 1:
                    seleccionarPuntoVenta();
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

    private void seleccionarPuntoVenta() {
        System.out.println("\n* Seleccionar punto de venta");
        System.out.println("1. Concesionario");

        for (int i = 0; i < concesionario.getServiciosOficiales().size(); i++) {
            System.out.println((i + 2) + ". "
                    + concesionario.getServiciosOficiales().get(i).getNombre());
        }

        System.out.println("0. Volver");
        System.out.print("Seleccione una opción: ");

        int opcion = entrada.nextInt();
        entrada.nextLine();

        if (opcion == 0) {
            return;
        }

        if (opcion == 1) {
            registrarVenta(concesionario);
            return;
        }

        int indiceServicio = opcion - 2;

        if (indiceServicio >= 0
                && indiceServicio < concesionario.getServiciosOficiales().size()) {
            ServicioOficial servicio =
                    concesionario.getServiciosOficiales().get(indiceServicio);

            registrarVenta(servicio);
        } else {
            System.out.println("Opción no válida.");
        }
    }

    private void registrarVenta(PuntoVenta puntoVenta) {
        NumberFormat formatoDinero =
                NumberFormat.getNumberInstance(Locale.forLanguageTag("es-CO"));
        formatoDinero.setMaximumFractionDigits(2);
        System.out.println("\n* Registrar nueva venta ");

        //Seleccionar el vehículo
        System.out.print("Numero de bastidor del vehiculo: ");
        String bastidor = entrada.nextLine();

        Vehiculo vehiculo = puntoVenta.buscarVehiculoPorBastidor(bastidor);

        if (vehiculo == null) {
            System.out.println("No se encontro el vehiculo con ese bastidor.");
            return;
        }

        if (!vehiculo.getEstado().equalsIgnoreCase("Disponible")) {
            System.out.println("El vehiculo no esta disponible para la venta.");
            return;
        }

        // Seleccionar un vendedor
        if (puntoVenta.getVendedores().isEmpty()) {
            System.out.println("No hay vendedores registrados. Registre uno antes de continuar.");
            return;
        }

        System.out.println("\nVendedores registrados:");
        for (Vendedor vendedor : puntoVenta.getVendedores()) {
            System.out.println(vendedor.getNIF()+" - "+vendedor.getNombres()+" "+vendedor.getApellidos());
        }

        System.out.print("Ingrese el NIF del vendedor: ");
        String nifVendedor = entrada.nextLine();

        Vendedor vendedorSeleccionado = null;

        for (Vendedor vendedor : puntoVenta.getVendedores()) {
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
        System.out.print("Medio de pago (Efectivo, Tarjeta):");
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
                puntoVenta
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

        List<EquipamientoModelo> equipamientos = vehiculo.getModelo().getEquipamientos();

        if (!equipamientos.isEmpty()) {
            System.out.println("\nAgregar equipamientos a la venta?");
            System.out.println("1. Sí");
            System.out.println("2. No");
            System.out.print("Seleccione una opción: ");

            int agregar = entrada.nextInt();
            entrada.nextLine();

            if (agregar == 1) {
                System.out.println("\nEquipamientos disponibles:");

                for (int i = 0; i < equipamientos.size(); i++) {
                    EquipamientoModelo em = equipamientos.get(i);
                    System.out.println((i + 1) + ". " + em.getTipo()
                            + " - $" + formatoDinero.format(em.getPrecio()));
                }

                System.out.print("Seleccione el equipamiento: ");
                int seleccion = entrada.nextInt();
                entrada.nextLine();

                if (seleccion >= 1 && seleccion <= equipamientos.size()) {
                    EquipamientoModelo em = equipamientos.get(seleccion - 1);

                    System.out.print("Ingrese la cantidad: ");
                    int cantidad = entrada.nextInt();
                    entrada.nextLine();

                    if (cantidad > 0) {
                        new DetalleVentaEquipamiento(
                                cantidad,
                                em.getPrecio(),
                                venta,
                                em.getEquipamiento()
                        );

                        System.out.println("Equipamiento agregado a la venta.");
                    } else {
                        System.out.println("La cantidad debe ser mayor que cero.");
                    }
                } else {
                    System.out.println("Selección no válida.");
                }
            }
        }


        // Actualizar el estado del vehículo
        vehiculo.cambiarEstado("Vendido");

        System.out.println("\nVenta registrada correctamente.");
        System.out.println("Cliente: "+cliente.getNombres()+" "+ cliente.getApellidos());
        System.out.println("Vehiculo: "+vehiculo.getNumeroBastidor());
        System.out.println("Vendedor: "+vendedorSeleccionado.getNombres()+" "+vendedorSeleccionado.getApellidos());
        System.out.println("Total de la venta: $"
                + formatoDinero.format(venta.calcularTotal()));
    }

    private void consultarVentas() {
        System.out.println("\n* Ventas registradas");

        imprimirVentas(concesionario);

        for (ServicioOficial servicio : concesionario.getServiciosOficiales()) {
            imprimirVentas(servicio);
        }
    }

    private void imprimirVentas(PuntoVenta puntoVenta) {
        if (puntoVenta.getVentas().isEmpty()) {
            return;
        }

        System.out.println("\nPunto de venta: " + puntoVenta.getNombre());

        int numeroVenta = 1;

        NumberFormat formatoDinero =
                NumberFormat.getNumberInstance(Locale.forLanguageTag("es-CO"));
        formatoDinero.setMaximumFractionDigits(2);

        for (Venta venta : puntoVenta.getVentas()) {
            System.out.println("\nVenta " + numeroVenta);
            System.out.println("Cliente: " + venta.getCliente().getNombres()
                    + " " + venta.getCliente().getApellidos());
            System.out.println("Vendedor: " + venta.getVendedor().getNombres()
                    + " " + venta.getVendedor().getApellidos());
            System.out.println("Fecha: " + venta.getFechaVenta());

            for (DetalleVenta detalle : venta.getDetallesVenta()) {
                Vehiculo vehiculo = detalle.getVehiculo();
                System.out.println("Vehículo vendido: "
                        + vehiculo.getModelo().getMarca().getNombre()
                        + " " + vehiculo.getModelo().getNombre());
                System.out.println("Bastidor: " + vehiculo.getNumeroBastidor());
                System.out.println("Precio: $" + formatoDinero.format(detalle.getPrecioVenta()));
                System.out.println("Descuento aplicado: "
                        + detalle.getDescuentoAplicado() + "%");
                System.out.println("Subtotal del vehículo: $"
                        + formatoDinero.format(detalle.calcularSubtotal()));
                System.out.println("Fecha de entrega: " + detalle.getFechaEntrega());
            }
            for (DetalleVentaEquipamiento detalle : venta.getDetallesEquipamiento()) {
                System.out.println("Equipamiento: "
                        + detalle.getEquipamiento().getNombre()
                        + " | Cantidad: " + detalle.getCantidad()
                        + " | Subtotal: $" + formatoDinero.format(detalle.calcularSubtotal()));
            }
            System.out.println("Medio de pago: " + venta.getMedioPago());
            System.out.println("Modalidad de pago: " + venta.getModalidadPago());
            System.out.println("Total: $" + formatoDinero.format(venta.calcularTotal()));

            numeroVenta++;
        }

    }


}