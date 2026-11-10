/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectofinalpoo;

import gestion.AdministracionBarco;
import gestion.AdministracionPuerto;
import gestion.AdministracionTransaccion;
import gestion.AdministracionUsuario;
import gestion.AdministracionZonaPesquera;
import utilidades.Utilidades;
import static utilidades.Utilidades.leer;

/**
 *
 * @author jimiv
 */
public class ProyectoFinalPOO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        //atributos
        AdministracionZonaPesquera adminZona = new AdministracionZonaPesquera();
        AdministracionPuerto adminPuerto = new AdministracionPuerto();
        AdministracionUsuario adminUsuario = new AdministracionUsuario();
        AdministracionBarco adminBarco = new AdministracionBarco();
        AdministracionTransaccion adminTransaccion = new AdministracionTransaccion();
        Utilidades.utilidades();

        //variable
        Integer opcion;
        Integer opc;
        String tipoUsuario;

        do {
            mostrarMenuPrincipal();
            opc = Utilidades.validaicionIntTry(leer);
            switch (opc) {
                case 1 ->
                    adminUsuario.registrarUsuario();
                case 2 -> {
                    tipoUsuario = adminUsuario.iniciarSesion();
                    if ("ADMINISTRATIVO".equals(tipoUsuario)) {
                        do {
                            menuAdministrativo();
                            opcion = Utilidades.validaicionIntTry(leer);
                            switch (opcion) {
                                case 1 ->
                                    adminUsuario.menuUsuarioAdministrativo();
                                case 2 ->
                                    adminPuerto.mostrarMenu();
                                case 3 ->
                                    adminZona.mostrarMenu();
                                case 4 ->
                                    adminBarco.menuTipoBarco();
                                case 5 ->
                                    adminTransaccion.menuAdministrativo();
                                default ->
                                    System.out.println("Error. "
                                            + "opción erronea...");
                                case 20 ->
                                    System.out.println("Hasta luego, "
                                            + "saliendo del programa...");
                            }
                        } while (opcion != 20);

                    } else if ("GENERAL".equals(tipoUsuario)) {
                        do {
                            menuGeneral();
                            opcion = Utilidades.validaicionIntTry(leer);
                            switch (opcion) {
                                case 1 ->
                                    adminUsuario.mostrarMenuGeneral();
                                case 2 ->
                                    adminPuerto.mostrarMenuGeneral();
                                case 3 ->
                                    adminZona.mostrarMenuGeneral();
                                case 4 ->
                                    adminBarco.mostrarMenuGeneral();
                                case 5 ->
                                    adminTransaccion.menuGeneral();
                                default ->
                                    System.out.println("Error."
                                            + "opción erronea");
                                case 6 ->
                                    System.out.println("Hasta luego, "
                                            + "saliendo del programa...");
                            }
                        } while (opcion != 6);
                    }
                }
                case 3 ->
                    System.out.println("Hasta luego, saliendo del "
                            + "programa...");
                default ->
                    System.out.println("Error. opción erronea...");
            }
        } while (opc != 3);

        /* do{
            menuAdministrativo();
            opcion = Utilidades.validaicionIntTry(leer);
            switch(opcion){
                case 1 -> adminUsuario.menuUsuarioAdministrativo();
                case 2 -> adminPuerto.mostrarMenu();
                case 3 -> adminZona.mostrarMenu();
                //case 4 ->
                default -> System.out.println("Error. opción erronea...");
                case 20 ->System.out.println("Hasta luego, saliendo del "
                                            + "programa...");
            }
        }while(opcion!=20);*/
    }

    public static void menuAdministrativo() {
        System.out.println(String.format("""
                                            1.- Administrar Usuarios
                                            2.- Administrar Puerto
                                            3.- Administrar Zonas Pesqueras
                                            4.- Administrar Barcos
                                            5.- Administrar transacciones
                                        
                                            20.- Salir
                                            > """));
    }

    public static void menuGeneral() {
        System.out.println("""
                            1.- Administrar Usuarios
                            2.- Administrar Puerto
                            3.- Administrar Zonas Pesqueras
                            4.- Administrar barcos
                            5.- Administrar Transacciones
                            6.- salir
                            > """);
    }

    public static void mostrarMenuPrincipal() {
        String menu = """
                        ---- Administración de Usuarios ---
                        1.- Registrar Usuario
                        2.- Iniciar Sesión
                        3.- Salir 
                        > """;
        System.out.println(menu);
    }// se cierra la función mostrarMenuPrincipal();
}
