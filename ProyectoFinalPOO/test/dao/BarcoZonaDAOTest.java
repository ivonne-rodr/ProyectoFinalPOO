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

import clases.BarcoZonaPesquera;
import conexion.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

/**
 *
 * @author akyer
 */

public class BarcoZonaDAOTest {

    private BarcoZonaDAO barcoZonaDAO;
    private BarcoZonaPesquera barcoZonaPrueba;
    private final String MATRICULA_TEST = "TEST-PESCA-ZONA";
    private final String ZONA_TEST = "ZONA-GEO-01";

    @Before
    public void setUp() {
        barcoZonaDAO = new BarcoZonaDAO();
        
        eliminarDatosPrueba(MATRICULA_TEST, ZONA_TEST);
        insertarPadresDePrueba(MATRICULA_TEST, ZONA_TEST);

        barcoZonaPrueba = new BarcoZonaPesquera();
        barcoZonaPrueba.setFechaHoaraSalida(LocalDateTime.now().minusHours(2));
        barcoZonaPrueba.setFechaHoraEntrada(LocalDateTime.now());
        barcoZonaPrueba.setMatricula_FK(MATRICULA_TEST);
        barcoZonaPrueba.setClaveGeolocalizacion_FK(ZONA_TEST);
    }

    @After
    public void tearDown() {
        eliminarDatosPrueba(MATRICULA_TEST, ZONA_TEST);
        barcoZonaDAO = null;
        barcoZonaPrueba = null;
    }

    private void insertarPadresDePrueba(String matricula, String claveZona) {
        try (Connection con = ConexionBD.conectar()) {
            if (con != null) {
                String barcoPrueba = "IF NOT EXISTS (SELECT 1 FROM Barco WHERE matricula = 'TEST-PESCA-ZONA') "
                                    + "INSERT INTO Barco (matricula, bandera, nombre, peso, botadura) "
                                    + "VALUES (?, 'Mexicana', 'Barco Zona Test', 2000.00, '2022-01-01')";
                try (PreparedStatement ps1 = con.prepareStatement(barcoPrueba)){
                        //"INSERT IGNORE INTO Barco (matricula, bandera, nombre, peso, botadura) VALUES (?, 'Mexicana', 'Barco Zona Test', 2000.00, '2022-01-01')")) {
                    ps1.setString(1, matricula);
                    ps1.executeUpdate();
                }
                String barcoPescaPrueba = "IF NOT EXISTS (SELECT 1 FROM BarcoPesca WHERE matricula = 'TEST-PESCA-ZONA') "
                                        + "INSERT INTO BarcoPesca (matricula, cantidadToneladas) "
                                        + "VALUES (?, 10.0)";
                try (PreparedStatement ps2 = con.prepareStatement(barcoPescaPrueba)){
                        //"INSERT IGNORE INTO BarcoPesca (matricula, cantidadToneladas) VALUES (?, 10.0)")) {
                    ps2.setString(1, matricula);
                    ps2.executeUpdate();
                }
                String zonaPesqueraPrueba = "IF NOT EXISTS (SELECT 1 FROM ZonaPesquera WHERE claveGeolocalizacion = 'ZONA-GEO-01') "
                                            + "INSERT INTO ZonaPesquera (claveGeolocalizacion, latitud, longitud, radioKm) "
                                            + "VALUES (?, 19.5, -96.1, 5.0)";
                try (PreparedStatement ps3 = con.prepareStatement(zonaPesqueraPrueba)){
                        //"INSERT IGNORE INTO ZonaPesquera (claveGeolocalizacion, latitud, longitud, radioKm) VALUES (?, 19.5, -96.1, 5.0)")) {
                    ps3.setString(1, claveZona);
                    ps3.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al preparar datos padres para BarcoZona: " + e.getMessage());
        }
    }

    private void eliminarDatosPrueba(String matricula, String claveZona) {
        try (Connection con = ConexionBD.conectar()) {
            if (con != null) {
                // Borrar en orden inverso por restricciones de llaves foráneas
                try (PreparedStatement ps1 = con.prepareStatement("DELETE FROM BarcoZona WHERE matricula_FK = ?");
                     PreparedStatement ps2 = con.prepareStatement("DELETE FROM BarcoPesca WHERE matricula = ?");
                     PreparedStatement ps3 = con.prepareStatement("DELETE FROM Barco WHERE matricula = ?");
                     PreparedStatement ps4 = con.prepareStatement("DELETE FROM ZonaPesquera WHERE claveGeolocalizacion = ?")) {
                    ps1.setString(1, matricula);
                    ps1.executeUpdate();
                    ps2.setString(1, matricula);
                    ps2.executeUpdate();
                    ps3.setString(1, matricula);
                    ps3.executeUpdate();
                    ps4.setString(1, claveZona);
                    ps4.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en limpieza de BarcoZona test: " + e.getMessage());
        }
    }

    @Test
    public void testInsertar() {
        boolean resultado = barcoZonaDAO.insertar(barcoZonaPrueba);
        assertTrue("El registro de navegación en zona debería insertarse correctamente", resultado);
    }

    @Test
    public void testListar() {
        barcoZonaDAO.insertar(barcoZonaPrueba);
        List<BarcoZonaPesquera> lista = barcoZonaDAO.Listar();
        assertNotNull("La lista de registros de navegación no debe ser nula", lista);
        assertFalse("La lista debe contener elementos", lista.isEmpty());
    }

    @Test
    public void testBuscarPorIdYActualizar() {
        barcoZonaDAO.insertar(barcoZonaPrueba);

        List<BarcoZonaPesquera> lista = barcoZonaDAO.Listar();
        assertFalse("Debe existir al menos un registro", lista.isEmpty());
        BarcoZonaPesquera registrado = lista.get(lista.size() - 1);

        BarcoZonaPesquera encontrado = barcoZonaDAO.buscarPorId(registrado.getIdNavegacion());
        assertNotNull("El registro encontrado no debe ser nulo", encontrado);
        assertEquals(registrado.getIdNavegacion(), encontrado.getIdNavegacion());
        assertEquals(MATRICULA_TEST, encontrado.getMatricula_FK());

        encontrado.setClaveGeolocalizacion_FK(ZONA_TEST);
        boolean actualizado = barcoZonaDAO.actualizar(encontrado);
        assertTrue("El registro debería actualizarse correctamente", actualizado);
    }

    @Test
    public void testEliminar() {
        barcoZonaDAO.insertar(barcoZonaPrueba);

        List<BarcoZonaPesquera> lista = barcoZonaDAO.Listar();
        assertFalse("Debe haber registros para eliminar", lista.isEmpty());
        BarcoZonaPesquera aEliminar = lista.get(lista.size() - 1);

        boolean eliminado = barcoZonaDAO.eliminar(aEliminar.getIdNavegacion());
        assertTrue("El registro de navegación debería eliminarse correctamente", eliminado);

        BarcoZonaPesquera noEncontrado = barcoZonaDAO.buscarPorId(aEliminar.getIdNavegacion());
        assertNull("El registro eliminado ya no debería existir en la base de datos", noEncontrado);
    }
}