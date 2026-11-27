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


public class TipoPescadoDAOTest {

    private TipoPescadoDAO tipoPescadoDAO;
    private Especie especiePrueba;
    private final String MATRICULA_TEST = "TEST-PESCADO-01";
    private final String NOMBRE_ESPECIE = "Salmón";

    @Before
    public void setUp() {
        tipoPescadoDAO = new TipoPescadoDAO();
        eliminarDatosPrueba(NOMBRE_ESPECIE, MATRICULA_TEST);
        insertarPadreBarco(MATRICULA_TEST);

        especiePrueba = new Especie();
        especiePrueba.setNombreEspeciePez(NOMBRE_ESPECIE);
        especiePrueba.setMatricula_FK(MATRICULA_TEST);
    }

    @After
    public void tearDown() {
        eliminarDatosPrueba(NOMBRE_ESPECIE, MATRICULA_TEST);
        tipoPescadoDAO = null;
        especiePrueba = null;
    }

    private void insertarPadreBarco(String matricula) {
        try (Connection con = ConexionBD.conectar()) {
            if (con != null) {
                String barcoPrueba = "IF NOT EXISTS (SELECT 1 FROM Barco WHERE matricula = ?) "
                                    + "INSERT INTO Barco (matricula, bandera, nombre, peso, botadura) "
                                    + "VALUES (?, 'Mexicana', 'Barco Tipo Test', 1500.00, '2022-01-01')";
                try (PreparedStatement ps1 = con.prepareStatement(barcoPrueba)){
                        //"INSERT IGNORE INTO Barco (matricula, bandera, nombre, peso, botadura) VALUES (?, 'Mexicana', 'Barco Tipo Test', 1500.00, '2022-01-01')")) {
                    ps1.setString(1, matricula);
                    ps1.setString(2, matricula);
                    ps1.executeUpdate();
                }
                String barcoPescaPrueba = "IF NOT EXISTS (SELECT 1 FROM BarcoPesca WHERE matricula = ?)"
                                        + "INSERT INTO BarcoPesca (matricula, cantidadToneladas)"
                                        + "VALUES (?, 5.0)";
                try (PreparedStatement ps2 = con.prepareStatement(barcoPescaPrueba)){
                        //"INSERT IGNORE INTO BarcoPesca (matricula, cantidadToneladas) VALUES (?, 5.0)")) {
                    ps2.setString(1, matricula);
                    ps2.setString(2, matricula);
                    ps2.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al preparar barco padre para TipoPescado: " + e.getMessage());
        }
    }

    private void eliminarDatosPrueba(String nombreEspecie, String matricula) {
        try (Connection con = ConexionBD.conectar()) {
            if (con != null) {
                try (PreparedStatement ps1 = con.prepareStatement("DELETE FROM TipoPescado WHERE nombre = ?");
                     PreparedStatement ps2 = con.prepareStatement("DELETE FROM BarcoPesca WHERE matricula = ?");
                     PreparedStatement ps3 = con.prepareStatement("DELETE FROM Barco WHERE matricula = ?")) {
                    ps1.setString(1, nombreEspecie);
                    ps1.executeUpdate();
                    ps2.setString(1, matricula);
                    ps2.executeUpdate();
                    ps3.setString(1, matricula);
                    ps3.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en limpieza TipoPescadoDAOTest: " + e.getMessage());
        }
    }

    @Test
    public void testInsertar() {
        boolean resultado = tipoPescadoDAO.insertar(especiePrueba);
        assertTrue("El tipo de pescado debería insertarse correctamente", resultado);
    }

    @Test
    public void testListar() {
        tipoPescadoDAO.insertar(especiePrueba);
        List<Especie> lista = tipoPescadoDAO.listar();
        assertNotNull("La lista no debe ser nula", lista);
        assertFalse("La lista debe contener elementos", lista.isEmpty());
    }

    @Test
    public void testBuscarPorEspecieYActualizar() {
        tipoPescadoDAO.insertar(especiePrueba);

        Especie encontrada = tipoPescadoDAO.buscarPorEspecie(NOMBRE_ESPECIE);
        assertNotNull("La especie encontrada no debe ser nula", encontrada);
        assertEquals(NOMBRE_ESPECIE, encontrada.getNombreEspeciePez());
        assertEquals(MATRICULA_TEST, encontrada.getMatricula_FK());

        encontrada.setMatricula_FK(MATRICULA_TEST);
        boolean actualizado = tipoPescadoDAO.actualizar(encontrada);
        assertTrue("El tipo de pescado debería actualizarse correctamente", actualizado);
    }

    @Test
    public void testEliminar() {
        tipoPescadoDAO.insertar(especiePrueba);

        boolean eliminado = tipoPescadoDAO.eliminar(NOMBRE_ESPECIE);
        assertTrue("El tipo de pescado debería eliminarse correctamente", eliminado);

        Especie noEncontrada = tipoPescadoDAO.buscarPorEspecie(NOMBRE_ESPECIE);
        assertNull("El tipo de pescado eliminado ya no debería existir", noEncontrada);
    }
}