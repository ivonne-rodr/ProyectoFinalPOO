/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utilidades;

import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author jimiv
 */
public class Utilidades {

    public static Scanner leer;
    public static SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public static void utilidades() {
        try {
            System.setOut(new PrintStream(System.out, true, "UTF-8"));
            //para poder poner  acentos
        } catch (UnsupportedEncodingException ex) {
        }
        sdf.setLenient(false);
        leer = new Scanner(System.in, "UTF-8");
    }

    //sirve para verificar que lo que ingrese sea exclusivamente numeros
    public static Integer validaicionIntTry(Scanner leer) {
        boolean bandera;
        Integer numIngresado = 0;
        do {
            bandera = false;
            try {
                numIngresado = leer.nextInt();
            } catch (InputMismatchException ex) {

                System.out.println("Ingresa solamente numeros...");
                bandera = true;
                leer.nextLine();
            }

            if(Utilidades.salirNumero(numIngresado)){
                System.out.println("Operación cancelada por el usuario.");
                return null;
            }
            
            if (numIngresado < 0) {
                bandera = true;
                System.out.println("Ingresa solamente numeros [positivos]...");
            }

        } while (bandera);

        leer.nextLine();
        return numIngresado;
    }

    public static Double validacionDoubleTry(Scanner leer) {

        boolean bandera;
        Double numIngresado = 0.0;

        do {
            bandera = false;
            try {
                numIngresado = leer.nextDouble();
            } catch (InputMismatchException ex) {

                System.out.println("Ingresa solamente números...");
                bandera = true;
                leer.nextLine();
            }

            if(Utilidades.salirNumero(numIngresado)){
                System.out.println("Operación cancelada por el usuario.");
                return null;
            }
            
            if (numIngresado < 0) {
                bandera = true;
                System.out.println("Ingresa solamente numeros [positivos]...");
            }

        } while (bandera);

        leer.nextLine();
        return numIngresado;
    }

    public static Integer leerInteger(Scanner leer) {
        boolean bandera1;
        Integer dato1 = 0;
        String dato;
        do {
            bandera1 = false;

            try {
                dato = leer.nextLine();
                
                if(salir(dato)){
                    System.out.println("Operación cancelada por el usuario.");
                    return null;
                }
                
                if (dato == null || dato.isBlank()) {
                    return -1;
                }
                dato1 = Integer.valueOf(dato);
            } catch (NumberFormatException ex) {
                System.out.println("Ingresa un numero: ");
                bandera1 = true;
            }

        } while (bandera1);

        return dato1;
    }

    public static Double leerDouble(Scanner leer) {
        boolean bandera1;
        Double dato1 = 0.0;
        String dato;
        do {
            bandera1 = false;

            try {
                dato = leer.nextLine();
                
                if(salir(dato)){
                    System.out.println("Operación cancelada por el usuario.");
                    return null;
                }
                if (dato == null || dato.isBlank()) {
                    return -1.0;
                }
                dato1 = Double.valueOf(dato);
            } catch (NumberFormatException ex) {
                System.out.println("Ingresa un numero...");
                bandera1 = true;
            }

        } while (bandera1);

        return dato1;
    }

    public static Float leerFloat(Scanner leer) {
        boolean bandera1;
        Float dato1 = 0.0f;
        String dato;
        do {
            bandera1 = false;

            try {
                dato = leer.nextLine();
                
                if(salir(dato)){
                    System.out.println("Operación cancelada por el usuario.");
                    return null;
                }
                
                if (dato == null || dato.isBlank()) {
                    return -1.0f;
                }
                dato1 = Float.valueOf(dato);
            } catch (NumberFormatException ex) {
                System.out.println("Ingresa un numero...");
                bandera1 = true;
            }

        } while (bandera1);

        return dato1;
    }

    public static boolean abortarFuncion(Scanner leer) {

        boolean band;
        String respuesta;
        do {
            band = false;
            System.out.println("Quieres salir de esta opcion? [ si / no ]");
            respuesta = leer.nextLine();

            if (respuesta.isBlank() || (!respuesta.equalsIgnoreCase("no")
                    && !respuesta.equalsIgnoreCase("si"))) {
                System.out.println("Ingresa una respuesta [si/no] porfavor...");
                band = true;
            }
        } while (band);

        String si = "si";
        return (respuesta.equalsIgnoreCase(si));

    }

