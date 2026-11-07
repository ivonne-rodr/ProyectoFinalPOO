/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import clases.Puerto;
import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
/**
 *
 * @author jimiv
 */
public class PuertoDAO {
    public boolean insertar(Puerto puerto){
        String sql = "INSERT INTO puerto(codigo, pais, cantidadBarcos, ciudad, "
                + "nombre)VALUES(?, ?, ?, ?, ?)";
        // try-with-resources cierra automáticamente la conexión y el statement al terminar
        try (Connection con = ConexionBD.conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {
            
            pstmt.setString(1, puerto.getCodigo());
            pstmt.setString(2, puerto.getPais());
            pstmt.setInt(3, puerto.getCantidadBarcos());
            pstmt.setString(4, puerto.getCiudad());
            pstmt.setString(5, puerto.getNombre());            
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;
    } catch (SQLException e) {
            System.err.println("Error al insertar barco: " + e.getMessage());
            return false;
        }
    }
    public java.util.List<Puerto> puertos() {
        java.util.List<Puerto> lista = new java.util.ArrayList<>();
        String sql = "SELECT * FROM Puerto";

        try (Connection con = ConexionBD.conectar();
             java.sql.Statement stmt = con.createStatement();
             java.sql.ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Puerto puerto = new Puerto();
                // Asegúrate de que los nombres entre comillas coincidan exactamente con tus columnas en SQL Server
                puerto.setPais(rs.getString("pais"));
                puerto.setCantidadBarcos(rs.getInt("cantidadBarcos"));
                puerto.setCiudad("ciudad");
                puerto.setNombre("nombre");

                lista.add(puerto);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar barcos: " + e.getMessage());
        }

        return lista;
    }
}
