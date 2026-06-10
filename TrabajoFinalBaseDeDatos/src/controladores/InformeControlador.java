package controladores;

import java.util.ArrayList;
import dto.InformeDTO;
import servicios.InformeServicios;

public class InformeControlador {

    // Enlazamos de forma directa con el servicio de analítica
    private InformeServicios servicio = new InformeServicios();

    /**
     * Solicita la lista de elementos procesados para rellenar el JTable de informes.
     */
    public ArrayList<InformeDTO> pedirResumenVentas(String fechaIn, String fechaFin) {
        // Validación básica preventora: Si los campos se dejan vacíos, forzamos un rango amplio por defecto
        if (fechaIn == null || fechaIn.trim().isEmpty()) fechaIn = "2000-01-01";
        if (fechaFin == null || fechaFin.trim().isEmpty()) fechaFin = "2099-12-31";
        
        return servicio.obtenerResumenVentasBD(fechaIn, fechaFin);
    }

    /**
     * Solicita la información calculada del producto líder en ventas.
     */
    public String pedirProductoEstrella(String fechaIn, String fechaFin) {
        if (fechaIn == null || fechaIn.trim().isEmpty()) fechaIn = "2000-01-01";
        if (fechaFin == null || fechaFin.trim().isEmpty()) fechaFin = "2099-12-31";
        
        return servicio.obtenerProductoMasVendidoBD(fechaIn, fechaFin);
    }
}