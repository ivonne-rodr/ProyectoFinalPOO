/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author jimiv
 */
public class Puerto {
    private String codigo;
    private String nombre;
    private Integer cantidadBarcos;
    private String ciudad;
    private String pais;
    
    public Puerto(){
    }
    
    public Puerto( String nombre, Integer cantidadBarcos, String ciudad,
                    String pais){
        this.codigo = GeneradorCodigo.generarCodigoPuerto();
        //El código se crea automaticamente
        this.nombre = nombre;
        this.cantidadBarcos = cantidadBarcos;
        this.ciudad = ciudad;
        this.pais = pais;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getCantidadBarcos() {
        return cantidadBarcos;
    }

    public void setCantidadBarcos(Integer cantidadBarcos) {
        this.cantidadBarcos = cantidadBarcos;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }
    
    
}
