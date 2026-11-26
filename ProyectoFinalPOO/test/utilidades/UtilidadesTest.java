/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package utilidades;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Scanner;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/**
 *
 * @author personal
 */
public class UtilidadesTest {

    @Before
    public void setUp() {
        Utilidades.sdf = new SimpleDateFormat("dd/MM/yyyy");
        Utilidades.sdf.setLenient(false);
        Utilidades.leer = null;
    }

    @After
    public void tearDown() {
        Utilidades.leer = null;
    }

    private Scanner sc(String texto) {
        return new Scanner(new ByteArrayInputStream(texto.getBytes(StandardCharsets.UTF_8)), "UTF-8");
    }

    @Test
    public void testValidaicionIntTry() {
        assertEquals(Integer.valueOf(15), Utilidades.validaicionIntTry(sc("abc\n-3\n15\n")));
        assertNull(Utilidades.validaicionIntTry(sc("-1\n")));
    }

    @Test
    public void testValidacionDoubleTry() {
        assertEquals(Double.valueOf(12.5), Utilidades.validacionDoubleTry(sc("x\n-2.0\n12.5\n")));
        assertNull(Utilidades.validacionDoubleTry(sc("-1\n")));
    }

    @Test
    public void testLeerIntegerDoubleFloat() {
        assertEquals(Integer.valueOf(-1), Utilidades.leerInteger(sc("\n")));
        assertEquals(Integer.valueOf(8), Utilidades.leerInteger(sc("abc\n8\n")));
        assertNull(Utilidades.leerInteger(sc("<salir>\n")));

        assertEquals(Double.valueOf(-1.0), Utilidades.leerDouble(sc("  \n")));
        assertEquals(Double.valueOf(4.5), Utilidades.leerDouble(sc("4.5\n")));
        assertNull(Utilidades.leerDouble(sc("<salir>\n")));

        assertEquals(Float.valueOf(-1.0f), Utilidades.leerFloat(sc("\n")));
        assertEquals(Float.valueOf(2.25f), Utilidades.leerFloat(sc("2.25\n")));
        assertNull(Utilidades.leerFloat(sc("<salir>\n")));
    }

    @Test
    public void testSalirYSalirNumero() {
        assertTrue(Utilidades.salir("<salir>"));
        assertTrue(Utilidades.salir("  <SALIR> "));
        assertFalse(Utilidades.salir("hola"));
        assertFalse(Utilidades.salir(null));

        assertTrue(Utilidades.salirNumero(-1));
        assertTrue(Utilidades.salirNumero(-1.0));
        assertFalse(Utilidades.salirNumero(5));
        assertFalse(Utilidades.salirNumero(null));
    }

    @Test
    public void testAbortarYEditar() {
        assertTrue(Utilidades.abortarFuncion(sc("otra\nsi\n")));
        assertFalse(Utilidades.abortarFuncion(sc("no\n")));

        Utilidades.leer = sc("si\n");
        assertTrue(Utilidades.editarDatos());

        Utilidades.leer = sc("no\n");
        assertFalse(Utilidades.editarDatos());

        Utilidades.leer = sc("<salir>\n");
        assertFalse(Utilidades.editarDatos());
    }

    @Test
    public void testFechasYContrasena() {
        Utilidades.leer = sc("\n31/02/2026\n24/11/2026\n");
        Date fecha = Utilidades.verificarConvertirFecha();
        assertNotNull(fecha);
        assertEquals("24/11/2026", Utilidades.sdf.format(fecha));

        Utilidades.leer = sc("<salir>\n");
        assertNull(Utilidades.verificarConvertirFecha());

        Utilidades.leer = sc("mal\n2026-11-24 10:45\n");
        LocalDateTime dt = Utilidades.validarConvertirfechaHora();
        assertEquals(LocalDateTime.of(2026, 11, 24, 10, 45), dt);

        assertEquals("Pass1234", Utilidades.largoContrasena("Pass1234"));
        Utilidades.leer = sc("corta\nClave123\n");
        assertEquals("Clave123", Utilidades.largoContrasena("123"));
        Utilidades.leer = sc("<salir>\n");
        assertNull(Utilidades.largoContrasena("12"));
    }

    @Test
    public void testLatitudLongitud() {
        assertEquals(Double.valueOf(19.5438), Utilidades.validacionDoubleLatitudLongitud(sc("abc\n19.5438\n")));
    }
}