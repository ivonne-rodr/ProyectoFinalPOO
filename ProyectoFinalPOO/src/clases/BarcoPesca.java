/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author jimiv
 */
public class BarcoPesca extends Barco {
    private float cantidadToneladas;
    
    public BarcoPesca(){
        
    }
    
    public BarcoPesca(float cantidadToneladas){
        this.cantidadToneladas = cantidadToneladas;
    }

    public float getCantidadToneladas() {
        return cantidadToneladas;
    }

    public void setCantidadToneladas(float cantidadToneladas) {
        this.cantidadToneladas = cantidadToneladas;
    }
    
    
}
