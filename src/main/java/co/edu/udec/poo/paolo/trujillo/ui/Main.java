package co.edu.udec.poo.paolo.trujillo.ui;


import co.edu.udec.poo.paolo.trujillo.domain.model.Concesionario;
import co.edu.udec.poo.paolo.trujillo.domain.model.Marca;
import co.edu.udec.poo.paolo.trujillo.domain.model.Modelo;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        System.out.println("\n***** Sistema de Concesionario *****");
        System.out.println("Desarrollado por Paolo Trujillo Artunduaga  ");

        //Instancia de Concesionario:
        Concesionario concesionario = new Concesionario(
                "Concesionario Sede Principal",
                "800935785-2",
                "Cra 7 #24-89",
                "Bogota",
                "Cundinamarca");

        //Instancia de Marca:
        Marca marca = new Marca("Toyota");
        concesionario.agregarMarca(marca);
        marca = new Marca("Ford");
        concesionario.agregarMarca(marca);
        marca = new Marca("Volkswagen");
        concesionario.agregarMarca(marca);

        //Instancia de Modelo:
        Modelo modelo = new Modelo(
                "Tacoma",
                75800000,
                3,
                "10",
                3500,
                6,
                1000,
                "Camioneta",
                800,
                "Mecanica",
                "15 km/l",
                "Sonido Estereo",
                "Extendida",
                marca);



        Scanner entrada = new Scanner(System.in);
        //Instancia de menuPrincipal
        MenuPrincipal menuPrincipal = new MenuPrincipal(entrada, concesionario, modelo);/*Recibe como parametros los objetos de concesionario, modelo*/
        menuPrincipal.mostrarMenu();
        entrada.close();

    }

}
