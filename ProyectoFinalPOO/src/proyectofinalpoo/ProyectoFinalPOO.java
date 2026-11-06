/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectofinalpoo;

import gestion.AdministracionPuerto;
import gestion.AdministracionZonaPesquera;
import utilidades.Utilidades;
import static utilidades.Utilidades.leer;

/**
 *
 * @author jimiv
 */
public class ProyectoFinalPOO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        //atributos
        AdministracionZonaPesquera adminZona = new AdministracionZonaPesquera();
        AdministracionPuerto adminPuerto = new AdministracionPuerto();
        Utilidades.utilidades();
        
        //variable
        Integer opcion;
        do{
            menu();
            opcion = Utilidades.validaicionIntTry(leer);
            switch(opcion){
                //case1->
                case 2 -> adminPuerto.mostrarMenu();
                case 3 -> adminZona.mostrarMenu();
                //case 4 ->
                default -> System.out.println("Error. opción erronea...");
                case 20 ->System.out.println("Hasta luego, saliendo del programa...");
            }
        }while(opcion!=20);
    }
    

    public static void menu(){
    System.out.println(String.format("""
                                        1.- Administrar Usuarios
                                        2.- Administrar Puerto
                                        3.- Administrar Zonas Pesqueras
                                        4.- Administrar Barco de pesca
                                        5.- Administrar Barco de pasajeros
                                        6.- Administrar Barco de carga
                                        
                                        20.- Salir
                                        > """));
    }
    
    public static void menuAdministrativo(){
        
    }
}
