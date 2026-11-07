/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Barco;
import clases.BarcoCarga;
import clases.BarcoPasajero;
import clases.BarcoPesca;
import clases.Especie;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import utilidades.Utilidades;
import static utilidades.Utilidades.leer;


/**
 *
 * @author Lía
 */
public class AdministracionBarco {
   public final ArrayList <Barco> barcos = new ArrayList();
   public final ArrayList <BarcoPesca> barcosPesca = new ArrayList();
   public final ArrayList <BarcoCarga> barcosCarga = new ArrayList();
   public final ArrayList <BarcoPasajero> barcosPasajeros = new ArrayList();

   public static void menuTipoBarco(){
       System.out.println("""
                          1.-Barco Pesca
                          2.-Barco Carga
                          3.-Barco Pasajeros
                          """);
   }
   
   
    public  void registrarBarcos(Integer opc){

        if(Utilidades.abortarFuncion(leer)){
            System.out.println("Saliendo...");
            return;
        }
        
        
        
        
        System.out.println("Ingresa la bandera del barco (Pais): ");
            String bandera = Utilidades.leer.nextLine();

        System.out.println("Ingresa el nombre del barco: ");
            String nombre = Utilidades.leer.nextLine();

        System.out.println("Ingresa el peso del barco: ");
            Double peso = Utilidades.leerDouble(leer);

        System.out.println("Ingresa la botadura del barco: " );
            Date botadura = Utilidades.verificarConvertirFecha();

            
        switch(opc){
            
            case 1 ->{
                
                Double cantidadToneladas;
                ArrayList<Especie> especies = new ArrayList();

                System.out.println("Ingresa la cantidad de toneladas del barco: ");
                cantidadToneladas = Utilidades.leerDouble(leer);

                Integer contador=1;
                System.out.println("Ingresa especies que habitan la zona pesquera "
                        + "(Deje un salto de linea para terminar): ");
                 String especimen;

                 do{
                     System.out.print(contador++ + ".-" );
                     especimen = Utilidades.leer.nextLine();
                     if( !especimen.isBlank() ){
                         especies.add(new Especie(especimen));

                     }
                 }while( !especimen.isBlank() );

                Barco barcoPesca = new BarcoPesca(bandera, nombre, peso, botadura,
                        cantidadToneladas, especies);

                barcos.add(barcoPesca);
            }
            
            case 2 ->{
                Integer cantidadContenedores;
                System.out.println("Ingresa la cantidad de contenendores "
                        + "del barco: ");
                cantidadContenedores = Utilidades.leerInteger(leer);
                
                Barco barcoCarga = new BarcoCarga(bandera, nombre, peso, botadura,
                                       cantidadContenedores);
                
                barcos.add(barcoCarga);
            }
            
            case 3 ->{
                Integer cantidadPasajeros;
                Integer numeroPisos;
                String tipoViaje;
                
                System.out.println("Ingrese la cantidad de Pasajeros: ");
                cantidadPasajeros = Utilidades.leerInteger(leer);
                System.out.println("Ingrese la cantidad de pisos: ");
                numeroPisos = Utilidades.leerInteger(leer);
                System.out.println("Ingresa el tipo de viaje: ");
                tipoViaje = Utilidades.leer.nextLine();
                
            Barco barcoPasajero = new BarcoPasajero(bandera,nombre,peso,
                           botadura, cantidadPasajeros, numeroPisos,tipoViaje);
            barcos.add(barcoPasajero);
            
            }
            
            
            
                
        }
        


            







       



    }
 
   
   
   
   
   
  
}
