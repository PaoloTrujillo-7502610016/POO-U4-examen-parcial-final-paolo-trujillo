package co.edu.udec.poo.paolo.trujillo.ui;

import co.edu.udec.poo.paolo.trujillo.domain.model.Concesionario;
import co.edu.udec.poo.paolo.trujillo.domain.model.Marca;
import co.edu.udec.poo.paolo.trujillo.domain.model.Modelo;
import co.edu.udec.poo.paolo.trujillo.domain.model.Vehiculo;
import co.edu.udec.poo.paolo.trujillo.domain.model.Mantenimiento;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import java.util.Scanner;

public class MenuVehiculos {

    private Scanner entrada;
    private Concesionario concesionario;

    public MenuVehiculos(Scanner entrada, Concesionario concesionario) {
        this.entrada =  entrada;
        this.concesionario = concesionario;
    }

    public void menuVehiculo(){
        int opcion;

        do {
            System.out.println("\n**** Gestion de Vehiculos ***\n");
            System.out.println("1. Agregar Vehiculo");
            System.out.println("2. Consultar Vehiculos");
            System.out.println("3. Buscar vehiculo por numero de bastidor:");
            System.out.println("4. Cambiar estado de un vehiculo");
            System.out.println("5. Agregar mantenimiento a un vehículo");
            System.out.println("6. Consultar mantenimientos de un vehículo");
            System.out.println("7. Eliminar vehiculo");
            System.out.println("0. Volver a menu principal");
            System.out.print("Selecciones una opcion del menu:");
            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {
                case 1:
                    agregarVehiculo();
                    break;

                case 2:
                    consultarVehiculos();
                    break;
                case 3:
                    buscarVehiculoPorBastidor();
                    break;
                case 4:
                    cambiarEstadoVehiculo();
                    break;
                case 5:
                    agregarMantenimiento();
                    break;
                case 6:
                    consultarMantenimientos();
                    break;
                case 7:
                    eliminarVehiculo();
                    break;
                case 0:
                    System.out.println("Volviendo al menu principal.");
                    break;
                default:
                    System.out.println("\n!!Opcion no valida, intente de nuevo...");
            }

        }while(opcion!=0);

    }

    private Modelo seleccionarModelo() {
        if (concesionario.getMarcas().isEmpty()) {
            System.out.println("No hay marcas registradas.");
            System.out.print("¿Desea registrar una marca nueva? (S/N): ");

            String respuesta = entrada.nextLine();

            if (!respuesta.equalsIgnoreCase("S")) {
                return null;
            }

            System.out.print("Nombre de la marca: ");
            String nombreMarca = entrada.nextLine();

            Marca nuevaMarca = new Marca(nombreMarca);
            concesionario.agregarMarca(nuevaMarca);

            MenuModelos menuModelos = new MenuModelos(entrada, concesionario);
            return menuModelos.agregarModelo(nuevaMarca);
        }

        System.out.println("\nSeleccione la marca del vehículo:");
        for (int i = 0; i < concesionario.getMarcas().size(); i++) {
            System.out.println((i + 1) + ". "
                    + concesionario.getMarcas().get(i).getNombre());
        }

        int opcionMarca = entrada.nextInt();
        entrada.nextLine();

        if (opcionMarca < 1 || opcionMarca > concesionario.getMarcas().size()) {
            System.out.println("Opción de marca no válida.");
            return null;
        }

        Marca marcaSeleccionada =
                concesionario.getMarcas().get(opcionMarca - 1);

        if (marcaSeleccionada.getModelos().isEmpty()) {
            System.out.println("Esta marca todavía no tiene modelos registrados.");
            MenuModelos menuModelos = new MenuModelos(entrada, concesionario);
            return menuModelos.agregarModelo(marcaSeleccionada);
        }

        System.out.println("\nModelos de " + marcaSeleccionada.getNombre() + ":");
        for (int i = 0; i < marcaSeleccionada.getModelos().size(); i++) {
            System.out.println((i + 1) + ". "
                    + marcaSeleccionada.getModelos().get(i).getNombre());
        }

        System.out.println("0. Crear un nuevo modelo");
        System.out.print("Seleccione el modelo: ");

        int opcionModelo = entrada.nextInt();
        entrada.nextLine();

        if (opcionModelo == 0) {
            MenuModelos menuModelos = new MenuModelos(entrada, concesionario);
            return menuModelos.agregarModelo(marcaSeleccionada);
        }

        if (opcionModelo < 1
                || opcionModelo > marcaSeleccionada.getModelos().size()) {
            System.out.println("Opción de modelo no válida.");
            return null;
        }

        return marcaSeleccionada.getModelos().get(opcionModelo - 1);
    }

