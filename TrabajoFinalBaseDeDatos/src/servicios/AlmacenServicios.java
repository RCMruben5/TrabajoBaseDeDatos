package servicios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import config.Conexion;

public class AlmacenServicios {

    // Instanciamos la clase de conexión para interactuar con la BD en la nube
    private Conexion db = new Conexion();

    /**
     * Consulta 1: Obtiene el desglose de productos y su stock total en un país específico.
     * Realiza un JOIN entre productos y almacenes filtrando por el país proporcionado.
     */
    public ArrayList<String> obtenerStockTotalPorPais(String pais) {
        ArrayList<String> resultado = new ArrayList<>();
        Connection con = db.getConnection();
        
        // Consulta SQL: Agrupa por producto para sumar el stock total existente en ese país
        String sql = "SELECT p.nombre, SUM(p.stock) AS stock_total " +
                     "FROM productos p " +
                     "JOIN almacenes a ON p.id_almacen = a.id_almacen " +
                     "WHERE a.pais = ? " +
                     "GROUP BY p.nombre";
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, pais); // Inyectamos el país en el parámetro de la consulta
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                // Formateamos la información de cada producto encontrado
                String info = rs.getString("nombre") + ": " + rs.getInt("stock_total") + " unidades";
                resultado.add(info);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return resultado;
    }

    /**
     * Consulta 2: Obtiene el nombre del almacén con más unidades acumuladas dentro de un país.
     * Suma los stocks de los productos de cada almacén, los ordena de mayor a menor y se queda con el primero (LIMIT 1).
     */
    public String obtenerAlmacenMasUnidadesPorPais(String pais) {
        String infoAlmacen = "Ninguno";
        Connection con = db.getConnection();
        
        String sql = "SELECT a.nombre_almacen, SUM(p.stock) AS total_unidades " +
                     "FROM almacenes a " +
                     "JOIN productos p ON a.id_almacen = p.id_almacen " +
                     "WHERE a.pais = ? " +
                     "GROUP BY a.id_almacen " +
                     "ORDER BY total_unidades DESC " +
                     "LIMIT 1";
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, pais);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                // Extraemos el nombre y la cantidad de unidades calculadas
                infoAlmacen = rs.getString("nombre_almacen") + " (" + rs.getInt("total_unidades") + " unds.)";
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return infoAlmacen;
    }

    /**
     * Consulta 3: Obtiene aquellos almacenes que no tienen registrado ningún producto todavía.
     * Utiliza una subconsulta con NOT IN para aislar los almacenes sin existencias.
     */
    public ArrayList<String> obtenerAlmacenesSinProductos() {
        ArrayList<String> vacios = new ArrayList<>();
        Connection con = db.getConnection();
        
        // Selecciona almacenes cuyo ID no figure en la tabla de productos
        String sql = "SELECT nombre_almacen, pais FROM almacenes " +
                     "WHERE id_almacen NOT IN (SELECT DISTINCT id_almacen FROM productos WHERE id_almacen IS NOT NULL)";
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                // Añadimos el nombre del almacén y su país a la lista
                vacios.add(rs.getString("nombre_almacen") + " [" + rs.getString("pais") + "]");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return vacios;
    }
}