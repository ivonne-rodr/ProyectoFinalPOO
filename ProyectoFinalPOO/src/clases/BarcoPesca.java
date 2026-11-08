/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import utilidades.Utilidades;
import static utilidades.Utilidades.leer;

/**
 *
 * @author jimiv
 */
public class BarcoPesca extends Barco {
    private Double cantidadToneladas;
    private List<Especie> especies = new ArrayList();
    
    public BarcoPesca(){
        especies = new ArrayList();
    }

    public BarcoPesca(String bandera, String nombre, Double peso, Date botadura){
        super(bandera, nombre, peso, botadura);
    }
    
    

    public Double getCantidadToneladas() {
        return cantidadToneladas;
    }

    public void setCantidadToneladas(Double cantidadToneladas) {
        this.cantidadToneladas = cantidadToneladas;
    }

    public List<Especie> getEspecies() {
        return especies;
    }

    public void setEspecies(ArrayList<Especie> especies) {
        this.especies = especies;
    }
    
    
    @Override
    public void mostrarAtributosUnicos() {
       System.out.println(String.format("""
                                        Cantidad de Toneladas:%s
                                        """, cantidadToneladas));
        System.out.println("Especies de la zona: " );
                for(Especie e : getEspecies()){
                    System.out.println(String.format("""
                                                      Nombre de especie:%s
                                                      """,
                                                      e.getNombreEspeciePez()));
                    }
    }

    @Override
    public void editarAtributosUnicos() {
       String valor;
       Double valorD;
       
       System.out.println(String.format("La cantidad de toneladas es: %s, Cambiar por: ", 
                            this.cantidadToneladas));
       valorD = Utilidades.leerDouble(leer);
       if(valorD>=0){
           this.setCantidadToneladas(valorD);
       }
       
     
       ArrayList<Especie> especies1 = new ArrayList();
        System.out.println(String.format("Especies: %s, Cambiar por: ", 
                this.getEspecies()));
        
        do{
            valor = Utilidades.leer.nextLine();
            if( !valor.isBlank() ){
                especies1.add(new Especie(valor));
                this.setEspecies(especies1);
            }
            
        }while( !valor.isBlank() );
    }

    @Override
    public void registrarAtributosUnicos() {

                System.out.println("Ingresa la cantidad de toneladas del barco: ");
                this.cantidadToneladas = Utilidades.leerDouble(leer);
                
                Integer contador=1;
                System.out.println("Ingresa especies que tiene el barco "
                        + "(Deje un salto de linea para terminar): ");
                 String especimen;
                 
                 do{
                     System.out.print(contador++ + ".-" );
                     especimen = Utilidades.leer.nextLine();
                     if( !especimen.isBlank() ){
                         this.especies.add(new Especie(especimen));

                     }
                 }while( !especimen.isBlank() );
    }
    
    
}
