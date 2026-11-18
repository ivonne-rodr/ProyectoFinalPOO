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

import clases.BarcoPesca;
import clases.Especie;
import conexion.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author akyer
 */

public class BarcoPescaDAOTest {

    private BarcoPescaDAO barcoPescaDAO;
    private BarcoPesca barcoPrueba;
    private final String MATRICULA_TEST = "TEST-PESCA-01";

    @Before
    public void setUp() {
        barcoPescaDAO = new BarcoPescaDAO();
        
        eliminarRegistroBD(MATRICULA_TEST);

        List<Especie> especies = new ArrayList<>();
        Especie esp1 = new Especie();
        esp1.setNombreEspeciePez("Atún Aleta Amarilla");
        esp1.setMatricula_FK(MATRICULA_TEST);
        especies.add(esp1);

        barcoPrueba = new BarcoPesca();
        barcoPrueba.setMatricula(MATRICULA_TEST);
        barcoPrueba.setBandera("Chilena");
        barcoPrueba.setNombre("Pescador Test");
        barcoPrueba.setPeso(4000.00);
        barcoPrueba.setBotadura(new Date());
        barcoPrueba.setCantidadToneladas(15.50);
        barcoPrueba.setEspecies(especies);
    }

    @After
    public void tearDown() {
        eliminarRegistroBD(MATRICULA_TEST);
        barcoPescaDAO = null;
        barcoPrueba = null;
    }

    private void eliminarRegistroBD(String matricula) {
        try (Connection con = ConexionBD.conectar()) {
            if (con != null) {
                try (PreparedStatement ps1 = con.prepareStatement("DELETE FROM TipoPescado WHERE matricula_FK = ?");
                     PreparedStatement ps2 = con.prepareStatement("DELETE FROM BarcoPesca WHERE matricula = ?");
                     PreparedStatement ps3 = con.prepareStatement("DELETE FROM Barco WHERE matricula = ?")) {
                    ps1.setString(1, matricula);
                    ps1.executeUpdate();
                    ps2.setString(1, matricula);
                    ps2.executeUpdate();
                    ps3.setString(1, matricula);
                    ps3.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en limpieza de prueba BarcoPesca: " + e.getMessage());
        }
    }

    @Test
    public void testInsertar() {
        boolean resultado = barcoPescaDAO.insertar(barcoPrueba);
        assertTrue("El barco de pesca y sus especies deberían insertarse correctamente", resultado);
    }

    @Test
    public void testListar() {
        barcoPescaDAO.insertar(barcoPrueba);
        List<BarcoPesca> lista = barcoPescaDAO.listar();
        assertNotNull("La lista de barcos de pesca no debe ser nula", lista);
        assertFalse("La lista debe contener elementos", lista.isEmpty());
    }

    @Test
    public void testBuscarPorIdYActualizar() {
        barcoPescaDAO.insertar(barcoPrueba);

        BarcoPesca encontrado = barcoPescaDAO.buscarPorId(MATRICULA_TEST);
        assertNotNull("El barco de pesca encontrado no debe ser nulo", encontrado);
        assertEquals(MATRICULA_TEST, encontrado.getMatricula());
        
        // cast o formato seguro para evitar ambigüedades con double/float en JUnit
        assertEquals(15.50, encontrado.getCantidadToneladas(), 0.001);
        assertFalse("Debe incluir las especies de peces cargadas", encontrado.getEspecies().isEmpty());

        encontrado.setNombre("Pescador Actualizado");
        encontrado.setCantidadToneladas(22.00);
        
        boolean actualizado = barcoPescaDAO.actualizar(encontrado);
        assertTrue("El barco de pesca debería actualizarse correctamente", actualizado);

        BarcoPesca modificado = barcoPescaDAO.buscarPorId(MATRICULA_TEST);
        assertEquals("Pescador Actualizado", modificado.getNombre());
        assertEquals(22.00, modificado.getCantidadToneladas(), 0.001);
    }

    @Test
    public void testEliminar() {
        barcoPescaDAO.insertar(barcoPrueba);

        // Probar eliminación en cascada lógica (TipoPescado -> BarcoPesca -> Barco)
        boolean eliminado = barcoPescaDAO.eliminar(MATRICULA_TEST);
        assertTrue("El barco de pesca debería eliminarse correctamente", eliminado);

        BarcoPesca noEncontrado = barcoPescaDAO.buscarPorId(MATRICULA_TEST);
        assertNull("El barco eliminado ya no debería existir en la base de datos", noEncontrado);
    }
}