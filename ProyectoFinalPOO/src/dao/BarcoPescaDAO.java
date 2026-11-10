/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import clases.BarcoPesca;
import clases.Especie;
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
public class BarcoPescaDAO {
     public boolean insertar(BarcoPesca barco) {
        String sqlBarco = "INSERT INTO Barco(matricula, bandera, nombre, peso, "
                        + "botadura) VALUES(?, ?, ?, ?, ?)";
        String sqlPesca = "INSERT INTO BarcoPesca(matricula, "
                        + "cantidadToneladas) VALUES(?, ?)";
        String sqlEspecie = "INSERT INTO TipoPescado(nombre, matricula_FK)"
                        + " VALUES(?, ?)";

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
            try (PreparedStatement pstmt2 = con.prepareStatement(sqlPesca)) {
                pstmt2.setString(1, barco.getMatricula());
                pstmt2.setDouble(2, barco.getCantidadToneladas());
                pstmt2.executeUpdate();
            }
            if (barco.getEspecies() != null && !barco.getEspecies().isEmpty()) {
                try (PreparedStatement pstmt3 = con.prepareStatement(sqlEspecie)) {
                    for (Especie especie : barco.getEspecies()) { // Funciona perfectamente si getEspecie regresa List o ArrayList
                        pstmt3.setString(1, especie.getNombreEspeciePez());
                        pstmt3.setString(2, barco.getMatricula());
                        pstmt3.executeUpdate();
                    }
                }
             }

            con.commit(); 
            return true;

        } catch (SQLException e) {
            System.err.println("Error al insertar barco de pesca: "
                                + e.getMessage());
            return false;
        }
    }
    
    public List<BarcoPesca> listar() {
    List<BarcoPesca> lista = new java.util.ArrayList<>();
    String sql = "SELECT b.matricula, b.bandera, b.nombre, b.peso, "
               + "b.botadura, p.cantidadToneladas "
               + "FROM Barco b JOIN BarcoPesca p ON b.matricula = p.matricula";

    try (Connection con = ConexionBD.conectar();
         PreparedStatement pstmt = con.prepareStatement(sql);
         ResultSet rs = pstmt.executeQuery()) {

        while (rs.next()) {
            BarcoPesca barco = new BarcoPesca();
            barco.setMatricula(rs.getString("matricula"));
            barco.setBandera(rs.getString("bandera"));
            barco.setNombre(rs.getString("nombre"));
            barco.setPeso(rs.getDouble("peso"));
            barco.setBotadura(rs.getDate("botadura"));
            
            barco.setCantidadToneladas(rs.getDouble("cantidadToneladas"));

            barco.setEspecies(cargarEspecies(con, barco.getMatricula()));
            lista.add(barco);
        }

    } catch (SQLException e) {
        System.err.println("Error al listar barcos de pesca: " 
                            + e.getMessage());
    }

    return lista;
}

    public boolean actualizar(BarcoPesca barco) {
        String sqlBarco = "UPDATE Barco SET bandera = ?, nombre = ?, peso = ?, "
                + "botadura = ? WHERE matricula = ?";
        String sqlPasajero = "UPDATE BarcoPesca SET cantidadToneladas = ? "
                + "WHERE matricula = ?";
        String sqlDeleteEspecies = "DELETE FROM TipoPescado "
                                    + "WHERE matricula_FK = ?";
        String sqlInsertEspecie = "INSERT INTO TipoPescado(nombre, matricula_FK)"
                                + " VALUES(?, ?)";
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
                pstmt2.setDouble(1, barco.getCantidadToneladas());
                pstmt2.setString(2, barco.getMatricula());
                pstmt2.executeUpdate();
            }
            try (PreparedStatement pstmtDel = con.prepareStatement(sqlDeleteEspecies)) {
                pstmtDel.setString(1, barco.getMatricula());
                pstmtDel.executeUpdate();
            }

            if (barco.getEspecies() != null && !barco.getEspecies().isEmpty()) {
                try (PreparedStatement pstmtIns = con.prepareStatement(sqlInsertEspecie)) {
                    for (Especie especie : barco.getEspecies()) {
                        pstmtIns.setString(1, especie.getNombreEspeciePez());
                        pstmtIns.setString(2, barco.getMatricula());
                        pstmtIns.executeUpdate();
                    }
                }
            }
            con.commit();
            return true;

        } catch (SQLException e) {
            System.err.println("Error al actualizar barco de pesca: " 
                                + e.getMessage());
            return false;
        }
    }
    
    
   public boolean eliminar(String matricula) {
    String sqlEspecies = "DELETE FROM TipoPescado WHERE matricula_FK = ?";
    String sqlPesca = "DELETE FROM BarcoPesca WHERE matricula = ?";
    String sqlBarco = "DELETE FROM Barco WHERE matricula = ?";

    try (Connection con = ConexionBD.conectar()) {
        con.setAutoCommit(false);

        try (PreparedStatement pstmt0 = con.prepareStatement(sqlEspecies)) {
                pstmt0.setString(1, matricula);
                pstmt0.executeUpdate();
        }
        try (PreparedStatement pstmt1 = con.prepareStatement(sqlPesca)) {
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
        System.err.println("Error al eliminar barco de pesca: " 
                            + e.getMessage());
        return false;
    }
} 

    public BarcoPesca buscarPorId(String matricula) {
        String sql = "SELECT b.matricula, b.bandera, b.nombre, b.peso, "
                + "b.botadura, p.cantidadToneladas"
                + " FROM Barco b JOIN BarcoPesca p ON b.matricula = p.matricula"
                + " WHERE b.matricula = ?";
        BarcoPesca barco = null;

        try (Connection con = ConexionBD.conectar(); PreparedStatement pstmt
                = con.prepareStatement(sql)) {

            pstmt.setString(1, matricula);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    barco = new BarcoPesca();
                    barco.setMatricula(rs.getString("matricula"));
                    barco.setBandera(rs.getString("bandera"));
                    barco.setNombre(rs.getString("nombre"));
                    barco.setPeso(rs.getDouble("peso"));
                    barco.setBotadura(rs.getDate("botadura"));

                    barco.setCantidadToneladas(rs.getDouble("cantidadToneladas"));
                
                    barco.setEspecies(cargarEspecies(con, matricula));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar barco por matricula"
                    + e.getMessage());
        }

        return barco; // Retorna el usuario encontrado o null si no existe
    }
    public List<Especie> cargarEspecies(Connection con, String matricula) throws SQLException {
        List<Especie> especiesLista = new ArrayList<>();
        String sql = "SELECT nombre FROM TipoPescado WHERE matricula_FK = ?";

        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, matricula);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Especie especie = new Especie();
                    especie.setNombreEspeciePez(rs.getString("nombre"));
                    especie.setMatricula_FK(matricula);
                    especiesLista.add(especie);
                }
            }
        }
        return especiesLista;
    }
}
