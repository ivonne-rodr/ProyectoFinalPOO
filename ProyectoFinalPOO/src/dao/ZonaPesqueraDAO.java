/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import clases.Especie;
import clases.ZonaPesquera;
    import conexion.ConexionBD;
    import java.sql.Connection;
    import java.sql.PreparedStatement;
    import java.sql.SQLException;
    import java.sql.ResultSet;
import java.util.ArrayList;
/**
 *
 * @author jimiv
 */
public class ZonaPesqueraDAO {
    
    
    public boolean insertar(ZonaPesquera zonaPesquera){
        String sqlZona = "INSERT INTO ZonaPesquera(claveGeolocalizacion, "
                        + "latitud, longitud, radioKm)VALUES(?, ?, ?, ?)";
        String sqlEspecie = "INSERT INTO EspeciesPeces(especie, "
                            + "claveGeolocalizacion_FK) VALUES (?, ?)";
        // try-with-resources cierra automáticamente la conexión y el statement al terminar
        try (Connection con = ConexionBD.conectar()){
            con.setAutoCommit(false);
                
            try (PreparedStatement pstmtZona = con.prepareStatement(sqlZona)) {
                pstmtZona.setString(1, zonaPesquera.getClaveGeolocalizacion());
                pstmtZona.setDouble(2, zonaPesquera.getLatitud());
                pstmtZona.setDouble(3, zonaPesquera.getLongitud());
                pstmtZona.setDouble(4, zonaPesquera.getRadioKm());
                pstmtZona.executeUpdate();
            }
             
            if (zonaPesquera.getEspecies() != null 
                    && !zonaPesquera.getEspecies().isEmpty()) {
                try (PreparedStatement pstmtEspecie = con.prepareStatement
                                (sqlEspecie)) {
                    for (Especie esp : zonaPesquera.getEspecies()) {
                        pstmtEspecie.setString(1, esp.getNombreEspeciePez());
                        pstmtEspecie.setString(2, 
                                zonaPesquera.getClaveGeolocalizacion());
                        pstmtEspecie.executeUpdate();
                    }
                }
            }

            con.commit(); // Todo correcto
            return true;
            
        } catch (SQLException e) {
            System.err.println("Error al insertar zona pesquera: " 
                                + e.getMessage());
            System.err.println("Error al insertar zona Pesquera: " 
                                + e.getMessage());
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
                String clave = rs.getString("claveGeolocalizacion");
                zonaPesquera.setClaveGeolocalizacion(rs.getString
                                        ("claveGeolocalizacion"));
                zonaPesquera.setLatitud(rs.getDouble("latitud"));
                zonaPesquera.setLongitud(rs.getDouble("longitud"));
                zonaPesquera.setRadioKm(rs.getDouble("radioKm"));
                zonaPesquera.setEspecies(obtenerEspeciesPorZona(con, clave));
                lista.add(zonaPesquera);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar zona Pesquera: " 
                                + e.getMessage());
        }

        return lista;
    }
    // 3. MÉTODO PARA ACTUALIZAR UNA ZONA
    public boolean actualizar(ZonaPesquera zonaPesquera) {
        String sql = "UPDATE ZonaPesquera SET latitud = ?, longitud = ?, "
                    + "radioKm = ? WHERE claveGeolocalizacion = ?";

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
        String sqlEspecies = "DELETE FROM EspeciesPeces"
                            + " WHERE claveGeolocalizacion_FK = ?";
        String sqlZona = "DELETE FROM ZonaPesquera "
                        + "WHERE claveGeolocalizacion = ?";

        try (Connection con = ConexionBD.conectar()){
            con.setAutoCommit(false); 
            
            try (PreparedStatement pstmt1 = con.prepareStatement(sqlEspecies)) {
                pstmt1.setString(1, claveGeolocalizacion);
                pstmt1.executeUpdate();
            }
            int filasAfectadas;
            try (PreparedStatement pstmt2 = con.prepareStatement(sqlZona)) {
                pstmt2.setString(1, claveGeolocalizacion);
                filasAfectadas = pstmt2.executeUpdate();
            }

            con.commit();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar zona pesquera: " 
                                + e.getMessage());
            return false;
        }
    }
    private ArrayList<Especie> obtenerEspeciesPorZona(Connection con,
                                                        String claveZona) {  
        ArrayList<Especie> especiesLista = new ArrayList<>();
        String sql = "SELECT * FROM EspeciesPeces "
                    + "WHERE claveGeolocalizacion_FK = ?";

        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, claveZona);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Especie esp = new Especie();
                    esp.setNombreEspeciePez(rs.getString("especie"));
                    esp.setClaveGeolocalizacion_FK(rs.getString("claveGeolocalizacion_FK"));
                    especiesLista.add(esp);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener especies de la zona: " 
                                + e.getMessage());
        }

        return especiesLista;
    }
    // 5. MÉTODO PARA BUSCAR UNA ZONA POR SU CÓDIGO
    public ZonaPesquera buscarPorClave(String claveGeolocalizacion) {
        String sql = "SELECT * FROM ZonaPesquera "
                    + "WHERE claveGeolocalizacion = ?";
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
                    zonaPesquera.setEspecies(obtenerEspeciesPorZona(con, 
                            claveGeolocalizacion));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar zona pesquera por código: " + 
                    e.getMessage());
        }

        return zonaPesquera; // Retorna null si no existe
    }
      
}

