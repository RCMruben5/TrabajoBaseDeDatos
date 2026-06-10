package controladores;

import java.util.ArrayList;
import dto.VentaDTO;
import servicios.VentaServicios;

public class VentaControlador {

    private VentaServicios servicio = new VentaServicios();

    // Actualizamos los parámetros para recibir el almacén
    public String registrarVenta(int idProducto, int idAlmacen, int cantidad, String usuario) {
        if (cantidad <= 0) {
            return "Error: La cantidad a vender debe ser mayor que 0.";
        }
        return servicio.procesarVentaBD(idProducto, idAlmacen, cantidad, usuario);
    }

    public ArrayList<VentaDTO> pedirHistorial() {
        return servicio.obtenerHistorialVentas();
    }
}