    public static Date verificarConvertirFecha() {
        boolean band;
        Date fecha;
        String fechastring;
        do {
            band = false;
            fecha = null;
            fechastring = leer.nextLine();
            
            if (salir(fechastring)){
                System.out.println("Operación cancelada por el usuario.");
                return null;
            }
            if (!fechastring.isBlank() && !fechastring.isEmpty()) {
                try {
                    fecha = sdf.parse(fechastring);
                } catch (ParseException ex) {
                    System.out.println("Ingresa una fecha valida (MM/DD/AA)");
                    band = true;
                }
            } else {
                System.out.println("Ingresa algo, no puede quedar en blanco");
                band = true;
            }
        } while (band);
        return fecha;
    }

    public static boolean editarDatos() {
        boolean band;

        String opcion;
        do {
            band = false;
            System.out.println("Si un dato es incorrecto teclea si para "
                                + "editarlo sino, presiona no para continuar");

            opcion = leer.nextLine();

            if (salir(opcion)){
                System.out.println("Operación cancelada por el usuario.");
                return false;
            }
            if (!opcion.equalsIgnoreCase("si") 
                    && !opcion.equalsIgnoreCase("no")) {
                System.out.println("Solo puedes ingresar si/no");
                band = true;
            }

            if (opcion.equalsIgnoreCase("si")) {
                return true;
            }

            if (opcion.equalsIgnoreCase("no")) {
                System.out.println("Registrado correctamente, saliendo...");
                return false;
            }

        } while (band);

        return false;
    }

    public static LocalDateTime validarConvertirfechaHora() {

        String fechaHrString;
        boolean bandera;
        LocalDateTime fechaHr;
        do {
            fechaHr = null;
            bandera = false;
            System.out.println("Ingresa la fecha y hora en el siguiente "
                                + "formato: yyyy-MM-dd HH:mm");
            fechaHrString = leer.nextLine();
            
            if(salir(fechaHrString)){
                System.out.println("Operación cancelada por el usuario.");
                return null;
            }

            if (!fechaHrString.isBlank() && !fechaHrString.isEmpty()) {
                try {
                    DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
                    fechaHr = LocalDateTime.parse(fechaHrString, formato);

                } catch (DateTimeException ex) {
                    System.out.println("Ingresa una fecha y hora valida "
                                        + "(yyyy-MM-dd HH:mm)");
                    bandera = true;
                }

            } else {
                System.out.println("Ingresa algo, no puede quedar en blanco");
                bandera = true;
            }

        } while (bandera);

        return fechaHr;
    }

    public static boolean salir(String comando){
        return comando != null && comando.trim().equalsIgnoreCase("<salir>");
    }

    public static String largoContrasena(String contrasena){
        boolean bandera;
        String contrasenaLongitud;
        
        do{
            bandera = false;
            
            if (contrasena.length() != 8){
                System.out.println("La contraseña debe de tener una longitud de"
                                    + " 8 caracteres.");
                contrasenaLongitud = leer.nextLine().trim();
                contrasena = contrasenaLongitud;
                
                if(salir(contrasena)){
                    System.out.println("Operación cancelada por el usuario.");
                    return null;
                }
                
                bandera = true;
            }
        } while (bandera);
        
        return contrasena;
    }
 
    public static boolean salirNumero(Number numero){
        if(numero == null){
            return false;
        }
        
        return numero.doubleValue() == -1.0;
    }

    public static Double validacionDoubleLatitudLongitud(Scanner leer) {

        boolean bandera;
        Double numIngresado = 0.0;

        do {
            bandera = false;
            try {
                numIngresado = leer.nextDouble();
            } catch (InputMismatchException ex) {

                System.out.println("Ingresa solamente números...");
                bandera = true;
                leer.nextLine();
            }

        } while (bandera);

        leer.nextLine();
        return numIngresado;
    }

}
