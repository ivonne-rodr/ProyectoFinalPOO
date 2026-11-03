/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author jimiv
 */
public class Especie {
    private String nombreEspeciePez;
    
    public Especie(){
        
    }

    public Especie(String nombreEspeciePez) {
        this.nombreEspeciePez = nombreEspeciePez;
    }

    public String getNombreEspeciePez() {
        return nombreEspeciePez;
    }

    public void setNombreEspeciePez(String nombreEspeciePez) {
        this.nombreEspeciePez = nombreEspeciePez;
    }
    
    @Override
    public String toString() {
        return nombreEspeciePez;
}
}
