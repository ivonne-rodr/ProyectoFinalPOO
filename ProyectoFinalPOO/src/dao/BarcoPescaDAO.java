/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import clases.Barco;
import clases.BarcoPesca;
import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author jimiv
 */
public class BarcoPescaDAO {
     public boolean insertar(BarcoPesca barco) {
        String sqlBarco = "INSERT INTO Barco(matricula, bandera, nombre, peso, "
                + "botadura) VALUES(?, ?, ?, ?, ?)";
        String sqlPasajero = "INSERT INTO BarcoPesca(matricula, "
                + "cantidadToneladas) VALUES(?, ?)";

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
            try (PreparedStatement pstmt2 = con.prepareStatement(sqlPasajero)) {
                pstmt2.setString(1, barco.getMatricula());
                pstmt2.setDouble(2, barco.getCantidadToneladas());
                pstmt2.executeUpdate();
            }

            con.commit(); 
            return true;

        } catch (SQLException e) {
            System.err.println("Error al insertar barco de pesca: " + e.getMessage());
            return false;
        }
    }
    
    public java.util.List<BarcoPesca> listar() {
    java.util.List<BarcoCarga> lista = new java.util.ArrayList<>();
    String sql = "SELECT b.matricula, b.bandera, b.nombre, b.peso, "
               + "b.botadura, p.cantidadPasajeros, c.cantidadContenedores "
               + "FROM Barco b JOIN BarcoPasajero c ON b.matricula = c.matricula";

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
        System.err.println("Error al listar barcos de carga: " + e.getMessage());
    }

    return lista;
}

    public boolean actualizar(BarcoCarga barco) {
        String sqlBarco = "UPDATE Barco SET bandera = ?, nombre = ?, peso = ?, "
                + "botadura = ? WHERE matricula = ?";
        String sqlPasajero = "UPDATE BarcoPasajero SET cantidadContenedores = ? "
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

            try (PreparedStatement pstmt2 = con.prepareStatement(sqlPasajero)) {
                pstmt2.setInt(1, barco.getCantidadContenedores());
                pstmt2.setString(4, barco.getMatricula());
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
    String sqlPasajero = "DELETE FROM BarcoCarga WHERE matricula = ?";
    String sqlBarco = "DELETE FROM Barco WHERE matricula = ?";

    try (Connection con = ConexionBD.conectar()) {
        con.setAutoCommit(false);

        try (PreparedStatement pstmt1 = con.prepareStatement(sqlPasajero)) {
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
        System.err.println("Error al eliminar barco pasajero: " + e.getMessage());
        return false;
    }
} 

    public Barco buscarPorId(String matricula) {
        String sql = "SELECT b.matricula, b.bandera, b.nombre, b.peso, "
                + "b.botadura, p.cantidadPasajeros, p.numeroPisos, p.tipoViaje"
                + " FROM Barco b JOIN BarcoPasajero p ON b.matricula = p.matricula"
                + "WHERE b.matricula = ?";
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
