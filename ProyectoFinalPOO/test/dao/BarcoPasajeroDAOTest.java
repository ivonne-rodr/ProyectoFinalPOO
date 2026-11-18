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
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertEquals;

import clases.BarcoPasajero;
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


public class BarcoPasajeroDAOTest {

    private BarcoPasajeroDAO barcoPasajeroDAO;
    private BarcoPasajero barcoPrueba;
    private final String MATRICULA_TEST = "TEST-PASAJERO-01";

    @Before
    public void setUp() {
        barcoPasajeroDAO = new BarcoPasajeroDAO();
        
        eliminarRegistroBD(MATRICULA_TEST);

        barcoPrueba = new BarcoPasajero();
        barcoPrueba.setMatricula(MATRICULA_TEST);
        barcoPrueba.setBandera("Española");
        barcoPrueba.setNombre("Crucero Test");
        barcoPrueba.setPeso(12000.00);
        barcoPrueba.setBotadura(new Date());
        barcoPrueba.setCantidadPasajeros(300);
        barcoPrueba.setNumeroPisos(5);
        barcoPrueba.setTipoViaje("Internacional");
    }

    @After
    public void tearDown() {
        eliminarRegistroBD(MATRICULA_TEST);
        barcoPasajeroDAO = null;
        barcoPrueba = null;
    }

    private void eliminarRegistroBD(String matricula) {
        try (Connection con = ConexionBD.conectar()) {
            if (con != null) {
                // Borrar primero de la tabla hija y luego de la tabla padre por la Foreign Key
                try (PreparedStatement ps1 = con.prepareStatement("DELETE FROM BarcoPasajero WHERE matricula = ?");
                     PreparedStatement ps2 = con.prepareStatement("DELETE FROM Barco WHERE matricula = ?")) {
                    ps1.setString(1, matricula);
                    ps1.executeUpdate();
                    ps2.setString(1, matricula);
                    ps2.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en limpieza de prueba BarcoPasajero: " + e.getMessage());
        }
    }

    @Test
    public void testInsertar() {
        boolean resultado = barcoPasajeroDAO.insertar(barcoPrueba);
        assertTrue("El barco de pasajeros debería insertarse correctamente en ambas tablas", resultado);
    }

    @Test
    public void testListar() {
        barcoPasajeroDAO.insertar(barcoPrueba);
        List<BarcoPasajero> lista = barcoPasajeroDAO.listar();
        assertNotNull("La lista de barcos de pasajeros no debe ser nula", lista);
        assertFalse("La lista debe contener elementos", lista.isEmpty());
    }

    @Test
    public void testBuscarPorIdYActualizar() {
        barcoPasajeroDAO.insertar(barcoPrueba);

        BarcoPasajero encontrado = barcoPasajeroDAO.buscarPorId(MATRICULA_TEST);
        assertNotNull("El barco de pasajeros encontrado no debe ser nulo", encontrado);
        assertEquals(MATRICULA_TEST, encontrado.getMatricula());
        assertEquals(Integer.valueOf(300), encontrado.getCantidadPasajeros());
        assertEquals(Integer.valueOf(5), encontrado.getNumeroPisos());
        assertEquals("Internacional", encontrado.getTipoViaje());

        encontrado.setNombre("Crucero Actualizado");
        encontrado.setCantidadPasajeros(450);
        encontrado.setNumeroPisos(6);
        encontrado.setTipoViaje("Nacional");
        
        boolean actualizado = barcoPasajeroDAO.actualizar(encontrado);
        assertTrue("El barco de pasajeros debería actualizarse correctamente", actualizado);

        BarcoPasajero modificado = barcoPasajeroDAO.buscarPorId(MATRICULA_TEST);
        assertEquals("Crucero Actualizado", modificado.getNombre());
        assertEquals(Integer.valueOf(450), modificado.getCantidadPasajeros());
        assertEquals(Integer.valueOf(6), modificado.getNumeroPisos());
        assertEquals("Nacional", modificado.getTipoViaje());
    }

    @Test
    public void testEliminar() {
        barcoPasajeroDAO.insertar(barcoPrueba);

        // Probar eliminación (afecta BarcoPasajero y Barco en transacción)
        boolean eliminado = barcoPasajeroDAO.eliminar(MATRICULA_TEST);
        assertTrue("El barco de pasajeros debería eliminarse correctamente", eliminado);
        
        BarcoPasajero noEncontrado = barcoPasajeroDAO.buscarPorId(MATRICULA_TEST);
        assertNull("El barco eliminado ya no debería existir en la base de datos", noEncontrado);
    }
}
