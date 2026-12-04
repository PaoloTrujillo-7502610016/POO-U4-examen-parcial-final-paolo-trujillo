package co.edu.udec.poo.paolo.trujillo.ui;

import co.edu.udec.poo.paolo.trujillo.domain.model.Concesionario;
import co.edu.udec.poo.paolo.trujillo.domain.model.Marca;
import co.edu.udec.poo.paolo.trujillo.domain.model.Modelo;
import co.edu.udec.poo.paolo.trujillo.domain.model.Vehiculo;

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
            System.out.println("5. Eliminar vehiculo");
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
            System.out.println("No hay marcas registradas en el concesionario.");
            return null;
        }

        System.out.println("\nSeleccione la marca:");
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

        Marca marca = concesionario.getMarcas().get(opcionMarca - 1);

        if (marca.getModelos().isEmpty()) {
            System.out.println("La marca seleccionada no tiene modelos registrados.");
            return null;
        }

        System.out.println("\nSeleccione el modelo:");
        for (int i = 0; i < marca.getModelos().size(); i++) {
            System.out.println((i + 1) + ". "
                    + marca.getModelos().get(i).getNombre());
        }

        int opcionModelo = entrada.nextInt();
        entrada.nextLine();

        if (opcionModelo < 1 || opcionModelo > marca.getModelos().size()) {
            System.out.println("Opción de modelo no válida.");
            return null;
        }

        return marca.getModelos().get(opcionModelo - 1);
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
