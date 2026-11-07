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
    private String claveGeolocalizacion_FK;
    private String matricula_FK;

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

    public String getClaveGeolocalizacion_FK() {
        return claveGeolocalizacion_FK;
    }

    public void setClaveGeolocalizacion_FK(String claveGeolocalizacion_FK) {
        this.claveGeolocalizacion_FK = claveGeolocalizacion_FK;
    }

    public String getMatricula_FK() {
        return matricula_FK;
    }

    public void setMatricula_FK(String matricula_FK) {
        this.matricula_FK = matricula_FK;
    }
    
    @Override
    public String toString() {
        return nombreEspeciePez;
}
}
