/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.util.Date;
import utilidades.Utilidades;
import static utilidades.Utilidades.leer;

/**
 *
 * @author jimiv
 */
public class BarcoCarga extends Barco {
    public Integer cantidadContenedores;
    
    public BarcoCarga(){
        
    }

    public BarcoCarga(String bandera,String nombre, Double peso, Date botadura){
        super(bandera, nombre, peso, botadura);
    }
    
    public BarcoCarga(Integer cantidadContenedores){
        this.cantidadContenedores = cantidadContenedores;
    }

    public Integer getCantidadContenedores() {
        return cantidadContenedores;
    }

    public void setCantidadContenedores(Integer cantidadContenedores) {
        this.cantidadContenedores = cantidadContenedores;
    }

    @Override
    public void mostrarAtributosUnicos() {
        System.out.println(String.format("Cantidad de contenedores:%s ",
                                cantidadContenedores));
    }

    @Override
    public void editarAtributosUnicos() {
        Integer valor;
        System.out.println(String.format("Cantidad de contenedores:%s "
                                            + "Cambiar por:",
                                            this.getCantidadContenedores()));
        valor = Utilidades.leerInteger(leer);
        if(valor>=0){
            this.setCantidadContenedores(valor);
        }
        
    }

    @Override
    public void registrarAtributosUnicos() {
       System.out.println("Ingresa la cantidad de contenendores "
                        + "del barco: ");
        this.cantidadContenedores = Utilidades.leerInteger(leer);
    }
    
}
