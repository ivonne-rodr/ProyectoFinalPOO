/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import clases.ZonaPesquera;
    import conexion.ConexionBD;
    import java.sql.Connection;
    import java.sql.PreparedStatement;
    import java.sql.SQLException;
    import java.sql.ResultSet;
/**
 *
 * @author jimiv
 */
public class ZonaPesqueraDAO {
    
    
    public boolean insertar(ZonaPesquera zonaPesquera){
        String sql = "INSERT INTO ZonaPesquera(claveGeolocalizacion, latitud, "
                + "longitud, radioKm)VALUES(?, ?, ?, ?)";
        // try-with-resources cierra automáticamente la conexión y el statement al terminar
        try (Connection con = ConexionBD.conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {
            
            pstmt.setString(1, zonaPesquera.getClaveGeolocalizacion());
            pstmt.setDouble(2, zonaPesquera.getLatitud());
            pstmt.setDouble(3, zonaPesquera.getLongitud());
            pstmt.setDouble(4, zonaPesquera.getRadioKm());
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;
    } catch (SQLException e) {
            System.err.println("Error al insertar zona Pesquera: " + e.getMessage());
            return false;
        }
    }
    public java.util.List<ZonaPesquera> zonaPesquera() {
        java.util.List<ZonaPesquera> lista = new java.util.ArrayList<>();
        String sql = "SELECT * FROM ZonaPesquera";

        try (Connection con = ConexionBD.conectar();
             java.sql.Statement stmt = con.createStatement();
             java.sql.ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                ZonaPesquera zonaPesquera = new ZonaPesquera();
                
                zonaPesquera.setClaveGeolocalizacion(rs.getString
                                        ("claveGeolocalizacion"));
                zonaPesquera.setLatitud(rs.getDouble("latitud"));
                zonaPesquera.setLongitud(rs.getDouble("longitud"));
                zonaPesquera.setRadioKm(rs.getDouble("radioKm"));

                lista.add(zonaPesquera);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar zona Pesquera: " + e.getMessage());
        }

        return lista;
    }
    // 3. MÉTODO PARA ACTUALIZAR UNA ZONA
    public boolean actualizar(ZonaPesquera zonaPesquera) {
        String sql = "UPDATE Zona Pesquera SET zonaPesquera = ?, "
                + "latitud = ?, longitud = ?, radio = ? WHERE "
                + "claveGeolocalizacion = ?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setDouble(1, zonaPesquera.getLatitud());
            pstmt.setDouble(2, zonaPesquera.getLongitud());
            pstmt.setDouble(3, zonaPesquera.getRadioKm());
            pstmt.setString(4, zonaPesquera.getClaveGeolocalizacion()); // El WHERE que identifica al usuario

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar zonas pesqueras: " 
                    + e.getMessage());
            return false;
        }
    }

    // 4. MÉTODO PARA ELIMINAR UNA ZONA
    public boolean eliminar(String claveGeolocalizacion) {
        String sql = "DELETE FROM ZonaPesquera WHERE claveGeolocalizacion = ?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, claveGeolocalizacion);

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar zona pesquera: " + e.getMessage());
            return false;
        }
    }

    // 5. MÉTODO PARA BUSCAR UNA ZONA POR SU CÓDIGO
    public ZonaPesquera buscarPorId(String claveGeolocalizacion) {
        String sql = "SELECT * FROM ZonaPesquera WHERE claveGeolocalizacion = ?";
        ZonaPesquera zonaPesquera = null;

        try (Connection con = ConexionBD.conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, claveGeolocalizacion);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    zonaPesquera = new ZonaPesquera();
                    zonaPesquera.setClaveGeolocalizacion(rs.getString
                                            ("claveGeolocalizacion"));
                    zonaPesquera.setLatitud(rs.getDouble("latitud"));
                    zonaPesquera.setLongitud(rs.getDouble("longitud"));
                    zonaPesquera.setRadioKm(rs.getDouble("radioKm"));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar zona pesquera por código: " + 
                    e.getMessage());
        }

        return zonaPesquera; // Retorna null si no existe
    }
      
}

