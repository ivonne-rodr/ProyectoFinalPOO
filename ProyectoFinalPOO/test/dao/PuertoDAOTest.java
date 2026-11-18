/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package dao;

/**
 *
 * @author akyer
 */

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertEquals;

import clases.Puerto;
import conexion.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class PuertoDAOTest {

    private PuertoDAO puertoDAO;
    private Puerto puertoPrueba;
    private final String CODIGO_TEST = "PORT-UNIT-01";

    @Before
    public void setUp() {
        puertoDAO = new PuertoDAO();
        eliminarRegistroBD(CODIGO_TEST);

        puertoPrueba = new Puerto();
        puertoPrueba.setCodigo(CODIGO_TEST);
        puertoPrueba.setPais("México");
        puertoPrueba.setCiudad("Veracruz");
        puertoPrueba.setNombre("Puerto Principal Test");
        puertoPrueba.setCantidadBarcos(5);
    }

    @After
    public void tearDown() {
        eliminarRegistroBD(CODIGO_TEST);
        puertoDAO = null;
        puertoPrueba = null;
    }

    private void eliminarRegistroBD(String codigo) {
        try (Connection con = ConexionBD.conectar()) {
            if (con != null) {
                try (PreparedStatement ps = con.prepareStatement("DELETE FROM Puerto WHERE codigo = ?")) {
                    ps.setString(1, codigo);
                    ps.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en limpieza PuertoDAOTest: " + e.getMessage());
        }
    }

    @Test
    public void testInsertar() {
        boolean resultado = puertoDAO.insertar(puertoPrueba);
        assertTrue("El puerto debería insertarse correctamente", resultado);
    }

    @Test
    public void testListar() {
        puertoDAO.insertar(puertoPrueba);
        List<Puerto> lista = puertoDAO.listar();
        assertNotNull("La lista no debe ser nula", lista);
        assertFalse("La lista debe contener elementos", lista.isEmpty());
    }

    @Test
    public void testBuscarPorCodigoYActualizar() {
        puertoDAO.insertar(puertoPrueba);

        Puerto encontrado = puertoDAO.buscarPorCodigo(CODIGO_TEST);
        assertNotNull("El puerto encontrado no debe ser nulo", encontrado);
        assertEquals(CODIGO_TEST, encontrado.getCodigo());
        assertEquals(Integer.valueOf(5), encontrado.getCantidadBarcos());

        encontrado.setNombre("Puerto Actualizado");
        encontrado.setCantidadBarcos(8);
        boolean actualizado = puertoDAO.actualizar(encontrado);
        assertTrue("El puerto debería actualizarse correctamente", actualizado);

        Puerto modificado = puertoDAO.buscarPorCodigo(CODIGO_TEST);
        assertEquals("Puerto Actualizado", modificado.getNombre());
        assertEquals(Integer.valueOf(8), modificado.getCantidadBarcos());
    }

    @Test
    public void testEliminar() {
        puertoDAO.insertar(puertoPrueba);

        boolean eliminado = puertoDAO.eliminar(CODIGO_TEST);
        assertTrue("El puerto debería eliminarse correctamente", eliminado);

        Puerto noEncontrado = puertoDAO.buscarPorCodigo(CODIGO_TEST);
        assertNull("El puerto eliminado ya no debería existir", noEncontrado);
    }
}
