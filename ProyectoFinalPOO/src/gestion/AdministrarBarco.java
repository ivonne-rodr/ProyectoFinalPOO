/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Barco;
import clases.BarcoCarga;
import clases.BarcoPasajero;
import clases.BarcoPesca;
import java.util.ArrayList;


/**
 *
 * @author Lía
 */


public class AdministrarBarco {
 
      private ArrayList<BarcoPesca> barcosPesca = new ArrayList();
    private ArrayList<BarcoCarga> barcosCarga = new ArrayList();
    private ArrayList<BarcoPasajero> barcosPasajero = new ArrayList();
    private ArrayList<Barco> barcos= new ArrayList();


    public void mostrarMenu(){
        System.out.println("""
                                    1.- Barco de Pesca
                                    2.- Barco de Carga
                                    3.- Basco de Pasajeros""");
    }
    
    
    public void subMenuPesquero(){
         System.out.println("""      
                                    1.- Registrar Barco Pesquero
                                    2.- Editar Barco Pesquero
                                    3.- Consultar Barco Pesquero
                                    4.- Eliminar Barco Pesquero
                                    5.- Salir
                                    < """);
         }

    public void subMenuPasajero(){
        System.out.println("""
                                    1.- Registrar Barco de Pasajeros
                                    2.- Editar Barco de Pasajeros
                                    3.- Consultar Barco de Pasajeros
                                    4.- Eliminar Barco de Pasajeros
                                    5.- Salir
                                    < """);
    }
    }





    public void subMenuCarga(){
            System.out.println("""
                                   1.-Registrar Barco de carga
                                   2.-Editar Barco de carga
                                   3.-Eliminar Barco de carga
                                       4.-Consultar Barco de carga"""
                                                    );
    }

    public boolean hayBarcos(ArrayList<Barco> barcos){
    return barcos.isEmpty() && barcos != null;
    }

    public void mostrarBarco(ArrayList<BarcoCarga> barcosCarga ){
       

        Integer identificador = 1;
        for(Barco b : barcos){
                System.out.println(String.format("""
                                                 
        %d.- Matricula del Barco: %s
        Bandera del Barco: %s
        Nombre del barco: %s
        Peso del Barco: %.2f 
        Botadura del Barco: %tD
        Cantidad de Contenedores: %d
        """,
        identificador,
        b.getMatricula(),
        b.getBandera(),
        b.getNombre(),
        b.getPeso(),
        b.getBotadura(),
       

        }



    }













    public void registrarBarcoCarga(){

    if( barcos. ) {
    System.out.println(“No hay barcos registrados”);
    return;
    }


            System.out.println(” Ingresa la bandera del barco (Pais): ”);
            String bandera = Utilidades.leer.nextLine();

                    System.out.println(“Ingresa el peso del barco: );
                    Integer peso = Utilidades.leerInteger(leer);

                    System.out.println(“Ingresa la botadura del barco: );
                    String botadura = Utilidades.leerFecha(leer);

                    System.out.println(“Ingresa el tip
                    Integer cantidadCarga = atributoBarcoCarga();



    }		


}
