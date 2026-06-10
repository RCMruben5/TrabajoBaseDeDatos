package controladores;

import java.util.ArrayList;
import servicios.AlmacenServicios;

public class AlmacenControlador {

    // Instanciamos el servicio correspondiente
    private AlmacenServicios servicio = new AlmacenServicios();

    /**
     * Procesa la lista de stock por país y construye el bloque de texto
     * estructurado para el panel de texto.
     */
    public String procesarStockPorPais(String pais) {
        if (pais == null || pais.trim().isEmpty()) {
            return "Por favor, introduce un país válido.";
        }

        ArrayList<String> lista = servicio.obtenerStockTotalPorPais(pais);
        
        if (lista.isEmpty()) {
            return "No se encontraron productos o stock para el país: " + pais;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("--- REPORTE DE STOCK: ").append(pais.toUpperCase()).append(" ---\n\n");
        for (String item : lista) {
            sb.append(item).append("\n");
        }
        return sb.toString();
    }

    /**
     * Obtiene de forma directa la información del almacén con más stock.
     */
    public String procesarAlmacenMasUnidades(String pais) {
        if (pais == null || pais.trim().isEmpty()) {
            return "Sin datos";
        }
        return servicio.obtenerAlmacenMasUnidadesPorPais(pais);
    }

    /**
     * Construye la lista de almacenes inactivos/vacíos para el reporte visual de la pestaña.
     */
    public String procesarAlmacenesVacios() {
        ArrayList<String> lista = servicio.obtenerAlmacenesSinProductos();
        
        if (lista.isEmpty()) {
            return "Todos los almacenes tienen al menos un producto asignado.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("--- ALMACENES SIN PRODUCTOS ---\n\n");
        for (String alm : lista) {
            sb.append("• ").append(alm).append("\n");
        }
        return sb.toString();
    }
}