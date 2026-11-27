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

import clases.Transaccion;
import conexion.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.sql.Date;
import java.util.List;

/**
 *
 * @author akyer
 */

public class TransaccionDAOTest {

    private TransaccionDAO transaccionDAO;
    private Transaccion transaccionPrueba;
    private final String CLAVE_TEST = "TRANS-01";
    private final String MATRICULA_TEST = "TEST-BARCO-TRANS";
    private final String PUERTO_TEST = "PORT-TRANS-01";
    private int idAtracoGenerado;

    @Before
    public void setUp() {
        transaccionDAO = new TransaccionDAO();
        eliminarDatosPrueba(CLAVE_TEST);
        
        // Se insertan los registros padres requeridos por las llaves foráneas de Atraco y Transacción
        idAtracoGenerado = insertarPadresDePrueba(MATRICULA_TEST, PUERTO_TEST);

        transaccionPrueba = new Transaccion();
        transaccionPrueba.setClaveTransaccion(CLAVE_TEST);
        transaccionPrueba.setTipoTransaccion("Carga");
        transaccionPrueba.setFecha(LocalDateTime.now());
        transaccionPrueba.setCantidadElementosCarga(10.5f);
        transaccionPrueba.setCantidadElementosDescarga(0.0f);
        transaccionPrueba.setIdAtraco_FK(idAtracoGenerado);
    }

    @After
    public void tearDown() {
        eliminarDatosPrueba(CLAVE_TEST);
        transaccionDAO = null;
        transaccionPrueba = null;
    }

    private int insertarPadresDePrueba(String matricula, String codigoPuerto) {
        int idAtraco = -1;
        try (Connection con = ConexionBD.conectar()) {
            if (con != null) {
                String puertoPrueba = "IF NOT EXISTS (SELECT 1 FROM Puerto WHERE codigo = ?) "
                                    + "INSERT INTO Puerto (codigo, pais, cantidadBarcos, ciudad, nombre) "
                                    + "VALUES (?, 'Mexico', 1, 'Veracruz', 'Puerto Test')";
                try (PreparedStatement ps1 = con.prepareStatement(puertoPrueba)){
                        //"INSERT IGNORE INTO Puerto (codigo, pais, cantidadBarcos, ciudad, nombre) VALUES (?, 'Mexico', 1, 'Veracruz', 'Puerto Test')")) {
                    ps1.setString(1, codigoPuerto);
                    ps1.setString(2, codigoPuerto);
                    ps1.executeUpdate();
                }
                String barcoPrueba = "IF NOT EXISTS (SELECT 1 FROM Barco WHERE matricula = ?) "
                                    + "INSERT INTO Barco (matricula, bandera, nombre, peso, botadura) "
                                    + "VALUES (?, 'Mexicana', 'Barco Test', 1500.00, '2023-01-01')";
                try (PreparedStatement ps2 = con.prepareStatement(barcoPrueba)){
                        //"INSERT IGNORE INTO Barco (matricula, bandera, nombre, peso, botadura) VALUES (?, 'Mexicana', 'Barco Test', 1500.00, '2023-01-01')")) {
                    ps2.setString(1, matricula);
                    ps2.setString(2, matricula);
                    ps2.executeUpdate();
                }
                String atracoPrueba ="INSERT INTO Atraco (fecha, matricula_FK, codigo_FK) "
                                    + "VALUES ('2023-01-01', ?, ?)";
                try (PreparedStatement ps3 = con.prepareStatement(atracoPrueba, PreparedStatement.RETURN_GENERATED_KEYS)){
                        //"INSERT INTO Atraco (fecha, matricula_FK, codigo_FK) VALUES ('2023-01-01', ?, ?)", PreparedStatement.RETURN_GENERATED_KEYS)) {
                    ps3.setString(1, matricula);
                    ps3.setString(2, codigoPuerto);
                    ps3.executeUpdate();
                    try (var rs = ps3.getGeneratedKeys()) {
                        if (rs.next()) {
                            idAtraco = rs.getInt(1);
                        }
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al preparar datos padres para Transaccion: " + e.getMessage());
        }
        return idAtraco;
    }

    private void eliminarDatosPrueba(String claveTransaccion) {
        try (Connection con = ConexionBD.conectar()) {
            if (con != null) {
                try (PreparedStatement ps1 = con.prepareStatement("DELETE FROM Transaccion WHERE claveTransaccion = ?");
                     PreparedStatement ps2 = con.prepareStatement("DELETE FROM Atraco WHERE idAtraco = ?");
                     PreparedStatement ps3 = con.prepareStatement("DELETE FROM Barco WHERE matricula = ?");
                     PreparedStatement ps4 = con.prepareStatement("DELETE FROM Puerto WHERE codigo = ?")) {
                    ps1.setString(1, claveTransaccion);
                    ps1.executeUpdate();
                    ps2.setInt(1, idAtracoGenerado);
                    ps2.executeUpdate();
                    ps3.setString(1, MATRICULA_TEST);
                    ps3.executeUpdate();
                    ps4.setString(1, PUERTO_TEST);
                    ps4.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en limpieza TransaccionDAOTest: " + e.getMessage());
        }
    }

    @Test
    public void testInsertar() {
        boolean resultado = transaccionDAO.insertar(transaccionPrueba);
        assertTrue("La transacción debería insertarse correctamente", resultado);
    }

    @Test
    public void testListar() {
        transaccionDAO.insertar(transaccionPrueba);
        List<Transaccion> lista = transaccionDAO.Listar();
        assertNotNull("La lista no debe ser nula", lista);
        assertFalse("La lista debe contener elementos", lista.isEmpty());
    }

    @Test
    public void testBuscarPorClaveYActualizar() {
        transaccionDAO.insertar(transaccionPrueba);

        Transaccion encontrada = transaccionDAO.buscarPorClave(CLAVE_TEST);
        assertNotNull("La transacción encontrada no debe ser nula", encontrada);
        assertEquals(CLAVE_TEST, encontrada.getClaveTransaccion());
        assertEquals(10.5f, encontrada.getCantidadElementosCarga(), 0.001);

        encontrada.setTipoTransaccion("Descarga");
        encontrada.setCantidadElementosDescarga(15.0f);
        boolean actualizado = transaccionDAO.actualizar(encontrada);
        assertTrue("La transacción debería actualizarse correctamente", actualizado);

        Transaccion modificado = transaccionDAO.buscarPorClave(CLAVE_TEST);
        assertEquals("Descarga", modificado.getTipoTransaccion());
        assertEquals(15.0f, modificado.getCantidadElementosDescarga(), 0.001);
    }

    @Test
    public void testBuscarPorIdAtraco() {
        transaccionDAO.insertar(transaccionPrueba);

        Transaccion porAtraco = transaccionDAO.buscarPorIdAtraco(idAtracoGenerado);
        assertNotNull("La transacción buscada por id de atraco no debe ser nula", porAtraco);
        assertEquals(CLAVE_TEST, porAtraco.getClaveTransaccion());
    }

    @Test
    public void testEliminar() {
        transaccionDAO.insertar(transaccionPrueba);

        boolean eliminado = transaccionDAO.eliminar(CLAVE_TEST);
        assertTrue("La transacción debería eliminarse correctamente", eliminado);

        Transaccion noEncontrada = transaccionDAO.buscarPorClave(CLAVE_TEST);
        assertNull("La transacción eliminada ya no debería existir", noEncontrada);
    }
}