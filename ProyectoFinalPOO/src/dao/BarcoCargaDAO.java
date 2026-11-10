/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import clases.Barco;
import clases.BarcoCarga;
import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author jimiv
 */
public class BarcoCargaDAO {
    
     public boolean insertar(BarcoCarga barco) {
        String sqlBarco = "INSERT INTO Barco(matricula, bandera, nombre, peso,"
                            + " botadura) VALUES(?, ?, ?, ?, ?)";
        String sqlCarga = "INSERT INTO BarcoCarga(matricula, "
                            + "cantidadContenedores) VALUES(?, ?)";

        try (Connection con = ConexionBD.conectar()) {
            con.setAutoCommit(false); // Iniciamos transacción
            try (PreparedStatement pstmt1 = con.prepareStatement(sqlBarco)) {
                pstmt1.setString(1, barco.getMatricula());
                pstmt1.setString(2, barco.getBandera());
                pstmt1.setString(3, barco.getNombre());
                pstmt1.setDouble(4, barco.getPeso());
                pstmt1.setDate(5, new java.sql.Date(barco.getBotadura().getTime()));
                pstmt1.executeUpdate();
            }
            try (PreparedStatement pstmt2 = con.prepareStatement(sqlCarga)) {
                pstmt2.setString(1, barco.getMatricula());
                pstmt2.setInt(2, barco.getCantidadContenedores());
                pstmt2.executeUpdate();
            }

            con.commit(); 
            return true;

        } catch (SQLException e) {
            System.err.println("Error al insertar barco de carga: " 
                                + e.getMessage());
            return false;
        }
    }
    
    public List<BarcoCarga> listar() {
   List<BarcoCarga> lista = new java.util.ArrayList<>();
    String sql = "SELECT b.matricula, b.bandera, b.nombre, b.peso, "
               + "b.botadura, c.cantidadContenedores "
               + "FROM Barco b JOIN BarcoCarga c ON b.matricula = c.matricula";

    try (Connection con = ConexionBD.conectar();
        PreparedStatement pstmt = con.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery()) {

        while (rs.next()) {
            BarcoCarga barco = new BarcoCarga();
            barco.setMatricula(rs.getString("matricula"));
            barco.setBandera(rs.getString("bandera"));
            barco.setNombre(rs.getString("nombre"));
            barco.setPeso(rs.getDouble("peso"));
            barco.setBotadura(rs.getDate("botadura"));
            
            barco.setCantidadContenedores(rs.getInt("cantidadContenedores"));

            lista.add(barco);
        }

    } catch (SQLException e) {
        System.err.println("Error al listar barcos de carga: " 
                            + e.getMessage());
    }

    return lista;
}

    public boolean actualizar(BarcoCarga barco) {
        String sqlBarco = "UPDATE Barco SET bandera = ?, nombre = ?, peso = ?, "
                        + "botadura = ? WHERE matricula = ?";
        String sqlCarga = "UPDATE BarcoCarga SET cantidadContenedores = ? "
                        + "WHERE matricula = ?";

        try (Connection con = ConexionBD.conectar()) {
            con.setAutoCommit(false);

            try (PreparedStatement pstmt1 = con.prepareStatement(sqlBarco)) {
                pstmt1.setString(1, barco.getBandera());
                pstmt1.setString(2, barco.getNombre());
                pstmt1.setDouble(3, barco.getPeso());
                pstmt1.setDate(4, new java.sql.Date(barco.getBotadura().getTime()));
                pstmt1.setString(5, barco.getMatricula());
                pstmt1.executeUpdate();
            }

            try (PreparedStatement pstmt2 = con.prepareStatement(sqlCarga)) {
                pstmt2.setInt(1, barco.getCantidadContenedores());
                pstmt2.setString(2, barco.getMatricula());
                pstmt2.executeUpdate();
            }

            con.commit();
            return true;

        } catch (SQLException e) {
            System.err.println("Error al actualizar barco de carga: " + e.getMessage());
            return false;
        }
    }
    
    
   public boolean eliminar(String matricula) {
    String sqlCarga = "DELETE FROM BarcoCarga WHERE matricula = ?";
    String sqlBarco = "DELETE FROM Barco WHERE matricula = ?";

    try (Connection con = ConexionBD.conectar()) {
        con.setAutoCommit(false);

        try (PreparedStatement pstmt1 = con.prepareStatement(sqlCarga)) {
            pstmt1.setString(1, matricula);
            pstmt1.executeUpdate();
        }

        try (PreparedStatement pstmt2 = con.prepareStatement(sqlBarco)) {
            pstmt2.setString(1, matricula);
            pstmt2.executeUpdate();
        }

        con.commit();
        return true;

    } catch (SQLException e) {
        System.err.println("Error al eliminar barco de carga: " + e.getMessage());
        return false;
    }
} 

    public BarcoCarga buscarPorId(String matricula) {
        String sql = "SELECT b.matricula, b.bandera, b.nombre, b.peso, "
                + "b.botadura, c.cantidadContenedores"
                + " FROM Barco b JOIN BarcoCarga c ON b.matricula = c.matricula"
                + " WHERE b.matricula = ?";
        BarcoCarga barco = null;

        try (Connection con = ConexionBD.conectar(); PreparedStatement pstmt
                                                  = con.prepareStatement(sql)) {

            pstmt.setString(1, matricula);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    barco = new BarcoCarga();
                    barco.setMatricula(rs.getString("matricula"));
                    barco.setBandera(rs.getString("bandera"));
                    barco.setNombre(rs.getString("nombre"));
                    barco.setPeso(rs.getDouble("peso"));
                    barco.setBotadura(rs.getDate("botadura"));

                    barco.setCantidadContenedores(rs.getInt("cantidadContenedores"));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar barco por matricula"
                    + e.getMessage());
        }

        return barco; // Retorna el usuario encontrado o null si no existe
    }
}
