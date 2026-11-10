/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import clases.BarcoZonaPesquera;
import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.sql.Timestamp;

/**
 *
 * @author jimiv
 */
public class BarcoZonaDAO {
    public boolean insertar(BarcoZonaPesquera barcoZona){
        String sql = "INSERT INTO BarcoZona (salida, entrada, matricula_FK,"
                    + " claveGeolocalizacion_FK) VALUES (?, ?, ?, ?)";

        try (Connection con = ConexionBD.conectar();
            PreparedStatement pstmt = con.prepareStatement(sql)) {

            // Manejo seguro de salida
            if (barcoZona.getFechaHoaraSalida() != null) {
                pstmt.setTimestamp(1, Timestamp.valueOf(barcoZona.getFechaHoaraSalida()));
            } else {
                pstmt.setNull(1, java.sql.Types.TIMESTAMP);
            }

            // Manejo seguro de entrada
            if (barcoZona.getFechaHoraEntrada() != null) {
                pstmt.setTimestamp(2, Timestamp.valueOf(barcoZona.getFechaHoraEntrada()));
            } else {
                pstmt.setNull(2, java.sql.Types.TIMESTAMP);
            }

            pstmt.setString(3, barcoZona.getMatricula_FK());
            pstmt.setString(4, barcoZona.getClaveGeolocalizacion_FK());

            pstmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
            return false;
        }
    }
    
    public List<BarcoZonaPesquera> Listar() {
        List<BarcoZonaPesquera> lista = new java.util.ArrayList<>();
        String sql = "SELECT * FROM BarcoZona";

        try (Connection con = ConexionBD.conectar();
            java.sql.Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                BarcoZonaPesquera barcoZona = new BarcoZonaPesquera();
                
                barcoZona.setIdNavegacion(rs.getInt("idNavegacion"));

                Timestamp tsSalida = rs.getTimestamp("salida");
                if (tsSalida != null) {
                    barcoZona.setFechaHoaraSalida(tsSalida.toLocalDateTime());
                }

                Timestamp tsEntrada = rs.getTimestamp("entrada");
                if (tsEntrada != null) {
                    barcoZona.setFechaHoraEntrada(tsEntrada.toLocalDateTime());
                }

                barcoZona.setMatricula_FK(rs.getString("matricula_FK"));
                barcoZona.setClaveGeolocalizacion_FK(rs.getString("claveGeolocalizacion_FK"));

                lista.add(barcoZona);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar: " 
                                + e.getMessage());
        }

        return lista;
    }
    // 3. MÉTODO PARA ACTUALIZAR 
    public boolean actualizar(BarcoZonaPesquera barcoZona) {
        String sql = "UPDATE BarcoZona SET salida = ?, entrada = ?, "
                    + "matricula_FK = ?, claveGeolocalizacion_FK = ? "
                    + "WHERE idNavegacion = ?";

        try (Connection con = ConexionBD.conectar();
            PreparedStatement pstmt = con.prepareStatement(sql)) {

            if (barcoZona.getFechaHoaraSalida()!= null) {
                pstmt.setTimestamp(1, Timestamp.valueOf(barcoZona.getFechaHoaraSalida()));
            } else {
                pstmt.setNull(1, java.sql.Types.TIMESTAMP);
            }

            if (barcoZona.getFechaHoraEntrada() != null) {
                pstmt.setTimestamp(2, Timestamp.valueOf(barcoZona.getFechaHoraEntrada()));
            } else {
                pstmt.setNull(2, java.sql.Types.TIMESTAMP);
            }

            pstmt.setString(3, barcoZona.getMatricula_FK());
            pstmt.setString(4, barcoZona.getClaveGeolocalizacion_FK());
            pstmt.setInt(5, barcoZona.getIdNavegacion()); // Identificador único para el WHERE

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar registro: " 
                                + e.getMessage());
            return false;
        }
    }

    // 4. MÉTODO PARA ELIMINAR 
    public boolean eliminar(Integer idNavegacion) {
        String sql = "DELETE FROM BarcoZona WHERE idNavegacion = ?";

        try (Connection con = ConexionBD.conectar();
            PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, idNavegacion);

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar: " + e.getMessage());
            return false;
        }
    }

    // 5. MÉTODO PARA BUSCAR 
    public BarcoZonaPesquera buscarPorId(Integer idNavegacion) {
        String sql = "SELECT * FROM BarcoZona WHERE idNavegacion = ?";
        BarcoZonaPesquera barcoZona = null;

        try (Connection con = ConexionBD.conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, idNavegacion);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    barcoZona = new BarcoZonaPesquera();
                    barcoZona.setIdNavegacion(rs.getInt("idNavegacion"));

                    Timestamp tsSalida = rs.getTimestamp("salida");
                    if (tsSalida != null) {
                        barcoZona.setFechaHoaraSalida(tsSalida.toLocalDateTime());
                    }

                    Timestamp tsEntrada = rs.getTimestamp("entrada");
                    if (tsEntrada != null) {
                        barcoZona.setFechaHoraEntrada(tsEntrada.toLocalDateTime());
                    }

                    barcoZona.setMatricula_FK(rs.getString("matricula_FK"));
                    barcoZona.setClaveGeolocalizacion_FK(rs.getString("claveGeolocalizacion_FK"));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar registro por ID: " 
                                + e.getMessage());
        }

        return barcoZona;
    }
}
