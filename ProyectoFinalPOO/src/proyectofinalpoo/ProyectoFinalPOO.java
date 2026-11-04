/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectofinalpoo;

import gestion.AdministracionZonaPesquera;
import utilidades.Utilidades;

/**
 *
 * @author jimiv
 */
public class ProyectoFinalPOO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        AdministracionZonaPesquera adminZona = new AdministracionZonaPesquera();
        Utilidades.utilidades();
        
        Integer opcion;
        menu();
        opcion = Utilidades.leer.nextInt();
        switch(opcion){
            case 2 -> adminZona.mostrarMenu();
            case 5 -> System.out.println("Saliendo....");
            default -> System.out.println("Error. opción erronea...");
        }
    }
    

    public static void menu(){
    System.out.println(String.format("""
                                        1.- Administrar Usuarios
                                        1.- Administrar Zonas Pesqueras
                                        2.- Administrar Barco de pesca
                                        3.- Administrar Barco de pasajeros
                                        4.- Administrar Barco de carga
                                        5.- Salir
                                        > """));
}
}
