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

import clases.Especie;
import conexion.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author akyer
 */

public class EspeciesPecesDAOTest {

    private EspeciesPecesDAO especiesPecesDAO;
    private Especie especiePrueba;
    private final String ZONA_TEST = "ZONA-ESP-01";
    private final String NOMBRE_ESPECIE = "Tiburón Martillo";

    @Before
    public void setUp() {
        especiesPecesDAO = new EspeciesPecesDAO();
        
        eliminarDatosPrueba(NOMBRE_ESPECIE, ZONA_TEST);

        insertarZonaPadre(ZONA_TEST);

        especiePrueba = new Especie();
        especiePrueba.setNombreEspeciePez(NOMBRE_ESPECIE);
        especiePrueba.setClaveGeolocalizacion_FK(ZONA_TEST);
    }

    @After
    public void tearDown() {
        eliminarDatosPrueba(NOMBRE_ESPECIE, ZONA_TEST);
        especiesPecesDAO = null;
        especiePrueba = null;
    }

    private void insertarZonaPadre(String claveZona) {
        try (Connection con = ConexionBD.conectar()) {
            if (con != null) {
                String zonaPesqueraPrueba = "IF NOT EXISTS (SELECT 1 FROM ZonaPesquera WHERE claveGeolocalizacion = 'ZONA-ESP-01') "
                                            + "INSERT INTO ZonaPesquera (claveGeolocalizacion, latitud, longitud, radioKm) "
                                            + "VALUES (?, 18.2, -94.4, 10.0)";
                try (PreparedStatement ps = con.prepareStatement(zonaPesqueraPrueba)){
                        //"INSERT IGNORE INTO ZonaPesquera (claveGeolocalizacion, latitud, longitud, radioKm) VALUES (?, 18.2, -94.4, 10.0)")) {
                    ps.setString(1, claveZona);
                    ps.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al preparar zona padre para EspeciesPeces: " + e.getMessage());
        }
    }

    private void eliminarDatosPrueba(String nombreEspecie, String claveZona) {
        try (Connection con = ConexionBD.conectar()) {
            if (con != null) {
                try (PreparedStatement ps1 = con.prepareStatement("DELETE FROM EspeciesPeces WHERE especie = ?");
                     PreparedStatement ps2 = con.prepareStatement("DELETE FROM ZonaPesquera WHERE claveGeolocalizacion = ?")) {
                    ps1.setString(1, nombreEspecie);
                    ps1.executeUpdate();
                    ps2.setString(1, claveZona);
                    ps2.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en limpieza de EspeciesPeces test: " + e.getMessage());
        }
    }

    @Test
    public void testInsertar() {
        boolean resultado = especiesPecesDAO.insertar(especiePrueba);
        assertTrue("La especie de pez debería insertarse correctamente", resultado);
    }

    @Test
    public void testListar() {
        especiesPecesDAO.insertar(especiePrueba);
        List<Especie> lista = especiesPecesDAO.listar();
        assertNotNull("La lista de especies no debe ser nula", lista);
        assertFalse("La lista debe contener elementos", lista.isEmpty());
    }

    @Test
    public void testBuscarPorEspecieYActualizar() {
        especiesPecesDAO.insertar(especiePrueba);

        Especie encontrada = especiesPecesDAO.buscarPorEspecie(NOMBRE_ESPECIE);
        assertNotNull("La especie encontrada no debe ser nula", encontrada);
        assertEquals(NOMBRE_ESPECIE, encontrada.getNombreEspeciePez());
        assertEquals(ZONA_TEST, encontrada.getClaveGeolocalizacion_FK());

        encontrada.setClaveGeolocalizacion_FK(ZONA_TEST);
        boolean actualizado = especiesPecesDAO.actualizar(encontrada);
        assertTrue("La especie debería actualizarse correctamente", actualizado);
    }

    @Test
    public void testEliminar() {
        especiesPecesDAO.insertar(especiePrueba);

        boolean eliminado = especiesPecesDAO.eliminar(NOMBRE_ESPECIE);
        assertTrue("La especie de pez debería eliminarse correctamente", eliminado);

        Especie noEncontrada = especiesPecesDAO.buscarPorEspecie(NOMBRE_ESPECIE);
        assertNull("La especie eliminada ya no debería existir en la base de datos", noEncontrada);
    }
}