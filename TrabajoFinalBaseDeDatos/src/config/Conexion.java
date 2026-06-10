package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
	
    // Variables para conectar con la base de datos.
 
    private static String usuario = "avnadmin";
    private static String password = "AVNS_jizgQToP-XdCiQOjuw-";
    private static String url = "jdbc:mysql://smartbudget-db-rubencabezamatito.l.aivencloud.com:18421/app_proyecto?useSSL=true";
    private Connection con = null;

    /**
     * Método principal que establece la conexión física con el servidor MySQL.
     * @return Objeto Connection listo para realizar consultas, o null si algo falla.
     */
    
    public Connection getConnection() {
        try {
        	// Solo intenta cerrar la conexión si previamente fue abierta y existe
            con = DriverManager.getConnection(url, usuario, password);
            System.out.println("Conectado a mysql, bienvenido main tahm kench. ");
        } catch (SQLException e) {
            System.out.println("Error de conexion: " + e.getMessage());
        }
        return con;
    }

    /**
     * Método para cerrar la conexión de forma segura con la base de datos.
     * Es una práctica obligatoria liberar recursos y puertos del servidor cuando ya no se opera.
     */
    
    public void close() {
        try {
            if (con != null) con.close();
            System.out.println("Conexion cerrada");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}