package servicios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import config.Conexion;
import dto.VentaDTO;

public class VentaServicios {

    private Conexion db = new Conexion();

    // NUEVO: Recibimos también el idAlmacen
    public String procesarVentaBD(int idProducto, int idAlmacen, int cantidadVender, String usuario) {
        Connection con = db.getConnection();
        
        try {
            // 1. COMPROBAR STOCK Y ALMACÉN (Diferenciando el stock según el almacén como pide la pista)
            String sqlCheck = "SELECT stock FROM productos WHERE id_producto = ? AND id_almacen = ?";
            PreparedStatement psCheck = con.prepareStatement(sqlCheck);
            psCheck.setInt(1, idProducto);
            psCheck.setInt(2, idAlmacen);
            ResultSet rs = psCheck.executeQuery();
            
            if (rs.next()) {
                int stockActual = rs.getInt("stock");
                
                if (stockActual < cantidadVender) {
                    return "Error: No se puede vender lo que no se tiene. Stock actual: " + stockActual;
                }
                
                String sqlUpdate = "UPDATE productos SET stock = stock - ? WHERE id_producto = ?";
                PreparedStatement psUpdate = con.prepareStatement(sqlUpdate);
                psUpdate.setInt(1, cantidadVender);
                psUpdate.setInt(2, idProducto);
                psUpdate.executeUpdate();
                
                String sqlInsert = "INSERT INTO ventas (id_producto, cantidad, fecha_venta, usuario) VALUES (?, ?, NOW(), ?)";
                PreparedStatement psInsert = con.prepareStatement(sqlInsert);
                psInsert.setInt(1, idProducto);
                psInsert.setInt(2, cantidadVender);
                psInsert.setString(3, usuario);
                psInsert.executeUpdate();
                
                return "Venta realizada con éxito.";
                
            } else {
                return "Error: El producto no existe o no se encuentra en el almacén indicado.";
            }
            
        } catch (SQLException ex) {
            ex.printStackTrace();
            return "Error de base de datos al procesar la venta.";
        }
    }

    public ArrayList<VentaDTO> obtenerHistorialVentas() {
        ArrayList<VentaDTO> listaVentas = new ArrayList<>();
        Connection con = db.getConnection();
        
        // NUEVO: Doble JOIN para traer también el nombre del almacén
        String sql = "SELECT p.nombre AS producto, a.nombre_almacen AS almacen, v.cantidad, v.fecha_venta, v.usuario " +
                     "FROM ventas v " +
                     "JOIN productos p ON v.id_producto = p.id_producto " +
                     "JOIN almacenes a ON p.id_almacen = a.id_almacen " +
                     "ORDER BY v.fecha_venta DESC";
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                VentaDTO venta = new VentaDTO(
                    rs.getString("producto"),
                    rs.getString("almacen"),
                    rs.getInt("cantidad"),
                    rs.getString("fecha_venta"),
                    rs.getString("usuario")
                );
                listaVentas.add(venta);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return listaVentas;
    }
}