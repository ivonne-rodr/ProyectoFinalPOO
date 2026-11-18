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

import clases.Usuario;
import conexion.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author akyer
 */

public class UsuarioDAOTest {

    private UsuarioDAO usuarioDAO;
    private Usuario usuarioPrueba;
    private final String ID_TEST = "USR-01";
    private final String USERNAME_TEST = "admin_test";

    @Before
    public void setUp() {
        usuarioDAO = new UsuarioDAO();
        eliminarDatosPrueba(ID_TEST);

        usuarioPrueba = new Usuario();
        usuarioPrueba.setIdUsuario(ID_TEST);
        usuarioPrueba.setUsername(USERNAME_TEST);
        usuarioPrueba.setPassword("123456");
        usuarioPrueba.setTipoUsuario("Administrador");
    }

    @After
    public void tearDown() {
        eliminarDatosPrueba(ID_TEST);
        usuarioDAO = null;
        usuarioPrueba = null;
    }

    private void eliminarDatosPrueba(String idUsuario) {
        try (Connection con = ConexionBD.conectar()) {
            if (con != null) {
                try (PreparedStatement ps = con.prepareStatement("DELETE FROM Usuario WHERE idUsuario = ?")) {
                    ps.setString(1, idUsuario);
                    ps.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en limpieza UsuarioDAOTest: " + e.getMessage());
        }
    }

    @Test
    public void testInsertar() {
        boolean resultado = usuarioDAO.insertar(usuarioPrueba);
        assertTrue("El usuario debería insertarse correctamente", resultado);
    }

    @Test
    public void testListar() {
        usuarioDAO.insertar(usuarioPrueba);
        List<Usuario> lista = usuarioDAO.usuario();
        assertNotNull("La lista no debe ser nula", lista);
        assertFalse("La lista debe contener elementos", lista.isEmpty());
    }

    @Test
    public void testBuscarPorIdYActualizar() {
        usuarioDAO.insertar(usuarioPrueba);

        Usuario encontrado = usuarioDAO.buscarPorId(ID_TEST);
        assertNotNull("El usuario encontrado no debe ser nulo", encontrado);
        assertEquals(ID_TEST, encontrado.getIdUsuario());
        assertEquals(USERNAME_TEST, encontrado.getUsername());

        encontrado.setUsername("admin_actualizado");
        encontrado.setTipoUsuario("Operador");
        boolean actualizado = usuarioDAO.actualizar(encontrado);
        assertTrue("El usuario debería actualizarse correctamente", actualizado);

        Usuario modificado = usuarioDAO.buscarPorId(ID_TEST);
        assertEquals("admin_actualizado", modificado.getUsername());
        assertEquals("Operador", modificado.getTipoUsuario());
    }

    @Test
    public void testBuscarPorUsuario() {
        usuarioDAO.insertar(usuarioPrueba);

        Usuario encontrado = usuarioDAO.buscarPorUsuario(USERNAME_TEST);
        assertNotNull("El usuario buscado por nombre no debe ser nulo", encontrado);
        assertEquals(ID_TEST, encontrado.getIdUsuario());
    }

    @Test
    public void testEliminar() {
        usuarioDAO.insertar(usuarioPrueba);

        boolean eliminado = usuarioDAO.eliminar(ID_TEST);
        assertTrue("El usuario debería eliminarse correctamente", eliminado);

        Usuario noEncontrado = usuarioDAO.buscarPorId(ID_TEST);
        assertNull("El usuario eliminado ya no debería existir", noEncontrado);
    }
}