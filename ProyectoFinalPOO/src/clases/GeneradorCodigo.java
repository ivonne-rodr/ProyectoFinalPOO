/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author jimiv
 */
public class GeneradorCodigo {

    public static String generarCodigoPuerto(){
       int randomId = (int) (System.currentTimeMillis() % 1000);
       return String.format("PUERTO-%03d", randomId);
    }
    
   public static String generarMatriculaBarco(){
    // Usa el tiempo actual en milisegundos para garantizar que siempre sea única
    int randomId = (int) (System.currentTimeMillis() % 1000);
    return String.format("BARCO-%03d", randomId);
}
   
   public static String generarClaveZonaPesquera(){
       int randomId = (int) (System.currentTimeMillis() % 1000);
       return String.format("ZNPESQ-%03d", randomId);
   }
   
   public static String generarClaveTransaccion(){
       int randomId = (int) (System.currentTimeMillis() % 1000);
       return String.format("T-%03d", randomId);
   }
   
   public static String generarIdUsuario(){
       int randomId = (int) (System.currentTimeMillis() % 1000);
       return String.format("US-%03d", randomId);
   }
    
    
}
