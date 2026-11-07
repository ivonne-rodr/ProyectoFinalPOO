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

   
   
   public void mostrarMenuGeneral(){
       Integer opcion;
       do{
           System.out.println("""
                              1.-Mostrar todos los Barcos
                              2.-Consultar un barco en especifico
                              4.-salir
                              """);
           opcion = Utilidades.leerInteger(leer);
           
           switch(opcion){
               case 1 -> mostrarBarcos();
               case 2 -> consultarBarco();
               case 4 ->System.out.println("Saliendo...");
               default -> System.out.println("Opcion incorrecta...");
           }
           
       }while(opcion!=4);
   }
   
   public  void menuTipoBarco(){
       
       
       Integer opc;
       do{
           
       System.out.println("""
                          1.-Barco Pesca
                          2.-Barco Carga
                          3.-Barco Pasajeros
                          4.-Salir
                          """);
       
       System.out.println("Ingresa tu opcion: ");
       opc = Utilidades.leerInteger(leer);
       
       switch(opc){
           case 1-> menuPesca();
           case 2-> menuCarga();
           case 3->menuPasajeros();
           case 4->System.out.println("Saliendo...");
           default -> System.out.println("Opcion incorrecta...");
       }
       }while(opc!=4);
   }
   
   public void menuPesca(){
       Integer opc;
       Integer opcionTipoBarco = 1;
       do{
       System.out.println("""
                          1.-Registrar barco;
                          2.-Editar Barco
                          3.-Consultar Barco
                          4.-Eliminar Barco
                          5.-Salir
                          """);
       
       System.out.println("Ingresa tu opcion: ");
       opc = Utilidades.leerInteger(leer);
       
       switch(opc){
           case 1 -> registrarBarcos(opcionTipoBarco);
           case 2 -> edicionBarco();
           case 3 -> consultarBarco();
           case 4 -> eliminarBarco();
           case 5->System.out.println("Saliendo....");
           default-> System.out.println("Opcion incorrecta...");
       }
        }while(opc!=5);
   }
   
   
   public void menuCarga(){
       Integer opc;
       Integer opcionTipoBarco = 2;
       do{
       System.out.println("""
                          1.-Registrar barco;
                          2.-Editar Barco
                          3.-Consultar Barco
                          4.-Eliminar Barco
                          5.-Salir
                          """);
       
       System.out.println("Ingresa tu opcion: ");
       opc = Utilidades.leerInteger(leer);
       
       switch(opc){
           case 1 -> registrarBarcos(opcionTipoBarco);
           case 2 -> edicionBarco();
           case 3 -> consultarBarco();
           case 4 -> eliminarBarco();
           case 5->System.out.println("Saliendo....");
           default-> System.out.println("Opcion incorrecta...");
       }
        }while(opc!=5);
   }
   
   public void menuPasajeros(){
       Integer opc;
       Integer opcionTipoBarco = 3;
       do{
       System.out.println("""
                          1.-Registrar barco;
                          2.-Editar Barco
                          3.-Consultar Barco
                          4.-Eliminar Barco
                          5.-Salir
                          """);
       
       System.out.println("Ingresa tu opcion: ");
       opc = Utilidades.leerInteger(leer);
       
       switch(opc){
           case 1 -> registrarBarcos(opcionTipoBarco);
           case 2 -> edicionBarco();
           case 3 -> consultarBarco();
           case 4 -> eliminarBarco();
           case 5->System.out.println("Saliendo....");
           default-> System.out.println("Opcion incorrecta...");
       }
        }while(opc!=5);
       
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
 
            BarcoPasajero barcoPasajero = new BarcoPasajero(bandera,nombre,peso,
                           botadura);
            barcoPasajero.registrarAtributosUnicos();
            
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
        System.out.println("Introduce los nuevos datos del barco: ");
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
        
        editable.editarAtributosUnicos();

    }
 
    public void eliminarBarco(){
        
        if(!Utilidades.abortarFuncion(leer)){
            System.out.println("Saliendo...");
            return;
        }
        
        if(barcos.isEmpty()){
            System.out.println("No hay barcos registrados...");
            return;
        }
        Integer id;
        mostrarBarcos();
        
        boolean bandera;
        do{
                bandera = false;
                System.out.println("Ingrese identificador de la zona a eliminar: ");
                id = Utilidades.validaicionIntTry(leer);
                id--;

                if( id < 0 || id >= barcos.size() ){
                    System.out.println("Identificador no valido...");
                    System.out.println("Intente de nuevo...");
                    bandera = true;
                }
            
            
        }while(bandera);
        
        Barco aeliminar = barcos.get(id);
        barcos.remove(aeliminar);
        System.out.println("Elemento eliminado de manera correcta...");
            
    }
   
    public void consultarBarco(){
        
        if(Utilidades.abortarFuncion(leer)){
            System.out.println("Saliendo...");
            return;
        }
        
        if(barcos.isEmpty()){
            System.out.println("No hay barcos regitrados...");
            return;
        }
        
        boolean band;
        String matricula;
        Barco imprimible;
        do{
            band = false;
            imprimible = null;
            System.out.println("Ingresa la matricula a buscar: ");
            matricula = Utilidades.leer.nextLine();
            
            for(Barco b : barcos ){
                if(b.getMatricula().equalsIgnoreCase(matricula)){
                    imprimible = b;
                    break;
                }
            }
            
            if(imprimible == null){
                System.out.println("La matricula no se encuentra"
                        + " ingresala de nuevo ...");
                band = true;
            }
        }while(band);
        
        System.out.println(String.format("""
                                                 
                            Matricula del Barco: %s
                            Bandera del Barco: %s
                            Nombre del barco: %s
                            Peso del Barco: %.2f 
                            Botadura del Barco: %tD
                            """,
                            imprimible.getMatricula(),
                            imprimible.getBandera(),
                            imprimible.getNombre(),
                            imprimible.getPeso(),
                            imprimible.getBotadura()));
        
        imprimible.mostrarAtributosUnicos();
        
        
        
    }
   
   
   
   
  
}
