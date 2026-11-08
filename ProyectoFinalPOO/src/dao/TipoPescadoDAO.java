/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import clases.Especie;
import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class TipoPescadoDAO {
    public boolean insertar(Especie especie){
        String sql = "INSERT INTO TipoPescado(nombre, matricula_FK) "
                + "VALUES (?, ?)";
        // try-with-resources cierra automáticamente la conexión y el statement al terminar
        try (Connection con = ConexionBD.conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {
            
            pstmt.setString(1, especie.getNombreEspeciePez());
            pstmt.setString(2, especie.getMatricula_FK());
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;
    } catch (SQLException e) {
            System.err.println("Error al insertar tipo de pescado: "
                    + e.getMessage());
            return false;
        }
    }
    public List<Especie> listar() {
        List<Especie> lista = new ArrayList<>();
        String sql = "SELECT * FROM TipoPescado";

        try (Connection con = ConexionBD.conectar();
             java.sql.Statement stmt = con.createStatement();
             java.sql.ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Especie especie = new Especie();
                
                especie.setNombreEspeciePez(rs.getString("nombre"));
                especie.setMatricula_FK(rs.getString
                                        ("matricula_FK"));

                lista.add(especie);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar tipos de peces: " 
                    + e.getMessage());
        }

        return lista;
    }
    // 3. MÉTODO PARA ACTUALIZAR UNA ESPECIE
    public boolean actualizar(Especie especie) {
        String sql = "UPDATE TipoPescado SET nombre = ?, matricula_FK"
                + " = ? WHERE nombre = ?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, especie.getNombreEspeciePez());
            pstmt.setString(2, especie.getMatricula_FK());
            pstmt.setString(3, especie.getNombreEspeciePez()); 
            // El WHERE que identifica ala especie

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar especies: " 
                    + e.getMessage());
            return false;
        }
    }

    // 4. MÉTODO PARA ELIMINAR UNA ESPECIE
    public boolean eliminar(String nombreEspeciePez) {
        String sql = "DELETE FROM TipoPescado WHERE nombre = ?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, nombreEspeciePez);

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar tipo de pez: " + e.getMessage());
            return false;
        }
    }

    // 5. MÉTODO PARA BUSCAR UNA ESPECIE POR SU NOMBRE
    public Especie buscarPorEspecie(String nombreEspeciePez) {
        String sql = "SELECT * FROM TipoPescado WHERE nombre = ?";
        Especie especie = null;

        try (Connection con = ConexionBD.conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, nombreEspeciePez);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    especie = new   Especie();
                    especie.setNombreEspeciePez(rs.getString("nombre"));
                    especie.setMatricula_FK(rs.getString
                                                ("matricula_FK"));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar especie por nombre: " + 
                    e.getMessage());
        }

        return especie; // Retorna null si no existe
    }
}





