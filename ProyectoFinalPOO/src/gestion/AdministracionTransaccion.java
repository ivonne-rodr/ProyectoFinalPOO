/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Transaccion;
import dao.BarcoDAO;
import dao.PuertoDAO;
import dao.TransaccionDAO;
import java.time.LocalDateTime;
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
    
    
    
    public void registrarTransaccion(){
        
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
        
        exito = transaccionDAO.insertar(agregada);
            
         if(exito){
                System.out.println("Puerto ingresado con exito...");
            }else{
                System.out.println("Error en el ingreso del puerto...");
            }
         
         
        }while(!exito);
        
        
        System.out.println("Asi queda registrada la transaccion: ");
        System.out.println(String.format("""
                           Fecha y hora de transaccion:%s
                           Tipo de transaccion:%s
                           Cantidad de elementos de Carga:%s
                           Cantidad de elementos de Descarga:%s
                           
                           """,
                           agregada.getFecha(),
                           agregada.getTipoTransaccion(),
                           agregada.getCantidadElementosCarga(),
                           agregada.getCantidadElementosDescarga()
                ));
        
        if(Utilidades.editarDatos()){
            editarTransaccion();
        }else{
            System.out.println("Transaccion ingresada correctamente.");
        }
        
    }
    
    public void editarTransaccion(){
        
    }
    
    public void eliminarTransaccion(){
        
    }
    
    public void consultarTransaccion(){
        
    }
}
