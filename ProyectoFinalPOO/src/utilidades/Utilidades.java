/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utilidades;

import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author jimiv
 */
public class Utilidades {
    
    public static Scanner leer;
    public static SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public static void utilidades(){
        try{
            System.setOut(new PrintStream(System.out, true, "UTF-8"));
            //para poder poner  acentos
        }catch (UnsupportedEncodingException ex){}
        sdf.setLenient(false);
        leer =new Scanner(System.in, "UTF-8");
    }
    
    //sirve para verificar que lo que ingrese sea exclusivamente numeros
    public static Integer validaicionIntTry(Scanner leer){
        boolean bandera;
        Integer numIngresado = 0;
        do{
            bandera = false;
            try{
                numIngresado =  leer.nextInt();
            }catch(InputMismatchException ex){
                
                System.out.println("Ingresa solamente numeros...");
                bandera = true;
                leer.nextLine();
            }
        }while(bandera);
        
        return numIngresado; 
    }
    
    public static Double validacionDoubleTry(Scanner leer){
        
        boolean bandera;
        Double numIngresado = 0.0;

        do{
            bandera = false;
            try{
                numIngresado = leer.nextDouble();
            }catch(InputMismatchException ex){
                
                System.out.println("Ingresa solamente números...");
                bandera = true;
                leer.nextLine();
            }

        }while(bandera);

        return numIngresado;
    }
    
}
