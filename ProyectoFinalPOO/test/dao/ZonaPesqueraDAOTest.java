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
import clases.ZonaPesquera;
import conexion.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author akyer
 */

public class ZonaPesqueraDAOTest {

    private ZonaPesqueraDAO zonaPesqueraDAO;
    private ZonaPesquera zonaPrueba;
    private final String CLAVE_TEST = "ZONA-TEST-01";

    @Before
    public void setUp() {
        zonaPesqueraDAO = new ZonaPesqueraDAO();
        eliminarDatosPrueba(CLAVE_TEST);

        ArrayList<Especie> especies = new ArrayList<>();
        Especie esp = new Especie();
        esp.setNombreEspeciePez("Pez León Test");
        esp.setClaveGeolocalizacion_FK(CLAVE_TEST);
        especies.add(esp);

        zonaPrueba = new ZonaPesquera();
        zonaPrueba.setClaveGeolocalizacion(CLAVE_TEST);
        zonaPrueba.setLatitud(19.2);
        zonaPrueba.setLongitud(-96.1);
        zonaPrueba.setRadioKm(15.0);
        zonaPrueba.setEspecies(especies);
    }

    @After
    public void tearDown() {
        eliminarDatosPrueba(CLAVE_TEST);
        zonaPesqueraDAO = null;
        zonaPrueba = null;
    }

    private void eliminarDatosPrueba(String clave) {
        try (Connection con = ConexionBD.conectar()) {
            if (con != null) {
                try (PreparedStatement ps1 = con.prepareStatement("DELETE FROM EspeciesPeces WHERE claveGeolocalizacion_FK = ?");
                     PreparedStatement ps2 = con.prepareStatement("DELETE FROM ZonaPesquera WHERE claveGeolocalizacion = ?")) {
                    ps1.setString(1, clave);
                    ps1.executeUpdate();
                    ps2.setString(1, clave);
                    ps2.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en limpieza ZonaPesqueraDAOTest: " + e.getMessage());
        }
    }

    @Test
    public void testInsertar() {
        boolean resultado = zonaPesqueraDAO.insertar(zonaPrueba);
        assertTrue("La zona pesquera y sus especies deberían insertarse correctamente", resultado);
    }

    @Test
    public void testListar() {
        zonaPesqueraDAO.insertar(zonaPrueba);
        List<ZonaPesquera> lista = zonaPesqueraDAO.zonaPesquera();
        assertNotNull("La lista no debe ser nula", lista);
        assertFalse("La lista debe contener elementos", lista.isEmpty());
    }

    @Test
    public void testBuscarPorClaveYActualizar() {
        zonaPesqueraDAO.insertar(zonaPrueba);

        ZonaPesquera encontrada = zonaPesqueraDAO.buscarPorClave(CLAVE_TEST);
        assertNotNull("La zona encontrada no debe ser nula", encontrada);
        assertEquals(CLAVE_TEST, encontrada.getClaveGeolocalizacion());
        assertEquals(19.2, encontrada.getLatitud(), 0.001);

        encontrada.setRadioKm(25.0);
        boolean actualizado = zonaPesqueraDAO.actualizar(encontrada);
        assertTrue("La zona pesquera debería actualizarse correctamente", actualizado);

        ZonaPesquera modificado = zonaPesqueraDAO.buscarPorClave(CLAVE_TEST);
        assertEquals(25.0, modificado.getRadioKm(), 0.001);
    }

    @Test
    public void testEliminar() {
        zonaPesqueraDAO.insertar(zonaPrueba);

        boolean eliminado = zonaPesqueraDAO.eliminar(CLAVE_TEST);
        assertTrue("La zona pesquera debería eliminarse correctamente", eliminado);

        ZonaPesquera noEncontrada = zonaPesqueraDAO.buscarPorClave(CLAVE_TEST);
        assertNull("La zona eliminada ya no debería existir", noEncontrada);
    }
}