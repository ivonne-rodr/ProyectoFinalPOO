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
public abstract class Barco {
    private String matricula;
    private String bandera;
    private String nombre;
    private Double peso;
    private Date botadura;
    
    public Barco(){
        
    }
    
    public Barco(String bandera, String nombre, Double peso, Date botadura){
        this.matricula = GeneradorCodigo.generarMatriculaBarco();
        //La matricula se generara automaticamente
        this.bandera = bandera;
        this.nombre = nombre;
        this.peso = peso;
        this.botadura = botadura;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    
    public String getBandera() {
        return bandera;
    }

    public void setBandera(String bandera) {
        this.bandera = bandera;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public Date getBotadura() {
        return botadura;
    }

    public void setBotadura(Date botadura) {
        this.botadura = botadura;
    }

    public abstract void mostrarAtributosUnicos();

    public abstract void editarAtributosUnicos();
    
    public abstract void registrarAtributosUnicos();
    

}
