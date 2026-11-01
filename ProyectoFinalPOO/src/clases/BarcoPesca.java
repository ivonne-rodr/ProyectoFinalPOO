/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.util.ArrayList;

/**
 *
 * @author jimiv
 */
public class BarcoPesca extends Barco {
    private float cantidadToneladas;
    private ArrayList<Especie> especies;
    
    public BarcoPesca(){
        especies = new ArrayList();
    }
    
    public BarcoPesca(float cantidadToneladas, ArrayList<Especie> especies){
        this.cantidadToneladas = cantidadToneladas;
        this.especies = especies;
    }

    public float getCantidadToneladas() {
        return cantidadToneladas;
    }

    public void setCantidadToneladas(float cantidadToneladas) {
        this.cantidadToneladas = cantidadToneladas;
    }

    public ArrayList<Especie> getEspecies() {
        return especies;
    }

    public void setEspecies(ArrayList<Especie> especies) {
        this.especies = especies;
    }
    
    
}
