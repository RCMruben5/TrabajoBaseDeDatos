package servicios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import config.Conexion;
import dto.InformeDTO;

public class InformeServicios {

    // Instanciamos la clase de conexión para acceder a la base de datos en la nube
    private Conexion db = new Conexion();

    /**
     * Consulta 1: Genera el resumen acumulado de ventas filtrado por fechas.
     * Une 'ventas' con 'productos' y multiplica la cantidad vendida por el precio unitario del producto.
     */
    public ArrayList<InformeDTO> obtenerResumenVentasBD(String fechaInicio, String fechaFin) {
        ArrayList<InformeDTO> lista = new ArrayList<>();
        Connection con = db.getConnection();
        
        // Consulta SQL con funciones de agregación (SUM) y agrupación (GROUP BY)
        String sql = "SELECT p.nombre AS producto, SUM(v.cantidad) AS total_vendido, " +
                     "SUM(v.cantidad * p.precio) AS total_dinero " +
                     "FROM ventas v " +
                     "JOIN productos p ON v.id_producto = p.id_producto " +
                     "WHERE v.fecha_venta BETWEEN ? AND ? " +
                     "GROUP BY p.id_producto, p.nombre";
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            // Ajustamos las fechas para que abarquen el día completo desde la primera hasta la última hora
            ps.setString(1, fechaInicio + " 00:00:00");
            ps.setString(2, fechaFin + " 23:59:59");
            
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                // Almacenamos cada fila agregada en nuestro DTO
                InformeDTO fila = new InformeDTO(
                    rs.getString("producto"),
                    rs.getInt("total_vendido"),
                    rs.getDouble("total_dinero")
                );
                lista.add(fila);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    /**
     * Consulta 2: Encuentra el producto más vendido en el rango de fechas indicado.
     * Agrupa por producto, suma las cantidades, ordena de mayor a menor (DESC) y extrae solo el primero (LIMIT 1).
     */
    public String obtenerProductoMasVendidoBD(String fechaInicio, String fechaFin) {
        Connection con = db.getConnection();
        String resultado = "Ninguno";
        
        String sql = "SELECT p.nombre, SUM(v.cantidad) AS max_cantidad " +
                     "FROM ventas v " +
                     "JOIN productos p ON v.id_producto = p.id_producto " +
                     "WHERE v.fecha_venta BETWEEN ? AND ? " +
                     "GROUP BY p.id_producto, p.nombre " +
                     "ORDER BY max_cantidad DESC " +
                     "LIMIT 1";
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, fechaInicio + " 00:00:00");
            ps.setString(2, fechaFin + " 23:59:59");
            
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                // Formateamos la respuesta del JLabel solicitado
                resultado = rs.getString("nombre") + " (" + rs.getInt("max_cantidad") + " unidades)";
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultado;
    }
}