    public void agregarVehiculo(){
        System.out.println("\n* Agregar Vehiculo:");
        Modelo modeloSeleccionado = seleccionarModelo();
        if (modeloSeleccionado == null) {
            return;
        }
        System.out.println("Numero de bastidor:");
        String numeroBastidor = entrada.nextLine();
        if (concesionario.buscarVehiculoPorBastidor(numeroBastidor) != null) {
            /*Validacion para evitar crear bastidores duplicados*/
            System.out.println("Ya existe un vehículo con ese número de bastidor.");
            return;
        }
        System.out.println("Numero de Placa:");
        String numeroPlaca = entrada.nextLine();
        System.out.println("Tipo de Vehiculo:");
        String tipoVehiculo = entrada.nextLine();
        System.out.println("Año de fabricacion:");
        Integer anioFabricacion = entrada.nextInt();
        entrada.nextLine();
        System.out.println("Color:");
        String color = entrada.nextLine();
        System.out.println("Condicion del vehiculo (Nuevo o Usado):");
        String condicion = entrada.nextLine();
        System.out.println("Estado del vehiculo (Disponible, Vendido, Agotado, Encargado a tienda):");
        String estado = entrada.nextLine();
        System.out.println("Origen del vehiculo (Stock o encargado a tienda):");
        String origen = entrada.nextLine();

        new Vehiculo(
                modeloSeleccionado,
                concesionario,
                numeroBastidor,
                numeroPlaca,
                tipoVehiculo,
                anioFabricacion,
                color,
                condicion,
                estado,
                origen
        );
        System.out.println("\nEl vehiculo se ha registrado correctamente.\n");
    }



    public void consultarVehiculos(){
        System.out.println("\n* Consulta de vehiculos registrados:\n");

        if(concesionario.getVehiculos().isEmpty()){
            /*Se valida que la coleccion de vehiculos en Convesionario no esté vacia*/
            System.out.println("No hay vehiculos registrados.");
            return;
        }

        for (Vehiculo vehiculo : concesionario.getVehiculos()){
            System.out.println("\nNumero de bastidor: " + vehiculo.getNumeroBastidor());
            System.out.println("Marca: " + vehiculo.getModelo().getMarca().getNombre());
            System.out.println("Modelo: " + vehiculo.getModelo().getNombre());
            System.out.println("Tipo de Vehiculo: " + vehiculo.getTipoVehiculo());
            System.out.println("Año de fabricacion: " + vehiculo.getAnioFabricacion());
            System.out.println("Color: " + vehiculo.getColor());
            System.out.println("Estado del vehiculo: " + vehiculo.getEstado());
        }

    }

    private void buscarVehiculoPorBastidor(){
        System.out.println("\n* Buscar vehiculo por numero de bastidor *");
        System.out.println("\nIngrese el numero de bastidor:");
        String bastidorIngresado = entrada.nextLine();

        Vehiculo vehiculo = concesionario.buscarVehiculoPorBastidor(bastidorIngresado);
        System.out.println("\nResultado de la busqueda:");
        if(vehiculo == null){
            System.out.println("\nNo se encontro el vehiculo consultado");
            return;
        }
        System.out.println("\nDatos del vehiculo:");
        System.out.println("Numero de bastidor: " + vehiculo.getNumeroBastidor());
        System.out.println("Marca: " + vehiculo.getModelo().getMarca().getNombre());
        System.out.println("Modelo: " + vehiculo.getModelo().getNombre());
        System.out.println("Tipo: " + vehiculo.getTipoVehiculo());
        System.out.println("Año: " + vehiculo.getAnioFabricacion());
        System.out.println("Color: " + vehiculo.getColor());
        System.out.println("Estado: " + vehiculo.getEstado());
    }

