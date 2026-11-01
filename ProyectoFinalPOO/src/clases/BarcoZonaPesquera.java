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
   
   public BarcoZonaPesquera(){
       
   }

    public BarcoZonaPesquera(LocalDateTime fechaHoraEntrada, LocalDateTime fechaHoaraSalida) {
        this.fechaHoraEntrada = fechaHoraEntrada;
        this.fechaHoaraSalida = fechaHoaraSalida;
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
   
   
}
