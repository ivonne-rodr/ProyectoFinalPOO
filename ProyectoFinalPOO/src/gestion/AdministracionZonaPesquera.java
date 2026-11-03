/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Especie;
import clases.ZonaPesquera;
import utilidades.Utilidades;
import java.util.ArrayList;

/**
 *
 * @author jimiv
 */
public class AdministracionZonaPesquera {
    private ArrayList<ZonaPesquera> zonasPesqueras = new ArrayList();

    public void mostrarMenu(){
        Integer opcion;
        do{
        String menu = """
                      ---- Administración de la Zona Pesquera ---
                      1.- Registrar Zona Pesquera
                      2.- Editar Zona Pesquera
                      3.- Eliminar Zona Pesquera
                      4.- Consultar Zona Pesquera
                      5.- Salir 
                      > """;
        
            System.out.println(menu);
            opcion = Utilidades.leer.nextInt();
            Utilidades.leer.nextLine();
            
            switch(opcion){
                case 1 -> registrarZona();
                case 5 -> System.out.println("Saliendo...");
                default -> System.out.println("Error. opción elegida erronea.");
            }
    }while(opcion!=5);
    }// Se cierra función mostrarMenú
    
    public void menuEdicionZona(){
        String menu = """
                      --- Ingrese el campo a alterar ---
                      1.- Editar la altitud
                      2.- Editar la longitud
                      3.- Editar el radio
                      4.- Editar la lista de especies
                      5.- Salir
                      > """;
        System.out.println(menu);
    }//Se cierra funcion menuEdicionZona

    
    public boolean hayRegistros(){
        return zonasPesqueras != null &&
           !zonasPesqueras.isEmpty(); 
    }//Se cierra función hayRegistros
    
    public void mostrarRegistrosZonas(){
        if( !hayRegistros() ){
            System.out.println("No hay registros de zonas en el sistema");
            return;
        }
        System.out.println("Zonas registradas: ");
        int identificador = 1;
        for( ZonaPesquera c : zonasPesqueras){
            System.out.println(String.format("%d.- Clave de geolocalización: %s"
                    + "\n   Latitud: %d \n  Longitud: %d \n Radio: %.2f"
                    + "\nEspecies: %s ",
            identificador,
            c.getClaveGeolocalizacion(),
            c.getLatitud(),
            c.getLongitud(),
            c.getRadioKm(),
            c.getEspecies()));
            identificador++;
        }
        System.out.println("...");
    }
    
    public void registrarZona(){
        ZonaPesquera zona = new ZonaPesquera();
        ArrayList<Especie> especies = new ArrayList();
        boolean bandAltitud = false;
        boolean bandLongitud = false;
        System.out.println("Introduce los datos de la Zona Pesquera: ");
        do{
        System.out.println("Ingrese altitud (90° - -90°) utilize unicamente "
                + "números: ");
        Integer altitud = Utilidades.leer.nextInt();
        Utilidades.leer.nextLine();
            if( ( altitud > 90 ) ||( altitud < -90 )){
                System.out.println("Error. Valor invalido intente de nuevo");
            }else{
                bandAltitud = true;
                zona.setLatitud(altitud);
            }
        }while( !bandAltitud );
        do{
        System.out.println("Ingrese longitud (180° - -180°) utilize unicamente "
                + "números: ");
        Integer longitud = Utilidades.leer.nextInt();
        Utilidades.leer.nextLine();
            if( ( longitud > 180 ) ||( longitud < -180 )){
                System.out.println("Error. Valor invalido intente de nuevo");
            }else{
                bandLongitud = true;
                zona.setLongitud(longitud);
            }
        }while( !bandLongitud );
        System.out.println("Ingrese el radio de la zona en Kilometros: ");
        Double radioKm = Utilidades.leer.nextDouble();
        zona.setRadioKm(radioKm);
        Utilidades.leer.nextLine();
        Integer contador=1;
        System.out.println("Ingrese especies que habitan la zona pesquera (Deje "
                + "un salto de linea para terminar): ");
        String especimen;
        do{
        System.out.println(contador++ + ".-" );
        especimen = Utilidades.leer.nextLine();
        if( !especimen.isBlank() ){
        especies.add(new Especie(especimen));
        zona.setEspecies(especies);
        }
        }while( !especimen.isBlank() );
        zonasPesqueras.add(zona);
        System.out.println("Zona pesquera registrada con exito. La clave "
                + "generada para esta zona es: " + 
                zona.getClaveGeolocalizacion());
    }//Se cierra funcion registrarZona
    
}
