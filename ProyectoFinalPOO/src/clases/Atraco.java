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
public class Atraco {
    private Date fecha;
    private Transaccion transaccion;
    private String matricula_FK;
    private String codigo_FK;
    private Integer idAtraco;
    
    public Atraco(){
        
    }

    public Atraco(Date fecha ) {
        this.fecha = fecha;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Transaccion getTransaccion() {
        return transaccion;
    }

    public void setTransaccion(Transaccion transaccion) {
        this.transaccion = transaccion;
    }

    public String getMatricula_FK() {
        return matricula_FK;
    }

    public void setMatricula_FK(String matricula_FK) {
        this.matricula_FK = matricula_FK;
    }

    public String getCodigo_FK() {
        return codigo_FK;
    }

    public void setCodigo_FK(String codigo_FK) {
        this.codigo_FK = codigo_FK;
    }

    public Integer getIdAtraco() {
        return idAtraco;
    }

    public void setIdAtraco(Integer idAtraco) {
        this.idAtraco = idAtraco;
    }
    
    
}
