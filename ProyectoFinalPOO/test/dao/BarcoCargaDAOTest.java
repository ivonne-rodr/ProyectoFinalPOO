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



public class BarcoCargaDAOTest {

    private BarcoCargaDAO barcoCargaDAO;
    private BarcoCarga barcoPrueba;
    private final String MATRICULA_TEST = "TEST-CARGA-01";

    @Before
    public void setUp() {
        barcoCargaDAO = new BarcoCargaDAO();
        
        // Limpiar cualquier residuo previo en la base de datos
        eliminarRegistroBD(MATRICULA_TEST);

        // Inicializar objeto de prueba
        barcoPrueba = new BarcoCarga();
        barcoPrueba.setMatricula(MATRICULA_TEST);
        barcoPrueba.setBandera("Panamá");
        barcoPrueba.setNombre("Titan Carga");
        barcoPrueba.setPeso(5000.50);
        barcoPrueba.setBotadura(new Date());
        barcoPrueba.setCantidadContenedores(120);
    }

    @After
    public void tearDown() {
        // Limpiar los datos de prueba de la base de datos al finalizar cada test
        eliminarRegistroBD(MATRICULA_TEST);
        barcoCargaDAO = null;
        barcoPrueba = null;
    }

    private void eliminarRegistroBD(String matricula) {
        try (Connection con = ConexionBD.conectar()) {
            if (con != null) {
                // Borrar primero de la tabla hija y luego de la tabla padre por el orden de la Foreign Key
                try (PreparedStatement ps1 = con.prepareStatement("DELETE FROM BarcoCarga WHERE matricula = ?");
                     PreparedStatement ps2 = con.prepareStatement("DELETE FROM Barco WHERE matricula = ?")) {
                    ps1.setString(1, matricula);
                    ps1.executeUpdate();
                    ps2.setString(1, matricula);
                    ps2.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en limpieza de prueba: " + e.getMessage());
        }
    }

    @Test
    public void testInsertar() {
        boolean resultado = barcoCargaDAO.insertar(barcoPrueba);
        assertTrue("El barco de carga debería insertarse correctamente en ambas tablas", resultado);
    }

    @Test
    public void testListar() {
        barcoCargaDAO.insertar(barcoPrueba);
        List<BarcoCarga> lista = barcoCargaDAO.listar();
        assertNotNull("La lista de barcos de carga no debe ser nula", lista);
        assertFalse("La lista debe contener elementos", lista.isEmpty());
    }

    @Test
    public void testBuscarPorIdYActualizar() {
        barcoCargaDAO.insertar(barcoPrueba);

        // 1. Probar búsqueda por ID (matrícula)
        BarcoCarga encontrado = barcoCargaDAO.buscarPorId(MATRICULA_TEST);
        assertNotNull("El barco de carga encontrado no debe ser nulo", encontrado);
        assertEquals(MATRICULA_TEST, encontrado.getMatricula());
        assertEquals(Integer.valueOf(120), encontrado.getCantidadContenedores());

        // 2. Probar actualización
        encontrado.setNombre("Titan Actualizado");
        encontrado.setCantidadContenedores(250);
        boolean actualizado = barcoCargaDAO.actualizar(encontrado);
        assertTrue("El barco de carga debería actualizarse correctamente", actualizado);

        // 3. Verificar que los cambios se aplicaron
        BarcoCarga modificado = barcoCargaDAO.buscarPorId(MATRICULA_TEST);
        assertEquals("Titan Actualizado", modificado.getNombre());
        assertEquals(Integer.valueOf(250), modificado.getCantidadContenedores());
    }

    @Test
    public void testEliminar() {
        barcoCargaDAO.insertar(barcoPrueba);

        // Probar eliminación (afecta BarcoCarga y Barco en transacción)
        boolean eliminado = barcoCargaDAO.eliminar(MATRICULA_TEST);
        assertTrue("El barco de carga debería eliminarse correctamente", eliminado);

        // Verificar que ya no exista
        BarcoCarga noEncontrado = barcoCargaDAO.buscarPorId(MATRICULA_TEST);
        assertNull("El barco eliminado ya no debería existir en la base de datos", noEncontrado);
    }
}
