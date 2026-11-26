/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package gestion;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import org.junit.After;
import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Before;
import utilidades.Utilidades;

/**
 *
 * @author Personal
 */
public class AdministracionBarcoTest {
    
        
    private InputStream originalIn;
    private PrintStream originalOut;
    private Scanner scannerOriginal;
    private ByteArrayOutputStream salidaCapturada;
    private Scanner scannerPrueba;
    AdministracionBarco adminBarco;
    
     private void prepararEntrada(String entrada){
        ByteArrayInputStream in = new ByteArrayInputStream(
                                entrada.getBytes(StandardCharsets.UTF_8));
        scannerPrueba = new Scanner(in, StandardCharsets.UTF_8);
        System.setIn(in);
        Utilidades.leer = scannerPrueba;
        actualizarCampoEstaticoLeer(AdministracionPuerto.class, scannerPrueba);
    }
    
    private void actualizarCampoEstaticoLeer(Class<?> clase, Scanner nuevoScanner){
        try{
            var campo = clase.getDeclaredField("leer");
            campo.setAccessible(true);
            campo.set(null, nuevoScanner);
        } catch (NoSuchFieldException ignored){
            
        }catch(IllegalAccessException e){
            throw new RuntimeException(e);
        }
    }
    
    @Before
    public void setUp(){
        originalIn = System.in;
        originalOut = System.out;
        scannerOriginal = Utilidades.leer;
        salidaCapturada = new ByteArrayOutputStream();
        System.setOut(new PrintStream(salidaCapturada, true, 
                                        StandardCharsets.UTF_8));
        Utilidades.utilidades();
        if(Utilidades.leer == null){
            Utilidades.leer = new Scanner(System.in, StandardCharsets.UTF_8);
        }
        adminBarco = new AdministracionBarco();
        
    }
    
    @After
    public void tearDown(){
        System.setIn(originalIn);
        System.setOut(originalOut);
        if(scannerOriginal != null){
            Utilidades.leer = scannerOriginal;
            actualizarCampoEstaticoLeer(AdministracionBarco.class, scannerOriginal);
        }
    }
    
    @Test
    public void testMostrarMenuGeneralSalirDirecto(){
        prepararEntrada("4\n");
        
        adminBarco.mostrarMenuGeneral();
        
        String salida = salidaCapturada.toString(StandardCharsets.UTF_8);
        assertTrue(salida.contains("Saliendo..."));
    }
    
    @Test
    public void testMenuTipoBarcoSalirDirecto(){
        prepararEntrada("4\n");
        
        adminBarco.menuTipoBarco();
        
        String salida = salidaCapturada.toString(StandardCharsets.UTF_8);
        assertTrue(salida.contains("Saliendo..."));
    }
    
    @Test
    public void testRegistrarBarcoAbortarFuncion(){
        prepararEntrada("si\n");
        
        adminBarco.registrarBarcos(1);
        
        String salida = salidaCapturada.toString(StandardCharsets.UTF_8);
        assertTrue(salida.contains("Saliendo..."));
    }
    
    @Test
    public void testEdicionBarcoAbortarFuncion(){
        prepararEntrada("si\n");
        
        adminBarco.edicionBarco();
        
        String salida = salidaCapturada.toString(StandardCharsets.UTF_8);
        assertTrue(salida.contains("Saliendo..."));
    }
    
    @Test
    public void testEliminarBarcoAbortarFuncion(){
        prepararEntrada("si\n");
        
        adminBarco.eliminarBarco();
        
        String salida = salidaCapturada.toString(StandardCharsets.UTF_8);
        assertTrue(salida.contains("Saliendo..."));
    }

}
