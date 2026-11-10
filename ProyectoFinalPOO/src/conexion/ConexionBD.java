/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author jimiv
 */

public class ConexionBD {

    // Método estático para obtener la conexión en cualquier parte de tu proyecto
    public static Connection conectar() {
        String url = "jdbc:sqlserver://localhost:1436;"
                + "databaseName=SistemaPortuarioPOO;encrypt=true;"
                + "trustServerCertificate=true;";
        String usuario = "sa";
        String password = "PasswordFEI2026!";

        try {
            Connection conexion = DriverManager.getConnection(url, usuario,
                                                                password);
            System.out.println("¡Conexión exitosa a SQL Server en Docker!");
            return conexion; // Retornamos la conexión activa
        } catch (SQLException e) {
            System.err.println("Error de conexión: " + e.getMessage());
            return null;
        }
    }
}
