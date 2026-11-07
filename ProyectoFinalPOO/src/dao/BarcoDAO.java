/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import clases.Barco;
import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author jimiv
 */
public class BarcoDAO {
      public boolean insertar(Barco barco){
        String sql = "INSERT INTO Barco(matricula, bandera, nombre, peso, "
                + "botadura)VALUES(?, ?, ?, ?, ?)";
        // try-with-resources cierra automáticamente la conexión y el statement al terminar
        try (Connection con = ConexionBD.conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {
            
            pstmt.setString(1, barco.getMatricula());
            pstmt.setString(2, barco.getBandera());
            pstmt.setString(3, barco.getNombre());
            pstmt.setDouble(4, barco.getPeso());
            pstmt.setDate(5, new java.sql.Date(barco.getBotadura().getTime()));

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;
    } catch (SQLException e) {
            System.err.println("Error al insertar usuario: " + e.getMessage());
            return false;
        }
    }

    // 3. MÉTODO PARA ACTUALIZAR UN BARCO
    public boolean actualizar(Barco barco) {
        String sql = "UPDATE Barco SET bandera = ?, nombre = ?, peso = ?,"
                + "botadura = ? WHERE idUsuario = ?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, barco.getBandera());
            pstmt.setString(2, barco.getNombre());
            pstmt.setDouble(3, barco.getPeso());
            pstmt.setDate(4, new java.sql.Date(barco.getBotadura().getTime())); // El WHERE que identifica al usuario

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar Barco: " + e.getMessage());
            return false;
        }
    }

    // 4. MÉTODO PARA ELIMINAR UN BARCO
    public boolean eliminar(String matricula) {
        String sql = "DELETE FROM Barco WHERE matricula = ?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, matricula);

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar Barco: " + e.getMessage());
            return false;
        }
    }

    
}
