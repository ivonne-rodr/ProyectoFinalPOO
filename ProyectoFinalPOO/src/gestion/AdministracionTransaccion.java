/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Atraco;
import clases.Puerto;
import clases.Transaccion;
import dao.AtracoDAO;
import dao.BarcoDAO;
import dao.PuertoDAO;
import dao.TransaccionDAO;
import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import utilidades.Utilidades;
import static utilidades.Utilidades.leer;

/**
 *
 * @author Lía
 */
public class AdministracionTransaccion {

    public TransaccionDAO transaccionDAO = new TransaccionDAO();
    
    public void menuAdministrativo(){
        
        boolean bandera;
        Integer opcion;
        do{
            bandera = false;
        System.out.println("""
                           1.- Registrar transacción 
                           2.- Editar transaccion
                           3.- Eliminar transacción 
                           4.- Consultar transacción
                           """);
        System.out.println("Ingresa tu opcion: ");
        opcion = Utilidades.leerInteger(leer);
        
        switch(opcion ){
        
            case 1 -> registrarTransaccion();
            case 2 -> editarTransaccion();
            case 4 -> eliminarTransaccion();
            case 5 -> consultarTransaccion();
        }
        
        }while(bandera);        
        
    }
    
    public void mostrarTransacciones(){
        
        if(transaccionDAO.Listar().isEmpty()){
            System.out.println("No hay transacciones registradas: ");
        }
        
        for(Transaccion t : transaccionDAO.Listar()){
            System.out.println(String.format("""
                           Fecha y hora de transaccion:%s
                           Tipo de transaccion:%s
                           Cantidad de elementos de Carga:%s
                           Cantidad de elementos de Descarga:%s
                           Atraco al que pertenece:%s
                           
                           """,
                           t.getFecha(),
                           t.getTipoTransaccion(),
                           t.getCantidadElementosCarga(),
                           t.getCantidadElementosDescarga(),
                           t.getIdAtraco_FK()));
        }
    }
    
    public void registrarTransaccion(){
        
        if(Utilidades.abortarFuncion(leer)){
            System.out.println("Saliendo...");
        }
        
        BarcoDAO barcos = new BarcoDAO();
        PuertoDAO puertos = new PuertoDAO();
        AtracoDAO atracos = new AtracoDAO();
        
        if(barcos.listar( ).isEmpty() && puertos.listar().isEmpty()){
            System.out.println("No hay ningun barco registrado para registrar"
                    + " alguna transaccion...");
            
            return;
        }
        boolean exito;
        Transaccion agregada;
        do{
     
            System.out.println("Ingresa la fecha y la hora de la transaccion ");
            LocalDateTime fechaHr = Utilidades.validarConvertirfechaHora();

            System.out.println("Ingresa el tipo de transaccion que se realizó:");
            String tipoT = Utilidades.leer.nextLine();

            System.out.println("Ingresa la cantidad de elementos de carga: ");
            Float elemCarga = Utilidades.leerFloat(leer);

            System.out.println("Ingrese la cantidad de elementos de descarga: ");
            Float elemDescarga = Utilidades.leerFloat(leer);
            
            agregada = new Transaccion (fechaHr, tipoT, elemCarga, elemDescarga);
            
            Integer atraco;
            do{
                atracos.listar();

                System.out.println("Ingresa el codigo del atraco:  ");
                atraco = Utilidades.leerInteger(leer);

                

                if(atracos.buscarPorId(atraco) != null){
                    agregada.setIdAtraco_FK(atraco);
                    break;
                }else{
                    System.out.println("Ingresa un codigo válido...");
                }


            }while(atracos.buscarPorId(atraco) == null);

            exito = transaccionDAO.insertar(agregada);

             if(exito){
                    System.out.println("Transaccion ingresada con exito...");
                }else{
                    System.out.println("Error en el ingreso de la Transaccion...");
                }
        }while(!exito);
        
        
        System.out.println("Asi queda registrada la transaccion: ");
        System.out.println(String.format("""
                           Fecha y hora de transaccion:%s
                           Tipo de transaccion:%s
                           Cantidad de elementos de Carga:%s
                           Cantidad de elementos de Descarga:%s
                           Atraco al que pertenece:%s
                           
                           """,
                           agregada.getFecha(),
                           agregada.getTipoTransaccion(),
                           agregada.getCantidadElementosCarga(),
                           agregada.getCantidadElementosDescarga(),
                           agregada.getIdAtraco_FK()
                ));
        
        if(Utilidades.editarDatos()){
            editarTransaccion();
        }else{
            System.out.println("Transaccion ingresada correctamente.");
        }
        
    }
    
    public void editarTransaccion(){
          
        if(Utilidades.abortarFuncion(leer)){
            System.out.println("Saliendo...");
        }
        
        BarcoDAO barcos = new BarcoDAO();
        PuertoDAO puertos = new PuertoDAO();
       
        
        if(barcos.listar( ).isEmpty() && puertos.listar().isEmpty()){
            System.out.println("No hay ningun barco registrado para registrar"
                    + " alguna transaccion...");
            
            return;
        }
        
        AtracoDAO atracos = new AtracoDAO();
        boolean actualizado;
        Integer id;
        do{
            
            mostrarTransacciones();
            
             boolean bandera;
             List<Transaccion> transacciones = transaccionDAO.Listar();
            do{
                bandera = false;
                System.out.println("Ingresa el indice de la transaccion a editar: ");
                id = Utilidades.validaicionIntTry(leer);
                id--;

                if( id < 0 || id >= transacciones.size()){
                    System.out.println("Identificador no valido...");
                    System.out.println("Intente de nuevo...");
                    bandera= true;
                }
            }while(bandera);
            
            Transaccion editable = transacciones.get(id);
            String valor;
            LocalDateTime valorFecha;
            boolean bandera1;
            
            System.out.println(String.format(" Fecha y Hora de transaccion:%s Cambiar por: ",
                                                    editable.getFecha()
                                                 ));

            do{
                bandera1= false;
                valor = Utilidades.leer.nextLine();
                if(!valor.isBlank() && !valor.isEmpty()){
                    try{
                      DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
                      valorFecha = LocalDateTime.parse(valor, formato);

                    }catch(DateTimeException ex){
                      System.out.println("Ingresa una fecha y hora valida (yyyy-MM-dd HH:mm)");
                      bandera1 = true;
                    }
                }
                
                
             System.out.println(String.format("Tipo de transaccion:%s Cambiar por:  ",
                                              editable.getTipoTransaccion()));
             valor = Utilidades.leer.nextLine();
             if(!valor.isBlank() && !valor.isEmpty()){
                 editable.setTipoTransaccion(valor);
             }
             
             System.out.println(String.format("Cantidad de elementos de carga:%s, Cambiar por:"));
             
            }while(bandera1); 
            
            
            
            
        }while(false);
    }
    
    public void eliminarTransaccion(){
        
    }
    
    public void consultarTransaccion(){
        
    }
}
