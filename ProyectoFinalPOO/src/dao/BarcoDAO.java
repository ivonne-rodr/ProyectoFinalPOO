/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import clases.Barco;
import clases.BarcoCarga;
import clases.BarcoPasajero;
import clases.BarcoPesca;
import clases.Especie;
import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author jimiv
 */
public class BarcoDAO {
      public boolean insertar(Barco barco){
        String sql = "INSERT INTO Barco(matricula, bandera, nombre, peso, "
                + "botadura)VALUES(?, ?, ?, ?, ?)";
        // try-with-resources cierra automáticamente la conexión y el statement al terminar
        try (Connection con = ConexionBD.conectar();
            PreparedStatement pstmt = con.prepareStatement(sql)) {
            
            pstmt.setString(1, barco.getMatricula());
            pstmt.setString(2, barco.getBandera());
            pstmt.setString(3, barco.getNombre());
            pstmt.setDouble(4, barco.getPeso());
            pstmt.setDate(5, new java.sql.Date(barco.getBotadura().getTime()));

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;
    } catch (SQLException e) {
            System.err.println("Error al insertar usuario: " + e.getMessage());
            return false;
        }
    }

    // 3. MÉTODO PARA ACTUALIZAR UN BARCO
    public boolean actualizar(Barco barco) {
        String sql = "UPDATE Barco SET bandera = ?, nombre = ?, peso = ?,"
                + "botadura = ? WHERE matricula = ?";

        try (Connection con = ConexionBD.conectar();
            PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, barco.getBandera());
            pstmt.setString(2, barco.getNombre());
            pstmt.setDouble(3, barco.getPeso());
            pstmt.setDate(4, new java.sql.Date(barco.getBotadura().getTime())); // El WHERE que identifica al usuario
            pstmt.setString(5, barco.getMatricula());
            
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar Barco: " + e.getMessage());
            return false;
        }
    }

    // 4. MÉTODO PARA ELIMINAR UN BARCO
    public boolean eliminar(String matricula) {
        String sql = "DELETE FROM Barco WHERE matricula = ?";

        try (Connection con = ConexionBD.conectar();
            PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, matricula);

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar Barco: " + e.getMessage());
            return false;
        }
    }

    
    public List<Barco> listar(){
        
        List <Barco> barcos = new ArrayList();
        String sql = "SELECT b.*, c.cantidadContenedores, p.cantidadPasajeros,"
                    + " p.numeroPisos, p.tipoViaje, ps.cantidadToneladas " +
                    "FROM Barco b " +
                    "LEFT JOIN BarcoCarga c ON b.matricula = c.matricula " +
                    "LEFT JOIN BarcoPasajero p ON b.matricula = p.matricula " +
                    "LEFT JOIN BarcoPesca ps ON b.matricula = ps.matricula";
        
        try (Connection con = ConexionBD.conectar();
            java.sql.Statement stmt = con.createStatement();
            java.sql.ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                String matricula = rs.getString("matricula");
                String bandera = rs.getString("bandera");
                String nombre = rs.getString("nombre");
                double peso = rs.getDouble("peso");
                Date botadura = rs.getDate("botadura");

                Barco barco = null;

                if (rs.getObject("cantidadContenedores") != null) {
   
                    Integer contenedores = rs.getInt("cantidadContenedores");
                    BarcoCarga carga = new BarcoCarga(bandera, nombre, peso,
                                                        botadura);
                    carga.setCantidadContenedores(contenedores);
                    carga.setMatricula(matricula);
                    barco = carga;

                } else if (rs.getObject("cantidadPasajeros") != null) {
                    // Es un barco de pasajeros
                    Integer cantPasajeros = rs.getInt("cantidadPasajeros");
                    Integer  numPisos = rs.getInt("numeroPisos");
                    String tipoViaje = rs.getString("tipoViaje");
                    BarcoPasajero pasajeros = new BarcoPasajero(bandera, nombre,
                                                                peso, botadura);
                    
                    pasajeros.setMatricula(matricula);
                    pasajeros.setCantidadPasajeros(cantPasajeros);
                    pasajeros.setNumeroPisos(numPisos);
                    pasajeros.setTipoViaje(tipoViaje);
                    
                    barco = pasajeros;
                } else {
                   Double cantToneladas = rs.getDouble("cantidadToneladas");
                   EspeciesPecesDAO dao = new EspeciesPecesDAO();
                   List<Especie> especies = dao.listar();
                    
                    BarcoPesca pesca = new BarcoPesca(bandera, nombre, peso,
                                                        botadura);
                    pesca.setMatricula(matricula);
                    pesca.setCantidadToneladas(cantToneladas);
                    pesca.setEspecies((List<Especie>) especies);
                    
                    barco = pesca;
                }

                // Como cualquier hijo "es un Barco", se puede agregar sin problemas a la lista general
                barcos.add(barco);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar barcos: " + e.getMessage());
        }

    return barcos;
        
    }
    
}
