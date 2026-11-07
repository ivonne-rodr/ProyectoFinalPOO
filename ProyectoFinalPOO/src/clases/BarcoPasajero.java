/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.util.Date;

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
            Date botadura,Integer cantidadPasajeros, Integer numeroPisos, 
            String tipoViaje    ) {
        super(bandera, nombre, peso, botadura);
        this.cantidadPasajeros = cantidadPasajeros;
        this.numeroPisos = numeroPisos;
        this.tipoViaje = tipoViaje;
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
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void registrarAtributosUnicos() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
}
