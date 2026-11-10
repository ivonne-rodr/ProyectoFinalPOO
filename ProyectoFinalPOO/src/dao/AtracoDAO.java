/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import clases.Atraco;
import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author jimiv
 */
public class AtracoDAO {
    public boolean insertar(Atraco atraco){
        String sql = "INSERT INTO Atraco( fecha, matricula_FK, "
                    + "codigo_FK )VALUES(?, ?, ?)";
        // try-with-resources cierra automáticamente la conexión y el statement al terminar
        try (Connection con = ConexionBD.conectar();
            PreparedStatement pstmt = con.prepareStatement(sql)) {
            
            pstmt.setDate(1, new java.sql.Date(atraco.getFecha().getTime()));
            pstmt.setString(2, atraco.getMatricula_FK());
            pstmt.setString(3, atraco.getCodigo_FK());
                       
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar atraco: " + e.getMessage());
            return false;
        }
    }
    public List<Atraco> listar() {
        List<Atraco> lista = new ArrayList<>();
        String sql = "SELECT * FROM Atraco";

        try (Connection con = ConexionBD.conectar();
            java.sql.Statement stmt = con.createStatement();
            java.sql.ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Atraco atraco = new Atraco();

                atraco.setIdAtraco(rs.getInt("idAtraco"));
                atraco.setFecha(rs.getDate("fecha")); 
                atraco.setMatricula_FK(rs.getString("matricula_FK"));
                atraco.setCodigo_FK(rs.getString("codigo_FK"));
                
                lista.add(atraco);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar atracos: " + e.getMessage());
        }

        return lista;
    }
    
    // 3. MÉTODO PARA ACTUALIZAR UN ATRACO
    public boolean actualizar(Atraco atraco) {
        String sql = "UPDATE Atraco SET fecha = ?, matricula_FK = ?, "
                    + "codigo_FK = ? WHERE idAtraco = ?";

        try (Connection con = ConexionBD.conectar();
            PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setDate(1, new java.sql.Date(atraco.getFecha().getTime()));
            pstmt.setString(2, atraco.getMatricula_FK());
            pstmt.setString(3, atraco.getCodigo_FK());
            pstmt.setInt(4, atraco.getIdAtraco()); // El WHERE que identifica al puerto

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar atraco: " + e.getMessage());
            return false;
        }
    }

    // 4. MÉTODO PARA ELIMINAR UN ATRACO
    public boolean eliminar(Integer idAtraco) {
        String sql = "DELETE FROM Atraco WHERE idAtraco = ?";

        try (Connection con = ConexionBD.conectar();
            PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, idAtraco);

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar atraco: " + e.getMessage());
            return false;
        }
    }

    // 5. MÉTODO PARA BUSCAR UN ATRACO POR SU ID
    public Atraco buscarPorId(Integer idAtraco) {
        String sql = "SELECT * FROM Atraco WHERE idAtraco = ?";
        Atraco atraco = null;

        try (Connection con = ConexionBD.conectar();
            PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, idAtraco);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    atraco = new Atraco();
                    
                    atraco.setIdAtraco(rs.getInt("idAtraco"));
                    atraco.setFecha(rs.getDate("fecha")); 
                    atraco.setMatricula_FK(rs.getString("matricula_FK"));
                    atraco.setCodigo_FK(rs.getString("codigo_FK"));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar atraco por ID: " 
                                + e.getMessage());
        }

        return atraco; // Retorna el atraco encontrado o null si no existe
    }
}
