/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package dao;

import java.sql.SQLException;
import clases.Atraco;
import java.sql.Connection;
import conexion.ConexionBD;
import java.util.Date;
import java.util.List;
import org.junit.After;
import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Before;
import java.sql.PreparedStatement;


/**
 *
 * @author akyer
 */
public class AtracoDAOTest {

    private AtracoDAO atracoDAO;
    private Atraco atracoPrueba;

    @Before
    public void setUp() {
        atracoDAO = new AtracoDAO();
        
        // 1. Insertar registros padres obligatorios para satisfacer las Foreign Keys
        insertarPadresDePrueba();

        // 2. Configurar el objeto atraco con datos que coincidan con los padres
        atracoPrueba = new Atraco();
        atracoPrueba.setFecha(new Date(System.currentTimeMillis()));
        atracoPrueba.setMatricula_FK("TEST-BARCO");
        atracoPrueba.setCodigo_FK("PORT-TEST");
    }

    @After
    public void tearDown() {
        // Limpiar los datos de prueba de la base de datos al finalizar
        try (Connection con = ConexionBD.conectar()) {
            if (con != null) {
                // Borrar en orden inverso por las restricciones de llave foránea
                try (PreparedStatement ps1 = con.prepareStatement("DELETE FROM Atraco WHERE matricula_FK = 'TEST-BARCO'");
                     PreparedStatement ps2 = con.prepareStatement("DELETE FROM Barco WHERE matricula = 'TEST-BARCO'");
                     PreparedStatement ps3 = con.prepareStatement("DELETE FROM Puerto WHERE codigo = 'PORT-TEST'")) {
                    ps1.executeUpdate();
                    ps2.executeUpdate();
                    ps3.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en limpieza de pruebas: " + e.getMessage());
        }
        
        atracoDAO = null;
        atracoPrueba = null;
    }

    private void insertarPadresDePrueba() {
        try (Connection con = ConexionBD.conectar()) {
            if (con != null) {
                // Insertar Puerto de prueba
                String puertoPrueba = "IF NOT EXISTS (SELECT 1 FROM Puerto WHERE codigo = 'PORT-TEST')"
                                    + "BEGIN "
                                    + "INSERT INTO Puerto (codigo, pais, cantidadBarcos, ciudad, nombre) "
                                    + "VALUES ('PORT-TEST', 'Mexico', 1, 'Veracruz', 'Puerto Test') "
                                    + "END";
                try (PreparedStatement psPuerto = con.prepareStatement(puertoPrueba)){
                        //"INSERT IGNORE INTO Puerto (codigo, pais, cantidadBarcos, ciudad, nombre) VALUES ('PORT-TEST', 'Mexico', 1, 'Veracruz', 'Puerto Test')")) {
                    psPuerto.executeUpdate();
                }
                // Insertar Barco de prueba
                String barcoPrueba = "IF NOT EXISTS (SELECT 1 FROM Barco WHERE matricula = 'TEST-BARCO')"
                                    + "BEGIN "
                                    + "INSERT INTO Barco (matricula, bandera, nombre, peso, botadura) "
                                    + "VALUES ('TEST-BARCO', 'Mexicana', 'Barco Test', 1500.00, '2023-01-01') "
                                    + "END";
                try (PreparedStatement psBarco = con.prepareStatement(barcoPrueba)){
                        //"INSERT IGNORE INTO Barco (matricula, bandera, nombre, peso, botadura) VALUES ('TEST-BARCO', 'Mexicana', 'Barco Test', 1500.00, '2023-01-01')")) {
                    psBarco.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al preparar datos padres: " + e.getMessage());
        }
    }

    @Test
    public void testInsertar() {
        boolean resultado = atracoDAO.insertar(atracoPrueba);
        assertTrue("El atraco debería insertarse correctamente", resultado);
    }

    @Test
    public void testListar() {
        atracoDAO.insertar(atracoPrueba);
        List<Atraco> lista = atracoDAO.listar();
        assertNotNull("La lista de atracos no debe ser nula", lista);
        assertFalse("La lista no debe estar vacía", lista.isEmpty());
    }

    @Test
    public void testBuscarPorIdYActualizar() {
        atracoDAO.insertar(atracoPrueba);
        
        List<Atraco> lista = atracoDAO.listar();
        assertFalse("Debe haber al menos un registro en la base de datos", lista.isEmpty());
        
        Atraco atracoRegistrado = lista.get(lista.size() - 1);
        
        Atraco encontrado = atracoDAO.buscarPorId(atracoRegistrado.getIdAtraco());
        assertNotNull("El atraco encontrado no debe ser nulo", encontrado);
        assertEquals(atracoRegistrado.getIdAtraco(), encontrado.getIdAtraco());

        encontrado.setCodigo_FK("PORT-TEST");
        boolean actualizado = atracoDAO.actualizar(encontrado);
        assertTrue("El atraco debería actualizarse correctamente", actualizado);
    }

    @Test
    public void testEliminar() {
        atracoDAO.insertar(atracoPrueba);
        
        List<Atraco> lista = atracoDAO.listar();
        assertFalse("Debe haber registros para eliminar", lista.isEmpty());
        
        Atraco atracoAEliminar = lista.get(lista.size() - 1);
        
        boolean eliminado = atracoDAO.eliminar(atracoAEliminar.getIdAtraco());
        assertTrue("El atraco debería eliminarse correctamente", eliminado);
        
        Atraco noEncontrado = atracoDAO.buscarPorId(atracoAEliminar.getIdAtraco());
        assertNull("El atraco eliminado ya no debería existir en la base de datos", noEncontrado);
    }
}
