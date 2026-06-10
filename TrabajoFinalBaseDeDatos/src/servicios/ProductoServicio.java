package servicios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import config.Conexion;
import dto.ProductoDTO;

public class ProductoServicio {

    // Instanciamos la clase que gestiona la conexión a MySQL
    private Conexion db = new Conexion();

    // Método para insertar el producto en la base de datos
    public boolean anadirProducto(ProductoDTO prod) {
        Connection con = db.getConnection();
        
        // Consulta SQL con 4 incógnitas (?) para nombre, precio, stock e id_almacen
        String sql = "INSERT INTO productos (nombre, precio, stock, id_almacen) VALUES (?, ?, ?, ?)";
        
        try {
            // Preparamos la sentencia
            PreparedStatement ps = con.prepareStatement(sql);
            
            // Sustituimos las incógnitas por los datos reales del DTO
            ps.setString(1, prod.getNombre());
            ps.setDouble(2, prod.getPrecio());
            ps.setInt(3, prod.getStock());
            ps.setInt(4, prod.getIdAlmacen());
            
            // Ejecutamos la inserción
            int filasInsertadas = ps.executeUpdate();
            
            // Devuelve true si se ha insertado al menos 1 fila
            return filasInsertadas > 0;
            
        } catch (java.sql.SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    // Método para aplicar un descuento a TODOS los productos
    public boolean aplicarDescuentoGlobal(double porcentaje) {
        Connection con = db.getConnection();
        
        // Consulta SQL que actualiza el precio matemático de todos los registros a la vez.
        // Fórmula: precio = precio - (precio * porcentaje / 100)
        String sql = "UPDATE productos SET precio = precio - (precio * ? / 100)";
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            
            // Le pasamos el porcentaje escrito por el usuario
            ps.setDouble(1, porcentaje);
            
            // Ejecutamos la actualización masiva
            int filasActualizadas = ps.executeUpdate();
            
            // Retorna true si ha modificado al menos un producto
            return filasActualizadas > 0;
            
        } catch (java.sql.SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }
}