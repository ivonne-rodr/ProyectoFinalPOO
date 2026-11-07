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
public class BarcoCarga extends Barco {
    public Integer cantidadContenedores;
    
    public BarcoCarga(){
        
    }

    public BarcoCarga(String bandera,String nombre, Double peso, Date botadura,
            Integer cantidadContenedores) {
        super(bandera, nombre, peso, botadura);
        this.cantidadContenedores = cantidadContenedores;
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
    
    
}
