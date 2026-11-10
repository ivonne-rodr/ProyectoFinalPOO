/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;


import clases.BarcoPasajero;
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
public class BarcoPasajeroDAO {

    public boolean insertar(BarcoPasajero barco) {
        String sqlBarco = "INSERT INTO Barco(matricula, bandera, nombre, peso,"
                        + " botadura) VALUES(?, ?, ?, ?, ?)";
        String sqlPasajero = "INSERT INTO BarcoPasajero(matricula,"
                            + " cantidadPasajeros, numeroPisos, tipoViaje)"
                            + " VALUES(?, ?, ?, ?)";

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
                pstmt2.setInt(2, barco.getCantidadPasajeros());
                pstmt2.setInt(3, barco.getNumeroPisos());
                pstmt2.setString(4, barco.getTipoViaje());
                pstmt2.executeUpdate();
            }

            con.commit(); 
            return true;

        } catch (SQLException e) {
            System.err.println("Error al insertar barco pasajero: " 
                                + e.getMessage());
            return false;
        }
    }
    
  
    public List<BarcoPasajero> listar() {
    List<BarcoPasajero> lista = new java.util.ArrayList<>();
    String sql = "SELECT b.matricula, b.bandera, b.nombre, b.peso, "
               + "b.botadura, p.cantidadPasajeros, p.numeroPisos, p.tipoViaje "
               + "FROM Barco b JOIN BarcoPasajero p ON b.matricula "
               + "= p.matricula";

    try (Connection con = ConexionBD.conectar();
        PreparedStatement pstmt = con.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery()) {

        while (rs.next()) {
            BarcoPasajero barco = new BarcoPasajero();
            barco.setMatricula(rs.getString("matricula"));
            barco.setBandera(rs.getString("bandera"));
            barco.setNombre(rs.getString("nombre"));
            barco.setPeso(rs.getDouble("peso"));
            barco.setBotadura(rs.getDate("botadura"));
            
            barco.setCantidadPasajeros(rs.getInt("cantidadPasajeros"));
            barco.setNumeroPisos(rs.getInt("numeroPisos"));
            barco.setTipoViaje(rs.getString("tipoViaje"));

            lista.add(barco);
        }

    } catch (SQLException e) {
        System.err.println("Error al listar barcos pasajeros: " 
                            + e.getMessage());
    }

    return lista;
}

    public boolean actualizar(BarcoPasajero barco) {
        String sqlBarco = "UPDATE Barco SET bandera = ?, nombre = ?, peso = ?,"
                        + " botadura = ? WHERE matricula = ?";
        String sqlPasajero = "UPDATE BarcoPasajero SET cantidadPasajeros = ?,"
                        + " numeroPisos = ?, tipoViaje = ? WHERE matricula = ?";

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
                pstmt2.setInt(1, barco.getCantidadPasajeros());
                pstmt2.setInt(2, barco.getNumeroPisos());
                pstmt2.setString(3, barco.getTipoViaje());
                pstmt2.setString(4, barco.getMatricula());
                pstmt2.executeUpdate();
            }

            con.commit();
            return true;

        } catch (SQLException e) {
            System.err.println("Error al actualizar barco pasajero: " 
                                + e.getMessage());
            return false;
        }
    }
    
 
   public boolean eliminar(String matricula) {
    String sqlPasajero = "DELETE FROM BarcoPasajero WHERE matricula = ?";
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
        System.err.println("Error al eliminar barco pasajero: " 
                            + e.getMessage());
        return false;
    }
} 

    public BarcoPasajero buscarPorId(String matricula) {
        String sql = "SELECT b.matricula, b.bandera, b.nombre, b.peso, "
                    + "b.botadura, p.cantidadPasajeros, "
                    + "p.numeroPisos, p.tipoViaje"
                    + " FROM Barco b JOIN BarcoPasajero p ON b.matricula "
                    + "= p.matricula"
                    + " WHERE b.matricula = ?";
        BarcoPasajero barco = null;

        try (Connection con = ConexionBD.conectar(); PreparedStatement pstmt 
                                                = con.prepareStatement(sql)) {

            pstmt.setString(1, matricula);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    barco = new BarcoPasajero();
                    barco.setMatricula(rs.getString("matricula"));
                    barco.setBandera(rs.getString("bandera"));
                    barco.setNombre(rs.getString("nombre"));
                    barco.setPeso(rs.getDouble("peso"));
                    barco.setBotadura(rs.getDate("botadura"));

                    barco.setCantidadPasajeros(rs.getInt("cantidadPasajeros"));
                    barco.setNumeroPisos(rs.getInt("numeroPisos"));
                    barco.setTipoViaje(rs.getString("tipoViaje"));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar barco por matricula: "
                                + e.getMessage());
        }

        return barco; // Retorna el usuario encontrado o null si no existe
    }
}
