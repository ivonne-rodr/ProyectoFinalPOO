/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Puerto;
import java.util.ArrayList;
import utilidades.Utilidades;
import static utilidades.Utilidades.leer;

/**
 *
 * @author Lía
 */
public class AdministracionPuerto {
    
    private ArrayList<Puerto> puertos = new ArrayList();
    
    public void mostrarMenu(){
            Integer opcion;
            do{
                String menu = """
                              ---- Administración del Puerto ---
                              1.- Registrar Puerto
                              2.- Editar Puerto
                              3.- Eliminar Puerto
                              4.- Consultar Puerto
                              5.- Salir 
                              > """;

                    System.out.println(menu);
                    opcion = Utilidades.validaicionIntTry(leer);

                    switch(opcion){
                        case 1 -> registrarPuerto();
                        case 2 -> edicionPuerto();
                        case 3 -> eliminarPuerto();
                        case 4 -> consultarPuerto();
                        case 5 -> System.out.println("Saliendo...");
                        default -> System.out.println("Error. opción elegida erronea.");
                    }
            }while(opcion!=5);
    }
    
    public void mostrarMenuGeneral(){
            Integer opcion;
            do{
                String menu = """
                              ---- Administración del Puerto ---
                              1.- Consultar Puerto
                              2.- Salir 
                              > """;

                    System.out.println(menu);
                    opcion = Utilidades.validaicionIntTry(leer);

                    switch(opcion){
                        case 1 -> consultarPuerto();
                        case 2 -> System.out.println("Saliendo...");
                        default -> System.out.println("Error. opción elegida erronea.");
                    }
            }while(opcion!=5);
    }
    
    //Funciones auxiliares
    public boolean hayPuertos(){
        
        return !puertos.isEmpty() && puertos != null;
    }
    
    public void mostrarPuertos(){
        
        if(!hayPuertos()){
            System.out.println("No hay puertos registrados...");
            return;
        }
        
        Integer identificador = 1;
        for(Puerto p : puertos){
            System.out.println(String.format("""
                                             %d.-Codigo del Puerto:%s
                                             Nombre del Puerto:%s
                                             Ciudad de Origen:%s
                                             Pais de Origen:%s
                                             Cantidad de Barcos:%s
                                             """,
                                             identificador,
                                             p.getCodigo(),
                                             p.getNombre(),
                                             p.getCiudad(),
                                             p.getPais(),
                                             p.getCantidadBarcos()));
        }
        
    }
    
    public void registrarPuerto(){
        
        if(Utilidades.abortarFuncion(leer)){
            System.out.println("Saliendo...");
            return;        
        }
        
        //Ingreso de los datos del puerto
        System.out.println("Ingresa el nombre del puerto: ");
        String nombre;
        String opcion;
        boolean band;
        
        do{
            nombre = Utilidades.leer.nextLine();
            
            if(nombre.isBlank()){
                System.out.println("Ingresa un nombre, el espacio no puede "
                        + "quedar vacio...");
            }
        }while(nombre.isBlank());
        
        System.out.println("Ingrese la cantidad de barcos del puerto: ");
        Integer cantidadbarcos = Utilidades.validaicionIntTry(leer);
        
        System.out.println("Ingrese la ciudad del puerto: ");
        String ciudad;
        
        do{
            ciudad = Utilidades.leer.nextLine();
            
            if(ciudad.isBlank()){
                System.out.println("Ingresa una ciudad, el espacio no puede "
                        + "quedar vacio...");
            }
        }while(ciudad.isBlank());
        
        System.out.println("Ingrese el país del barco: ");
        String pais;
        
        do{
            pais = Utilidades.leer.nextLine();
            
            if(pais.isBlank()){
                System.out.println("Ingresa un pais, el espacio no puede "
                        + "quedar vacio...");
            }
        }while(pais.isBlank());
        
        var puertonuevo = new Puerto(nombre, cantidadbarcos, ciudad,
                                        pais);
        
        puertos.add(puertonuevo);
        
        System.out.println("Tu puerto queda registrado asi: ");
        System.out.println(String.format("""
                                         -Codigo del Puerto:%s
                                         -Nombre del Puerto:%s
                                         -Ciudad de Origen:%s
                                         -Pais de Origen:%s
                                         -Cantidad de Barcos:%s
                                         """, 
                                         puertonuevo.getCodigo(),
                                         puertonuevo.getNombre(),
                                         puertonuevo.getCiudad(),
                                         puertonuevo.getPais(),
                                         puertonuevo.getCantidadBarcos()));
        
        do{
            band = false;
            System.out.println("Si un dato es incorrecto teclea si para editarlo"
                                  + " sino, presiona no para continuar");

            opcion = Utilidades.leer.nextLine();

            if(!opcion.equalsIgnoreCase("si") && !opcion.equalsIgnoreCase("no")){
                System.out.println("Solo puedes ingresar si/no");
                band = true;
            }
            
            if(opcion.equalsIgnoreCase("si")){
                edicionPuerto();
            }
            
            if(opcion.equalsIgnoreCase("no")){
                System.out.println("Registrado correctamente, saliendo...");
            }
            
        }while(band);
        
    }
    
