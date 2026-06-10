package servicios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import config.Conexion;
import dto.UsuarioDTO;

public class AccesoServicio {
    
    // Instanciamos la conexión aquí, aislando la BD de la interfaz gráfica
    private Conexion db = new Conexion();

    // Método para comprobar si existe el usuario
    public boolean validarUsuario(UsuarioDTO usuarioDTO) {
        Connection con = db.getConnection();
        boolean existe = false;
        String sqlSelect = "SELECT password FROM usuarios WHERE usuario = ? AND password = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(sqlSelect);
            ps.setString(1, usuarioDTO.getUsuario());
            ps.setString(2, usuarioDTO.getPassword());
            java.sql.ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                existe = true; // Si hay resultado, las credenciales son correctas
            }
        } catch (java.sql.SQLException ex) {
            ex.printStackTrace();
        }
        return existe;
    }

    // Método para insertar en la tabla de logins
    public void registrarAcceso(UsuarioDTO usuarioDTO) {
        Connection con = db.getConnection();
        String sqlInsert = "INSERT INTO logins (usuario, hora_acceso) VALUES (?, NOW())";
        
        try {
            PreparedStatement psInsert = con.prepareStatement(sqlInsert);
            psInsert.setString(1, usuarioDTO.getUsuario());
            psInsert.executeUpdate();
        } catch (java.sql.SQLException ex) {
            ex.printStackTrace();
        }
    }

    // Método para obtener la última hora de conexión para la ventana Principal
    public String obtenerHoraUltimoAcceso(String usuario) {
        Connection con = db.getConnection();
        String horaStr = "";
        String sqlInfo = "SELECT hora_acceso FROM logins WHERE usuario = ? ORDER BY hora_acceso DESC LIMIT 1";
        
        try {
            PreparedStatement ps = con.prepareStatement(sqlInfo);
            ps.setString(1, usuario);
            java.sql.ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                horaStr = rs.getString("hora_acceso");
            }
        } catch (java.sql.SQLException ex) {
            ex.printStackTrace();
        }
        return horaStr;
    }
}