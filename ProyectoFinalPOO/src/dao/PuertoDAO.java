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
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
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
            System.err.println("Error al insertar puerto: " + e.getMessage());
            return false;
        }
    }
    public List<Puerto> listar() {
        List<Puerto> lista = new ArrayList<>();
        String sql = "SELECT * FROM Puerto";

        try (Connection con = ConexionBD.conectar();
            java.sql.Statement stmt = con.createStatement();
            java.sql.ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Puerto puerto = new Puerto();
                
                puerto.setCodigo(rs.getString("codigo"));
                puerto.setPais(rs.getString("pais"));
                puerto.setCantidadBarcos(rs.getInt("cantidadBarcos"));
                puerto.setCiudad(rs.getString("ciudad"));
                puerto.setNombre(rs.getString("nombre"));

                lista.add(puerto);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar puertos: " + e.getMessage());
        }

        return lista;
    }
    // 3. MÉTODO PARA ACTUALIZAR UN PUERTO
    public boolean actualizar(Puerto puerto) {
        String sql = "UPDATE Puerto SET  pais = ?, cantidadBarcos = "
                + "?, ciudad = ?, nombre = ? WHERE codigo = ?";

        try (Connection con = ConexionBD.conectar();
            PreparedStatement pstmt = con.prepareStatement(sql)) {

                
            pstmt.setString(1, puerto.getPais());
            pstmt.setInt(2, puerto.getCantidadBarcos());
            pstmt.setString(3, puerto.getCiudad());
            pstmt.setString(4, puerto.getNombre());
            pstmt.setString(5, puerto.getCodigo()); // El WHERE que identifica al puerto

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar puerto: " + e.getMessage());
            return false;
        }
    }

    // 4. MÉTODO PARA ELIMINAR UN PUERTO
    public boolean eliminar(String codigo) {
        String sql = "DELETE FROM Puerto WHERE codigo = ?";

        try (Connection con = ConexionBD.conectar();
            PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, codigo);

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar puerto: " + e.getMessage());
            return false;
        }
    }

    // 5. MÉTODO PARA BUSCAR UN PUERTO POR SU CÓDIGO
    public Puerto buscarPorCodigo(String codigo) {
        String sql = "SELECT * FROM Puerto WHERE codigo = ?";
        Puerto puerto = null;

        try (Connection con = ConexionBD.conectar();
            PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, codigo);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    puerto = new Puerto();
                    puerto.setPais(rs.getString("pais"));
                    puerto.setCantidadBarcos(rs.getInt("cantidadBarcos"));
                    puerto.setCiudad(rs.getString("ciudad"));
                    puerto.setNombre(rs.getString("nombre"));
                    puerto.setCodigo(rs.getString("codigo"));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar puerto por código: " 
                                + e.getMessage());
        }

        return puerto; // Retorna el puerto encontrado o null si no existe
    }
}
