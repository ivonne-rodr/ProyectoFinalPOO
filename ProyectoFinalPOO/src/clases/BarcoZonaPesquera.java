/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.time.LocalDateTime;

/**
 *
 * @author jimiv
 */
public class BarcoZonaPesquera {
   private LocalDateTime fechaHoraEntrada;
   private LocalDateTime fechaHoaraSalida;
   private String matricula_FK;
   private String claveGeolocalizacion_FK;
   private Integer idNavegacion;
   
   public BarcoZonaPesquera(){
       
   }

    public BarcoZonaPesquera(LocalDateTime fechaHoraEntrada, 
                            LocalDateTime fechaHoaraSalida, String matricula, 
                            String clave) {
        this.fechaHoraEntrada = fechaHoraEntrada;
        this.fechaHoaraSalida = fechaHoaraSalida;
        this.claveGeolocalizacion_FK = clave;
        this.matricula_FK = matricula;
    }

    public LocalDateTime getFechaHoraEntrada() {
        return fechaHoraEntrada;
    }

    public void setFechaHoraEntrada(LocalDateTime fechaHoraEntrada) {
        this.fechaHoraEntrada = fechaHoraEntrada;
    }

    public LocalDateTime getFechaHoaraSalida() {
        return fechaHoaraSalida;
    }

    public void setFechaHoaraSalida(LocalDateTime fechaHoaraSalida) {
        this.fechaHoaraSalida = fechaHoaraSalida;
    }

    public String getMatricula_FK() {
        return matricula_FK;
    }

    public void setMatricula_FK(String matricula_FK) {
        this.matricula_FK = matricula_FK;
    }

    public String getClaveGeolocalizacion_FK() {
        return claveGeolocalizacion_FK;
    }

    public void setClaveGeolocalizacion_FK(String claveGeolocalizacion_FK) {
        this.claveGeolocalizacion_FK = claveGeolocalizacion_FK;
    }

    public Integer getIdNavegacion() {
        return idNavegacion;
    }

    public void setIdNavegacion(Integer idNavegacion) {
        this.idNavegacion = idNavegacion;
    }
   
   
}
