/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package dao;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

import clases.Barco;
import clases.BarcoCarga;
import conexion.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;

/**
 *
 * @author akyer
 */

public class BarcoDAOTest {

    private BarcoDAO barcoDAO;
    private Barco barcoPrueba;
    private final String MATRICULA_TEST = "TEST-BARCO-BASE";

    @Before
    public void setUp() {
        barcoDAO = new BarcoDAO();
        
        // Limpiar cualquier residuo previo en la base de datos
        eliminarRegistroBD(MATRICULA_TEST);

        // Como Barco es abstracta, instanciamos una clase concreta (BarcoCarga) polimórficamente
        BarcoCarga cargaPrueba = new BarcoCarga();
        cargaPrueba.setMatricula(MATRICULA_TEST);
        cargaPrueba.setBandera("Mexicana");
        cargaPrueba.setNombre("Barco Base Test");
        cargaPrueba.setPeso(3000.00);
        cargaPrueba.setBotadura(new Date());
        cargaPrueba.setCantidadContenedores(50); // Necesario para la tabla hija si aplica

        barcoPrueba = cargaPrueba;
    }

    @After
    public void tearDown() {
        // Limpiar los datos de prueba al finalizar cada test
        eliminarRegistroBD(MATRICULA_TEST);
        barcoDAO = null;
        barcoPrueba = null;
    }

    private void eliminarRegistroBD(String matricula) {
        try (Connection con = ConexionBD.conectar()) {
            if (con != null) {
                // Borrar primero de las tablas hijas por integridad referencial y luego de Barco
                try (PreparedStatement ps1 = con.prepareStatement("DELETE FROM BarcoCarga WHERE matricula = ?");
                     PreparedStatement ps2 = con.prepareStatement("DELETE FROM BarcoPasajero WHERE matricula = ?");
                     PreparedStatement ps3 = con.prepareStatement("DELETE FROM BarcoPesca WHERE matricula = ?");
                     PreparedStatement ps4 = con.prepareStatement("DELETE FROM Barco WHERE matricula = ?")) {
                    ps1.setString(1, matricula);
                    ps1.executeUpdate();
                    ps2.setString(1, matricula);
                    ps2.executeUpdate();
                    ps3.setString(1, matricula);
                    ps3.executeUpdate();
                    ps4.setString(1, matricula);
                    ps4.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en limpieza de BarcoDAO test: " + e.getMessage());
        }
    }

    @Test
    public void testInsertar() {
        boolean resultado = barcoDAO.insertar(barcoPrueba);
        assertTrue("El barco debería insertarse correctamente", resultado);
    }

    @Test
    public void testListar() {
        barcoDAO.insertar(barcoPrueba);
        List<Barco> lista = barcoDAO.listar();
        assertNotNull("La lista de barcos no debe ser nula", lista);
        assertFalse("La lista debe contener elementos", lista.isEmpty());
    }

    @Test
    public void testActualizar() {
        barcoDAO.insertar(barcoPrueba);

        // Modificamos algunos valores para probar la actualización
        barcoPrueba.setNombre("Barco Modificado");
        barcoPrueba.setPeso(4500.00);
        
        boolean actualizado = barcoDAO.actualizar(barcoPrueba);
        assertTrue("El barco debería actualizarse correctamente", actualizado);
    }

    @Test
    public void testEliminar() {
        barcoDAO.insertar(barcoPrueba);

        boolean eliminado = barcoDAO.eliminar(MATRICULA_TEST);
        assertTrue("El barco debería eliminarse correctamente", eliminado);
    }
}
