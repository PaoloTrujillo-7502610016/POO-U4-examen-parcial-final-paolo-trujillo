package co.edu.udec.poo.paolo.trujillo.ui;


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        System.out.println("\n***** Sistema de Concesionario *****");
        System.out.println("Desarrollado por Paolo Trujillo Artunduaga  ");

        Scanner entrada = new Scanner(System.in);
        //Instancia de menuPrincipal
        MenuPrincipal menuPrincipal = new MenuPrincipal(entrada);
        menuPrincipal.mostrarMenu();

    }

}
