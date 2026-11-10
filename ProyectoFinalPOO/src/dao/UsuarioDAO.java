/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

    import clases.Usuario;
    import conexion.ConexionBD;
    import java.sql.Connection;
    import java.sql.PreparedStatement;
    import java.sql.SQLException;
    import java.sql.ResultSet;
/**
 *
 * @author jimiv
 */
public class UsuarioDAO {
    public boolean insertar(Usuario usuario){
        String sql = "INSERT INTO Usuario(idUsuario, usuario, contrasena, "
                    + "tipoUsuario)VALUES(?, ?, ?, ?)";
        // try-with-resources cierra automáticamente la conexión y el statement al terminar
        try (Connection con = ConexionBD.conectar();
            PreparedStatement pstmt = con.prepareStatement(sql)) {
            
            pstmt.setString(1, usuario.getIdUsuario());
            pstmt.setString(2, usuario.getUsername());
            pstmt.setString(3, usuario.getPassword());
            pstmt.setString(4, usuario.getTipoUsuario());
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;
    } catch (SQLException e) {
            System.err.println("Error al insertar usuario: " + e.getMessage());
            return false;
        }
    }
    
    public java.util.List<Usuario> usuario() {
        java.util.List<Usuario> lista = new java.util.ArrayList<>();
        String sql = "SELECT * FROM Usuario";

        try (Connection con = ConexionBD.conectar();
            java.sql.Statement stmt = con.createStatement();
            java.sql.ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Usuario usuario = new Usuario();
                
                usuario.setIdUsuario(rs.getString("idUsuario"));
                usuario.setUsername(rs.getString("usuario"));
                usuario.setPassword(rs.getString("contrasena"));
                usuario.setTipoUsuario(rs.getString("tipoUsuario"));

                lista.add(usuario);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar usuarios: " + e.getMessage());
        }

        return lista;
    }
    
    // 3. MÉTODO PARA ACTUALIZAR UN USUARIO
    public boolean actualizar(Usuario usuario) {
        String sql = "UPDATE Usuario SET usuario = ?, "
                + "contrasena = ?, tipoUsuario = ? WHERE idUsuario = ?";

        try (Connection con = ConexionBD.conectar();
            PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, usuario.getUsername());
            pstmt.setString(2, usuario.getPassword());
            pstmt.setString(3, usuario.getTipoUsuario());
            pstmt.setString(4, usuario.getIdUsuario()); // El WHERE que identifica al usuario

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar usuario: " 
                                + e.getMessage());
            return false;
        }
    }

    // 4. MÉTODO PARA ELIMINAR UN USUARIO
    public boolean eliminar(String idUsuario) {
        String sql = "DELETE FROM Usuario WHERE idUsuario = ?";

        try (Connection con = ConexionBD.conectar();
            PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, idUsuario);

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar usuario: " + e.getMessage());
            return false;
        }
    }

    // 5. MÉTODO PARA BUSCAR UN USUARIO POR SU CÓDIGO
    public Usuario buscarPorId(String idUsuario) {
        String sql = "SELECT * FROM Usuario WHERE idUsuario = ?";
        Usuario usuario = null;

        try (Connection con = ConexionBD.conectar();
            PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, idUsuario);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    usuario = new Usuario();
                    usuario.setIdUsuario(rs.getString("idUsuario"));
                    usuario.setUsername(rs.getString("usuario"));
                    usuario.setPassword(rs.getString("contrasena"));
                    usuario.setTipoUsuario(rs.getString("tipoUsuario"));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar usuario por código: " + 
                    e.getMessage());
        }

        return usuario; // Retorna el usuario encontrado o null si no existe
    }
    
    public Usuario buscarPorUsuario(String usuario) {
        String sql = "SELECT * FROM Usuario WHERE usuario = ?";
        Usuario user = null;

        try (Connection con = ConexionBD.conectar();
            PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, usuario);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    user = new Usuario();
                    user.setIdUsuario(rs.getString("idUsuario"));
                    user.setUsername(rs.getString("usuario"));
                    user.setPassword(rs.getString("contrasena"));
                    user.setTipoUsuario(rs.getString("tipoUsuario"));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar usuario por nombre de usuario: "
                                + e.getMessage());
        }

        return user; // Retorna el usuario encontrado o null si no existe
    }
}



