package servicios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import config.Conexion;
import dto.EmpleadoDTO;
import java.util.ArrayList;

public class EmpleadoServicios {
    
    // Instanciamos tu clase de conexión
    private Conexion db = new Conexion();

    // Método que devuelve una lista con texto formateado de los 10 primeros empleados
    public ArrayList<String> obtenerTop10Empleados() {
        ArrayList<String> lista = new ArrayList<>();
        Connection con = db.getConnection();
        
        // Consulta SQL: Ordena por nombre (ASC) y limita a 10 resultados
        String sql = "SELECT nombre, departamento FROM empleados ORDER BY nombre ASC LIMIT 10";
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            java.sql.ResultSet rs = ps.executeQuery();
            
            // Recorremos los resultados de la base de datos
            while (rs.next()) {
                // Formateamos el texto como "Nombre - Departamento" y lo añadimos a la lista
                String info = rs.getString("nombre") + " - " + rs.getString("departamento");
                lista.add(info);
            }
        } catch (java.sql.SQLException ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    // Método para insertar un nuevo empleado en la BD
    public boolean anadirEmpleado(EmpleadoDTO emp) {
        Connection con = db.getConnection();
        String sql = "INSERT INTO empleados (nombre, departamento) VALUES (?, ?)";
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, emp.getNombre());
            ps.setString(2, emp.getDepartamento());
            
            // executeUpdate devuelve el número de filas afectadas. Si es > 0, se insertó bien
            int filas = ps.executeUpdate();
            return filas > 0;
            
        } catch (java.sql.SQLException ex) {
            ex.printStackTrace();
            return false; // Devuelve falso si hubo algún error
        }
    }

    // Método para eliminar un empleado por su nombre exacto
    public boolean eliminarEmpleado(String nombre) {
        Connection con = db.getConnection();
        String sql = "DELETE FROM empleados WHERE nombre = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nombre);
            
            // Si borra al menos 1 fila, devuelve verdadero
            int filas = ps.executeUpdate();
            return filas > 0;
            
        } catch (java.sql.SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }
}