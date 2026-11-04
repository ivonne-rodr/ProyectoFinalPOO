/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectofinalpoo;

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
        AdministracionZonaPesquera adminZona = new AdministracionZonaPesquera();
        Utilidades.utilidades();
        Integer opcion;
        do{
            menu();
            opcion = Utilidades.validaicionIntTry(leer);
            switch(opcion){
                //case1->
                case 2 -> adminZona.mostrarMenu();

                case 5 -> System.out.println("Saliendo....");
                default -> System.out.println("Error. opción erronea...");
                case 6 ->System.out.println("Hasta luego, saliendo del programa...");
            }
        }while(opcion!=6);
    }
    

    public static void menu(){
    System.out.println(String.format("""
                                        1.- Administrar Usuarios
                                        2.- Administrar Zonas Pesqueras
                                        3.- Administrar Barco de pesca
                                        4.- Administrar Barco de pasajeros
                                        5.- Administrar Barco de carga
                                        6.- Salir
                                        > """));
}
}
