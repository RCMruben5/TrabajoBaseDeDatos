package controladores;

import dto.ProductoDTO;
import servicios.ProductoServicio;

public class ProductoControlador {

    // Enlazamos con el servicio
    private ProductoServicio servicio = new ProductoServicio();

    // Método para validar y registrar el producto
    // Devuelve un String (texto) con el resultado o el mensaje de error para mostrarlo en pantalla
    public String registrarProducto(String nombre, double precio, int stock, int idAlmacen) {
        
        // 1. VALIDACIONES EXIGIDAS EN EL HITO 3
        if (precio < 0) {
            return "Error: No se permiten precios negativos.";
        }
        if (stock < 0) {
            return "Error: El stock no puede ser menor a cero.";
        }
        
        // 2. Si pasa las validaciones, creamos el DTO
        ProductoDTO dto = new ProductoDTO(nombre, precio, stock, idAlmacen);
        
        // 3. Se lo pasamos al servicio para guardarlo en BD
        boolean exito = servicio.anadirProducto(dto);
        
        if (exito) {
            return "Producto insertado correctamente.";
        } else {
            return "Error: No se ha podido insertar en la Base de Datos.";
        }
    }

    // Método para validar el descuento
    public String procesarDescuento(double porcentaje) {
        // Validamos que el descuento tenga sentido
        if (porcentaje <= 0 || porcentaje > 100) {
            return "Error: El porcentaje debe ser mayor que 0 y menor o igual a 100.";
        }
        
        boolean exito = servicio.aplicarDescuentoGlobal(porcentaje);
        if (exito) {
            return "Descuento del " + porcentaje + "% aplicado a todos los productos.";
        } else {
            return "Error: No hay productos o falló la conexión.";
        }
    }
}