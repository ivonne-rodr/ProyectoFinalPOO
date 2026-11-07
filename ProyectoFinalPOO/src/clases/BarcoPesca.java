/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author jimiv
 */
public class BarcoPesca extends Barco {
    private Double cantidadToneladas;
    private ArrayList<Especie> especies;
    
    public BarcoPesca(){
        especies = new ArrayList();
    }

    public BarcoPesca(String bandera, String nombre, Double peso, Date botadura,
                        Double cantidadToneladas, ArrayList<Especie> especies) {
        super(bandera, nombre, peso, botadura);
        this.cantidadToneladas = cantidadToneladas;
        this.especies = especies;
    }
    
    

    public Double getCantidadToneladas() {
        return cantidadToneladas;
    }

    public void setCantidadToneladas(Double cantidadToneladas) {
        this.cantidadToneladas = cantidadToneladas;
    }

    public ArrayList<Especie> getEspecies() {
        return especies;
    }

    public void setEspecies(ArrayList<Especie> especies) {
        this.especies = especies;
    }
    
    
}
