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
    private static Integer codigoPuerto = 1;
    private static Integer matriculaBarco = 1;
    private static Integer claveZonaPesquera = 1;
    private static Integer claveTransaccion = 1;
    private static Integer idUsuario = 1;
    
    public static String generarCodigoPuerto(){
        return String.format("PUE-%03d", codigoPuerto++);
    }
    
   public static String generarMatriculaBarco(){
       return String.format("BARCO-%03d", matriculaBarco++);
   }
   
   public static String generarClaveZonaPesquera(){
       return String.format("ZONA-%03d", claveZonaPesquera++);
   }
   
   public static String generarClaveTransaccion(){
       return String.format("T-%03d", claveTransaccion++);
   }
   
   public static String generarIdUsuario(){
       return String.format("US-%03d", idUsuario++);
   }
    
    
}
