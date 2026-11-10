/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import dao.BarcoPescaDAO;
import dao.BarcoZonaDAO;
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

    public BarcoPesca(String bandera, String nombre, Double peso, 
                        Date botadura){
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

    public void setEspecies(List<Especie> especies) {
        this.especies = especies;
    }
    
    @Override
    public void mostrarAtributosUnicos() {
        BarcoPescaDAO barcopescaDAO = new BarcoPescaDAO();
        BarcoZonaDAO bzDAO = new BarcoZonaDAO();
        
        if (this.getMatricula() != null) {
            BarcoPesca fresco = barcopescaDAO.buscarPorId(this.getMatricula());
            if (fresco != null && fresco.getEspecies() != null) {
                this.setEspecies(fresco.getEspecies());
            }
        }
        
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
                
        System.out.println("Estas son las zonas a las "
                            + "que ha entrado el barco:");
        List <BarcoZonaPesquera > zonas = bzDAO.Listar();
        List <BarcoZonaPesquera> auxiliar = new ArrayList();
        for(BarcoZonaPesquera b : zonas){
            if(b.getMatricula_FK().equalsIgnoreCase(this.getMatricula())){
                auxiliar.add(b);
            }
        }
        
        for(BarcoZonaPesquera b : auxiliar){
            System.out.println(String.format("""
                                             Id Navegacion:%s
                                             Fecha entrada:%s
                                             Fecha Salida:%s
                                             Matricula del barco:%S
                                             Clave geolocalizacion:%s
                                             """,
                                                b.getIdNavegacion(),
                                                b.getFechaHoraEntrada(),
                                                b.getFechaHoaraSalida(),
                                                b.getMatricula_FK(),
                                                b.getClaveGeolocalizacion_FK()));
        }     
      
    }
    /*
    @Override
    public void editarAtributosUnicos() {
       String valor;
       Double valorD;
       
       System.out.println(String.format("La cantidad de toneladas es: %s,
                                        Cambiar por: ", 
                                        this.cantidadToneladas));
       valorD = Utilidades.leerDouble(leer);
       if(valorD>=0){
           this.setCantidadToneladas(valorD);
       }
       
     
       List<Especie> especies1 = new ArrayList();
        System.out.println(String.format("Especies: %s, Cambiar por: ", 
                this.getEspecies()));
        
        do{
            valor = Utilidades.leer.nextLine();
            if( !valor.isBlank() ){
                especies1.add(new Especie(valor));
                this.setEspecies(especies1);
            }
            
        }while( !valor.isBlank() );
    }*/

    @Override
    public void editarAtributosUnicos() {
        String valor;
        Double valorD;
        
        System.out.format("La cantidad de toneladas es: %s, Cambiar por "
                            + "(Enter para dejar igual): ", 
                            this.cantidadToneladas);
        // Ojo: si tu Utilidades.leerDouble() no maneja bien los Enters vacíos, 
        // asegúrate de validarlo, pero supongamos que tu lógica actual funciona bien para el número:
        valorD = Utilidades.leerDouble(leer);
        if(valorD != null && valorD >= 0){
            this.setCantidadToneladas(valorD);
        }
        
        // --- MOSTRAR LAS ESPECIES ACTUALES BONITAS ---
        System.out.println("\nEspecies actuales del barco:");
        if (getEspecies() != null && !getEspecies().isEmpty()) {
            for (int i = 0; i < getEspecies().size(); i++) {
                System.out.println("  " + (i + 1) + ".- " + getEspecies().get(i).getNombreEspeciePez());
            }
        } else {
            System.out.println("  (No tiene especies registradas)");
        }

        System.out.println("\n¿Deseas reemplazar las especies? (Escribe 'si' "
                            + "para cambiarlas o presiona Enter "
                            + "para conservarlas): ");
        String decision = Utilidades.leer.nextLine();

        if (decision.equalsIgnoreCase("si")) {
            List<Especie> nuevasEspecies = new ArrayList<>();
            Integer contador = 1;
            System.out.println("Ingresa las nuevas especies (Deje un salto de"
                                + " línea en blanco para terminar): ");
            
            String especimen;
            do {
                System.out.print(contador++ + ".- ");
                especimen = Utilidades.leer.nextLine();
                if (!especimen.isBlank()) {
                    nuevasEspecies.add(new Especie(especimen));
                }
            } while (!especimen.isBlank());

            // Solo actualizamos si el usuario realmente escribió algo nuevo
            if (!nuevasEspecies.isEmpty()) {
                this.setEspecies(nuevasEspecies);
                System.out.println("¡Especies actualizadas con éxito!");
            }
        } else {
            System.out.println("Se conservan las especies anteriores.");
        }
    }
    
    
    @Override
    public void registrarAtributosUnicos() {

                System.out.println("Ingresa la cantidad de toneladas"
                                    + " del barco: ");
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
