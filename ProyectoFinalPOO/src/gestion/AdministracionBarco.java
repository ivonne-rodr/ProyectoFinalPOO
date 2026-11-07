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
                b.mostrarAtributosUnicos();
        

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
                BarcoPesca barcoPesca = new BarcoPesca(bandera,nombre,peso,botadura);
                barcoPesca.registrarAtributosUnicos();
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
                barcoPesca.mostrarAtributosUnicos();    
                
            if(Utilidades.editarDatos()){
                edicionBarco();
            }
            
                barcos.add(barcoPesca);
                barcosPesca.add(barcoPesca);
                System.out.println("El barco fue registrado correctamente.");
            }
            
            case 2 ->{
                
                BarcoCarga barcoCarga = new BarcoCarga(bandera, nombre, peso, botadura);
                barcoCarga.registrarAtributosUnicos();
               System.out.println("Así quedó registrado tu barco: ");
               System.out.println(String.format("""
                                                 
                            - Matricula del Barco: %s
                            Bandera del Barco: %s
                            Nombre del barco: %s
                            Peso del Barco: %.2f 
                            Botadura del Barco: %tD
                            """,
                            barcoCarga.getMatricula(),
                            barcoCarga.getBandera(),
                            barcoCarga.getNombre(),
                            barcoCarga.getPeso(),
                            barcoCarga.getBotadura()));
                barcoCarga.mostrarAtributosUnicos();
                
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
                            """,
                            barcoPasajero.getMatricula(),
                            barcoPasajero.getBandera(),
                            barcoPasajero.getNombre(),
                            barcoPasajero.getPeso(),
                            barcoPasajero.getBotadura()));
                barcoPasajero.mostrarAtributosUnicos();
                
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
            System.out.println("No hay barcos regitrados...");
            return;
        }
        
        mostrarBarcos();
        Integer id;
        boolean bandera;
        do{
            bandera = false;
            System.out.println("Ingresa el indice del barco a editar: ");
            id = Utilidades.validaicionIntTry(leer);
            id--;
              if( id < 0 || id >= barcos.size()){
                System.out.println("Identificador no valido...");
                System.out.println("Intente de nuevo...");
                bandera= true;
            }
              
        }while(bandera);
        
        Barco editable = barcos.get(id);
        String valor;
        Double valor1;
        System.out.println("Introduce los nuevos datos de la zona pesquera: ");
        System.out.println("Si no deseas cambiar alguno de los datos, "
                + "solo da Enter...");
        
        System.out.println(String.format("Bandera del barco:%s , Cambiar por: "
                ,editable.getBandera()));
        valor = Utilidades.leer.nextLine();
        if(!valor.isBlank() && !valor.isEmpty()){
            editable.setBandera(valor);
        }
        System.out.println(String.format("Nombre del barco:%s, Cambiar por: ",
                            editable.getNombre()));
        valor = Utilidades.leer.nextLine();
        if(!valor.isBlank() && !valor.isEmpty()){
            editable.setNombre(valor);
        }
        
        System.out.println(String.format("Peso del barco:%s, Cambiar por: ",
                                        editable.getPeso()));
        valor1 = Utilidades.leerDouble(leer);
        if(valor1 >=0){
            editable.setPeso(Double.NaN);
        }
        
        
        
        
    }
 
   
   
   
   
   
  
}
