/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.util.Date;
import utilidades.Utilidades;
import static utilidades.Utilidades.leer;

/**
 *
 * @author jimiv
 */
public class BarcoPasajero extends Barco {
    private Integer cantidadPasajeros;
    private Integer numeroPisos;
    private String tipoViaje;
    
    public BarcoPasajero(){
    }

    public BarcoPasajero(String bandera, String nombre, Double peso, 
            Date botadura ) {
        super(bandera, nombre, peso, botadura);
    }
    
    public Integer getCantidadPasajeros() {
        return cantidadPasajeros;
    }

    public void setCantidadPasajeros(Integer cantidadPasajeros) {
        this.cantidadPasajeros = cantidadPasajeros;
    }

    public Integer getNumeroPisos() {
        return numeroPisos;
    }

    public void setNumeroPisos(Integer numeroPisos) {
        this.numeroPisos = numeroPisos;
    }

    public String getTipoViaje() {
        return tipoViaje;
    }

    public void setTipoViaje(String tipoViaje) {
        this.tipoViaje = tipoViaje;
    }

    @Override
    public void mostrarAtributosUnicos() {
        System.out.println(String.format("""
                                            Cantidad de Pasajeros:%S
                                            Cantidad de Pisos:%S
                                            Tipo de viaje:%s
                                            """,
                                            getCantidadPasajeros(),
                                            getNumeroPisos(),
                                            getTipoViaje()));
    }

    @Override
    public void editarAtributosUnicos() {
        Integer valor;
        String valor1;
        System.out.println(String.format("Cantidad de pasajeros:%s "
                                        + "Cambiar por:",
                                        this.getCantidadPasajeros()));
        valor = Utilidades.leerInteger(leer);
        if( valor >= 0 ){
            this.setCantidadPasajeros(valor);
        }
        
        System.out.println(String.format("Numero de pisos:%s Cambiar por:  ",
                                        this.getNumeroPisos()));
        valor = Utilidades.leerInteger(leer);
        if(valor >= 0){
            this.setNumeroPisos(valor);
        }
        
        System.out.println(String.format("Tipo de viaje: %s, Cambiar por: ",
                                        this.getTipoViaje()));
        valor1 = Utilidades.leer.nextLine();
        
        if(Utilidades.salir(valor1)){
            System.out.println("Operación cancelada por el usuario.");
            return;
        }
        if(!valor1.isBlank() && !valor1.isEmpty()){
            this.setTipoViaje(valor1);
        }
        
    }

    @Override
    public void registrarAtributosUnicos() {
        System.out.println("Ingrese la cantidad de Pasajeros: ");
        this.cantidadPasajeros = Utilidades.leerInteger(leer);
        System.out.println("Ingrese la cantidad de pisos: ");
        this.numeroPisos = Utilidades.leerInteger(leer);
        System.out.println("Ingresa el tipo de viaje: ");
        this.tipoViaje = Utilidades.leer.nextLine();
        
        if(Utilidades.salir(tipoViaje)){
            System.out.println("Operación cancelada por el usuario.");
            return;
        }
    }
    
}
