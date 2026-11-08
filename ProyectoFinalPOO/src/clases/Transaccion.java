/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.time.LocalDateTime;
import java.util.Date;

/**
 *
 * @author jimiv
 */
public class Transaccion {
    private String claveTransaccion;
    private LocalDateTime fecha;
    private String tipoTransaccion;
    private Float cantidadElementosCarga;
    private Float cantidadElementosDescarga;
    private Integer idAtraco_FK; 
    
    public Transaccion(){
        
    }

    public Transaccion( LocalDateTime fecha, String tipoTransaccion,
            Float cantidadElementosCarga, Float cantidadElementosDescarga) {
        this.claveTransaccion = GeneradorCodigo.generarClaveTransaccion();
        //El sistema generará la claveTransacción automaticamente
        this.fecha = fecha;
        this.tipoTransaccion = tipoTransaccion;
        this.cantidadElementosCarga = cantidadElementosCarga;
        this.cantidadElementosDescarga = cantidadElementosDescarga;
    }

    public String getClaveTransaccion() {
        return claveTransaccion;
    }

    public void setClaveTransaccion(String claveTransaccion) {
        this.claveTransaccion = claveTransaccion;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getTipoTransaccion() {
        return tipoTransaccion;
    }

    public void setTipoTransaccion(String tipoTransaccion) {
        this.tipoTransaccion = tipoTransaccion;
    }

    public Float getCantidadElementosCarga() {
        return cantidadElementosCarga;
    }

    public void setCantidadElementosCarga(Float cantidadElementosCarga) {
        this.cantidadElementosCarga = cantidadElementosCarga;
    }

    public Float getCantidadElementosDescarga() {
        return cantidadElementosDescarga;
    }

    public void setCantidadElementosDescarga(Float cantidadElementosDescarga) {
        this.cantidadElementosDescarga = cantidadElementosDescarga;
    }

    public Integer getIdAtraco_FK() {
        return idAtraco_FK;
    }

    public void setIdAtraco_FK(Integer idAtraco_FK) {
        this.idAtraco_FK = idAtraco_FK;
    }
    
}
