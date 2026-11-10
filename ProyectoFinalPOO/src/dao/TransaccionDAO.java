/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import clases.Transaccion;
import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.Timestamp;

/**
 *
 * @author jimiv
 */
public class TransaccionDAO {
    
    
    public boolean insertar(Transaccion transaccion){
        String sql = "INSERT INTO Transaccion(claveTransaccion, "
                    + "tipoTransaccion, fechaTransaccion, "
                    + "cantidadElementosCarga, cantidadElementosDescarga, "
                    + "idAtraco_FK) VALUES (?, ?, ?, ?, ?, ?)";
        // try-with-resources cierra automáticamente la conexión y el statement al terminar
        try (Connection con = ConexionBD.conectar();
            PreparedStatement pstmt = con.prepareStatement(sql)) {
            
            pstmt.setString(1, transaccion.getClaveTransaccion());
            pstmt.setString(2, transaccion.getTipoTransaccion());
            
            if (transaccion.getFecha() != null) {
                pstmt.setTimestamp(3, Timestamp.valueOf(transaccion.getFecha()));
            } else {
                pstmt.setNull(3, java.sql.Types.TIMESTAMP); // Si viene nulo, usa el DEFAULT GETDATE() de la BD si aplica
            }        
            
            pstmt.setFloat(4, transaccion.getCantidadElementosCarga());
            pstmt.setFloat(5, transaccion.getCantidadElementosDescarga());
            pstmt.setInt(6, transaccion.getIdAtraco_FK());
            
            pstmt.executeUpdate();
            return true;
    } catch (SQLException e) {
            System.err.println("Error al insertar transacción: "
                                + e.getMessage());
            return false;
        }
    }
    
    
    public List<Transaccion> Listar() {
        List<Transaccion> lista = new ArrayList<>();
        String sql = "SELECT * FROM Transaccion";

        try (Connection con = ConexionBD.conectar();
            java.sql.Statement stmt = con.createStatement();
            java.sql.ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Transaccion transaccion = new Transaccion();
                
                transaccion.setClaveTransaccion(rs.getString("claveTransaccion"));
                transaccion.setTipoTransaccion(rs.getString("tipoTransaccion"));
                
                Timestamp ts = rs.getTimestamp("fechaTransaccion");
                if (ts != null) {
                    transaccion.setFecha(ts.toLocalDateTime());
                }
              
                transaccion.setCantidadElementosCarga(rs.getFloat("cantidadElementosCarga"));
                transaccion.setCantidadElementosDescarga(rs.getFloat("cantidadElementosDescarga"));
                transaccion.setIdAtraco_FK(rs.getInt("idAtraco_FK"));
                
                lista.add(transaccion);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar transacciones: " 
                    + e.getMessage());
        }

        return lista;
    }
    // 3. MÉTODO PARA ACTUALIZAR
    public boolean actualizar(Transaccion transaccion) {
        String sql = "UPDATE Transaccion SET tipoTransaccion = ?, "
                + "fechaTransaccion = ?, cantidadElementosCarga = ?, "
                + "cantidadElementosDescarga = ?, idAtraco_FK = ?"
                + " WHERE claveTransaccion = ?";

        try (Connection con = ConexionBD.conectar();
            PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, transaccion.getTipoTransaccion());
            
            if (transaccion.getFecha() != null) {
                pstmt.setTimestamp(2, Timestamp.valueOf(transaccion.getFecha()));
            } else {
                pstmt.setNull(2, java.sql.Types.TIMESTAMP);
            }
            
            
            pstmt.setFloat(3, transaccion.getCantidadElementosCarga());
            pstmt.setFloat(4, transaccion.getCantidadElementosDescarga());
            pstmt.setInt(5, transaccion.getIdAtraco_FK());
            pstmt.setString(6, transaccion.getClaveTransaccion());
            // El WHERE que identifica ala transaccion

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar transacción: " 
                    + e.getMessage());
            return false;
        }
    }

    // 4. MÉTODO PARA ELIMINAR UNA TRANSACCION
    public boolean eliminar(String claveTransaccion) {
        String sql = "DELETE FROM Transaccion WHERE claveTransaccion = ?";

        try (Connection con = ConexionBD.conectar();
            PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, claveTransaccion);

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar transacción: " 
                                + e.getMessage());
            return false;
        }
    }

    // 5. MÉTODO PARA BUSCAR UNA TRANSACCIÓN POR SU CLAVE
    public Transaccion buscarPorClave(String claveTransaccion) {
        String sql = "SELECT * FROM Transaccion WHERE claveTransaccion = ?";
        Transaccion transaccion = null;

        try (Connection con = ConexionBD.conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, claveTransaccion);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    transaccion = new Transaccion();
                    transaccion.setClaveTransaccion(rs.getString("claveTransaccion"));
                    transaccion.setTipoTransaccion(rs.getString("tipoTransaccion"));

                    Timestamp ts = rs.getTimestamp("fechaTransaccion");
                    if (ts != null) {
                        transaccion.setFecha(ts.toLocalDateTime());
                    }

                    transaccion.setCantidadElementosCarga(rs.getFloat("cantidadElementosCarga"));
                    transaccion.setCantidadElementosDescarga(rs.getFloat("cantidadElementosDescarga"));
                    transaccion.setIdAtraco_FK(rs.getInt("idAtraco_FK"));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar transacción por clave: "   
                                + e.getMessage());
        }

        return transaccion; // Retorna null si no existe
    }

    public Transaccion buscarPorIdAtraco(Integer idAtraco) {
        String sql = "SELECT * FROM Transaccion WHERE idAtraco_FK = ?";
        Transaccion transaccion = null;

        try (Connection con = ConexionBD.conectar();
            PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, idAtraco);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) { // 'if' en lugar de 'while' porque es 1 a 1 (máximo una transacción)
                    transaccion = new Transaccion();
                    transaccion.setClaveTransaccion(rs.getString("claveTransaccion"));
                    transaccion.setTipoTransaccion(rs.getString("tipoTransaccion"));

                    Timestamp ts = rs.getTimestamp("fechaTransaccion");
                    if (ts != null) {
                        transaccion.setFecha(ts.toLocalDateTime());
                    }

                    transaccion.setCantidadElementosCarga(rs.getFloat("cantidadElementosCarga"));
                    transaccion.setCantidadElementosDescarga(rs.getFloat("cantidadElementosDescarga"));
                    transaccion.setIdAtraco_FK(rs.getInt("idAtraco_FK"));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar transacción por id de atraco: " 
                                + e.getMessage());
        }

        return transaccion; 
    }
}