    private void cambiarEstadoVehiculo(){
        System.out.println("\n* Cambiar estado de un vehiculo *");
        System.out.println("\nIngrese el numero de bastidor:");
        String bastidorIngresado = entrada.nextLine();

        Vehiculo vehiculo = concesionario.buscarVehiculoPorBastidor(bastidorIngresado);
        System.out.println("\nResultado de la busqueda:");
        if(vehiculo == null){
            System.out.println("\nNo se encontro el vehiculo consultado");
            return;
        }
        System.out.println("\nEstado actual del vehiculo: "+vehiculo.getEstado());
        System.out.println("Estados disponibles: Disponible, Vendido, Agotado, Encargado a tienda");
        System.out.print("Ingrese el nuevo estado: ");
        String nuevoEstado = entrada.nextLine().trim();

        if (!nuevoEstado.equalsIgnoreCase("Disponible")
                && !nuevoEstado.equalsIgnoreCase("Vendido")
                && !nuevoEstado.equalsIgnoreCase("Agotado")
                && !nuevoEstado.equalsIgnoreCase("Encargado a tienda")) {
            System.out.println("Estado no valido. No se realizaron cambios.");
            return;
        }
        vehiculo.cambiarEstado(nuevoEstado);
        System.out.println("El estado del vehiculo se actualizo correctamente.");
    }

    private void agregarMantenimiento() {
        System.out.println("\n* Agregar mantenimiento a un vehículo ");
        System.out.print("Ingrese el número de bastidor: ");
        String bastidor = entrada.nextLine();
        Vehiculo vehiculo = concesionario.buscarVehiculoPorBastidor(bastidor);
        if (vehiculo == null) {
            System.out.println("No se encontró un vehículo con ese número de bastidor.");
            return;
        }
        System.out.println("Vehículo: "
                + vehiculo.getModelo().getMarca().getNombre() + " "
                + vehiculo.getModelo().getNombre());
        System.out.print("Fecha del mantenimiento (AAAA-MM-DD): ");
        String fechaMantenimiento = entrada.nextLine();
        System.out.print("Descripción del mantenimiento: ");
        String descripcion = entrada.nextLine();
        System.out.print("Tipo de mantenimiento: ");
        String tipo = entrada.nextLine();

        new Mantenimiento(fechaMantenimiento, descripcion, tipo, vehiculo);
        System.out.println("El mantenimiento se registró correctamente.");
    }

    private void consultarMantenimientos() {
        System.out.println("\n* Consultar mantenimientos de un vehículo ");
        System.out.print("Ingrese el número de bastidor: ");
        String bastidor = entrada.nextLine();
        Vehiculo vehiculo = concesionario.buscarVehiculoPorBastidor(bastidor);
        if (vehiculo == null) {
            System.out.println("No se encontró un vehículo con ese número de bastidor.");
            return;
        }
        System.out.println("\nVehículo: "
                + vehiculo.getModelo().getMarca().getNombre() + " "
                + vehiculo.getModelo().getNombre());
        if (vehiculo.getMantenimientos().isEmpty()) {
            System.out.println("Este vehículo no tiene mantenimientos registrados.");
            return;
        }
        System.out.println("\nMantenimientos registrados:");

        for (Mantenimiento mantenimiento : vehiculo.getMantenimientos()) {
            System.out.println("Fecha: " + mantenimiento.getFechaMantenimiento());
            System.out.println("Tipo: " + mantenimiento.getTipoMantenimiento());
            System.out.println("Descripción: " + mantenimiento.getDescripcion());
        }
    }

    private void eliminarVehiculo(){
        System.out.println("\n* Eliminar un vehiculo *");
        System.out.println("\nIngrese el numero de bastidor:");
        String bastidorIngresado = entrada.nextLine();

        Vehiculo vehiculo = concesionario.buscarVehiculoPorBastidor(bastidorIngresado);
        System.out.println("\nResultado de la busqueda:");
        if(vehiculo == null){
            System.out.println("\nNo se encontro el vehiculo consultado");
            return;
        }

        boolean eliminadodePuntoVenta = vehiculo.getPuntoVenta().eliminarVehiculo(vehiculo);
        boolean eliminadodeModelo = vehiculo.getModelo().eliminarVehiculo(vehiculo);

        if (eliminadodePuntoVenta && eliminadodeModelo) {
            System.out.println("El vehiculo se elimino correctamente.");
        } else {
            System.out.println("No se pudo eliminar el vehiculo de todas sus relaciones.");
        }

    }
}