    public void edicionPuerto(){
        
        if(Utilidades.abortarFuncion(leer)){
            System.out.println("Saliendo...");
            return;        
        }
        
        if(!hayPuertos()){
            System.out.println("No hay puertos registrados...");
            return;
        }
        
        mostrarPuertos();
        Integer id;
        boolean bandera;
        do{
            bandera = false;
            System.out.println("Ingresa el indice del puerto a editar: ");
            id = Utilidades.validaicionIntTry(leer);
            id--;
            
            if( id < 0 || id >= puertos.size()){
                System.out.println("Identificador no valido...");
                System.out.println("Intente de nuevo...");
                bandera= true;
            }
            
        }while(bandera);
        
        Puerto editable = puertos.get(id);
        String valor;
        Integer valorInt;
        System.out.println("Introduce los nuevos datos de la zona pesquera: ");
        System.out.println("Si no deseas cambiar alguno de los datos, "
                + "solo da Enter...");
        
        System.out.print(String.format("Nombre: %s, cambiar por: "
                                        ,editable.getNombre()));
        valor = Utilidades.leer.nextLine();
        if(valor!= null && !valor.isEmpty()){
            editable.setNombre(valor);
        }
        
        System.out.print(String.format("Ciudad: %s, cambiar por: "
                                        ,editable.getCiudad()));
        valor = Utilidades.leer.nextLine();
        if(valor!= null && !valor.isEmpty()){
            editable.setCiudad(valor);
        }
        
        System.out.print(String.format("Pais: %s, cambiar por: "
                                        ,editable.getPais()));
        valor = Utilidades.leer.nextLine();
        if(valor!= null && !valor.isEmpty()){
            editable.setPais(valor);
        }
        
        System.out.print(String.format("Cantidad Barcos: %s, cambiar por: "
                                        ,editable.getCantidadBarcos()));
        valorInt = Utilidades.leerInteger(leer);
       if (valorInt >= 0){
            editable.setCantidadBarcos(valorInt);
        }
             
        
    }
    
    public void eliminarPuerto(){
        
        if(Utilidades.abortarFuncion(leer)){
            System.out.println("Saliendo...");
            return;        
        }
        
         if( !hayPuertos() ){
            System.out.println("No hay puertos registrados...");
            return;
        }
        
        mostrarPuertos();
        Integer id;
        boolean bandera;
        do{
            bandera = false;
            System.out.println("Ingresa el indice del puerto a eliminar ");
            id = Utilidades.validaicionIntTry(leer);
            id--;
            
            if( id < 0 || id >= puertos.size()){
                System.out.println("Identificador no valido...");
                System.out.println("Intente de nuevo...");
                bandera= true;
            }
            
        }while(bandera);
        
        Puerto aeliminar = puertos.get(id);
        puertos.remove(aeliminar);
        
        System.out.println("El puerto se ha eliminado correctamente...");
        
    }
    
    public void consultarPuerto(){
        
        if(Utilidades.abortarFuncion(leer)){
            System.out.println("Saliendo...");
            return;        
        }
        
        if( !hayPuertos() ){
            System.out.println("No hay puertos registrados...");
            return;
        }
        
        String codigoAbuscar;
        Puerto imprimible;
        boolean bandera;
        do{
            imprimible = null;
            bandera = false;
            System.out.println("Ingresa el codigo del puerto a consultar: ");
            codigoAbuscar = Utilidades.leer.nextLine();
            
            for(Puerto c : puertos){
                if(c.getCodigo().equalsIgnoreCase(codigoAbuscar)){
                    imprimible = c;
                }
            }
            
            if(imprimible == null){
                 bandera = true;
                 System.out.println("El codigo no se encuentra ingresalo"
                            + " de nuevo...");
            }
            
        }while(bandera);
    
        if(imprimible != null ){
             System.out.println(String.format("""
                                        -Codigo del Puerto:%s
                                        -Nombre del Puerto:%s
                                        -Ciudad de Origen:%s
                                        -Pais de Origen:%s
                                        -Cantidad de Barcos:%s
                                         
                                         """,
                                        imprimible.getCodigo(),
                                        imprimible.getNombre(),
                                        imprimible.getCiudad(),
                                        imprimible.getPais(),
                                        imprimible.getCantidadBarcos()));
        }else{
            System.out.println("¡ADVERTENCIA NO HAY PUERTO!!!");
        }
    
    }
    
}
