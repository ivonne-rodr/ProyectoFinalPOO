/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author jimiv
 */
public class ZonaPesquera {
    private String claveGeolocalizacion;
    private String latitud;
    private String longitud;
    private Double radioKm;
    
    public ZonaPesquera(){
        
    }

    public ZonaPesquera( String latitud, String longitud, Double radioKm) {
        this.claveGeolocalizacion = GeneradorCodigo.generarClaveZonaPesquera();
        //El sistema genera la claveGeolocalizacion automaticamente
        this.latitud = latitud;
        this.longitud = longitud;
        this.radioKm = radioKm;
    }

    public String getClaveGeolocalizacion() {
        return claveGeolocalizacion;
    }

    public void setClaveGeolocalizacion(String claveGeolocalizacion) {
        this.claveGeolocalizacion = claveGeolocalizacion;
    }

    public String getLatitud() {
        return latitud;
    }

    public void setLatitud(String latitud) {
        this.latitud = latitud;
    }

    public String getLongitud() {
        return longitud;
    }

    public void setLongitud(String longitud) {
        this.longitud = longitud;
    }

    public Double getRadioKm() {
        return radioKm;
    }

    public void setRadioKm(Double radioKm) {
        this.radioKm = radioKm;
    }
    
    
}
