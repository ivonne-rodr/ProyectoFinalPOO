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
public class AdministracionPuertoTest {
    private InputStream originalIn;
    private PrintStream originalOut;
    private Scanner scannerOriginal;
    private ByteArrayOutputStream salidaCapturada;
    private Scanner  scannerPrueba;
    AdministracionPuerto adminPuerto;
    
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
        adminPuerto = new AdministracionPuerto();
        
    }
    
    @After
    public void tearDown(){
        System.setIn(originalIn);
        System.setOut(originalOut);
        if(scannerOriginal != null){
            Utilidades.leer = scannerOriginal;
            actualizarCampoEstaticoLeer(AdministracionPuerto.class, scannerOriginal);
        }
        
    }
    
    @Test
    public void testMostrarMenuSalirDirecto(){
        prepararEntrada("6\n");
        
        adminPuerto.mostrarMenu();
        
        String salida = salidaCapturada.toString(StandardCharsets.UTF_8);
        assertTrue(salida.contains("Saliendo..."));
    }
    
    @Test
    public void testMostrarMenuGeneralSalirDirecto(){
        prepararEntrada("2\n");
        
        adminPuerto.mostrarMenuGeneral();
        
        String salida = salidaCapturada.toString(StandardCharsets.UTF_8);
        assertTrue(salida.contains("Saliendo..."));
    }
    
    @Test
    public void testRegistrarPuertoAbortarFuncion(){
        prepararEntrada("si\n");
        
        adminPuerto.registrarPuerto();
        
        String salida = salidaCapturada.toString(StandardCharsets.UTF_8);
        assertTrue(salida.contains("Saliendo..."));
    }
    
    @Test
    public void testEdicionPuertoAbortarFuncion(){
        prepararEntrada("si\n");
        
        adminPuerto.edicionPuerto();
        
        String salida = salidaCapturada.toString(StandardCharsets.UTF_8);
        assertTrue(salida.contains("Saliendo..."));
    }
    
    @Test
    public void testEliminarPuertoAbortarFuncion(){
        prepararEntrada("si\n");
        
        adminPuerto.eliminarPuerto();
        
        String salida = salidaCapturada.toString(StandardCharsets.UTF_8);
        assertTrue(salida.contains("Saliendo..."));
    }
    
    @Test
    public void testConsultarPuertoAbortarFuncion(){
        prepararEntrada("si\n");
        
        adminPuerto.consultarPuerto();
        
        String salida = salidaCapturada.toString(StandardCharsets.UTF_8);
        assertTrue(salida.contains("Saliendo..."));
    }
    
    
    
}