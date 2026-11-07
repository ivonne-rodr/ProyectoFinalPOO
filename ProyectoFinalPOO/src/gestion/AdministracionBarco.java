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
   
   public void mostrarBarcos(){
       
       Integer identificador = 1;
        for(Barco b : barcos){
                System.out.println(String.format("""
                                                 
                            %d.- Matricula del Barco: %s
                            Bandera del Barco: %s
                            Nombre del barco: %s
                            Peso del Barco: %.2f 
                            Botadura del Barco: %tD
                            """,
                            identificador,
                            b.getMatricula(),
                            b.getBandera(),
                            b.getNombre(),
                            b.getPeso(),
                            b.getBotadura()));

        }
   }
   
   
   //recibe la opcion que se lee en ProyectoFinalPOO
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

                BarcoPesca barcoPesca = new BarcoPesca(bandera, nombre, peso, botadura,
                        cantidadToneladas, especies);
                
                System.out.println("Así quedó registrado tu barco: ");
                System.out.println(String.format("""
                                                 
                            - Matricula del Barco: %s
                            Bandera del Barco: %s
                            Nombre del barco: %s
                            Peso del Barco: %.2f 
                            Botadura del Barco: %tD
                            Cantidad de Toneladas: %s
                            """,
                            barcoPesca.getMatricula(),
                            barcoPesca.getBandera(),
                            barcoPesca.getNombre(),
                            barcoPesca.getPeso(),
                            barcoPesca.getBotadura(),
                            barcoPesca.getCantidadToneladas()));
                
                System.out.println("Especies de la zona: " );
                for(Especie e : barcoPesca.getEspecies()){
                    System.out.println(String.format("""
                                                      Nombre de especie:%s
                                                      """,
                                                      e.getNombreEspeciePez()));
                    }
            
                
            if(Utilidades.editarDatos()){
                edicionBarco();
            }
            
                barcos.add(barcoPesca);
                barcosPesca.add(barcoPesca);
                System.out.println("El barco fue registrado correctamente.");
            }
            
            case 2 ->{
                Integer cantidadContenedores;
                System.out.println("Ingresa la cantidad de contenendores "
                        + "del barco: ");
                cantidadContenedores = Utilidades.leerInteger(leer);
                
                BarcoCarga barcoCarga = new BarcoCarga(bandera, nombre, peso, botadura,
                                       cantidadContenedores);
                
                
               System.out.println("Así quedó registrado tu barco: ");
                System.out.println(String.format("""
                                                 
                            - Matricula del Barco: %s
                            Bandera del Barco: %s
                            Nombre del barco: %s
                            Peso del Barco: %.2f 
                            Botadura del Barco: %tD
                            Cantidad de contenedores: %s
                            """,
                            barcoCarga.getMatricula(),
                            barcoCarga.getBandera(),
                            barcoCarga.getNombre(),
                            barcoCarga.getPeso(),
                            barcoCarga.getBotadura(),
                            barcoCarga.getCantidadContenedores()));
                
                if(Utilidades.editarDatos()){
                   edicionBarco();
                }
                
                barcos.add(barcoCarga);
                barcosCarga.add(barcoCarga);
                System.out.println("El barco fue registrado correctamente.");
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
                
            BarcoPasajero barcoPasajero = new BarcoPasajero(bandera,nombre,peso,
                           botadura, cantidadPasajeros, numeroPisos,tipoViaje);
            
            System.out.println("Así quedó registrado tu barco: ");
                System.out.println(String.format("""
                                                 
                            - Matricula del Barco: %s
                            Bandera del Barco: %s
                            Nombre del barco: %s
                            Peso del Barco: %.2f 
                            Botadura del Barco: %tD
                            Cantidad de Pasajeros:%S
                            Cantidad de Pisos:%S
                            Tipo de viaje:%s
                            
                            """,
                            barcoPasajero.getMatricula(),
                            barcoPasajero.getBandera(),
                            barcoPasajero.getNombre(),
                            barcoPasajero.getPeso(),
                            barcoPasajero.getBotadura(),
                            barcoPasajero.getCantidadPasajeros(),
                            barcoPasajero.getNumeroPisos(),
                            barcoPasajero.getTipoViaje()));
                
            if(Utilidades.editarDatos()){
                   edicionBarco();
            }        
            
            barcos.add(barcoPasajero);
            barcosPasajeros.add(barcoPasajero);
            System.out.println("El barco fue registrado correctamente.");
            
            }
        }
    }
    
    public void edicionBarco(){
        
        if(Utilidades.abortarFuncion(leer)){
            System.out.println("Saliendo...");
            return;
        }
        
        if(barcos.isEmpty()){
            System.out.println("No hay puertos regitrados...");
            return;
        }
        
        
    }
 
   
   
   
   
   
  
}
