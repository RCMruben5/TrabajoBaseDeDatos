package controladores;

import java.util.ArrayList;
import dto.EmpleadoDTO;
import servicios.EmpleadoServicios;

public class EmpleadoControlador {
    
    // Instanciamos el servicio que contiene las consultas SQL
    private EmpleadoServicios servicio = new EmpleadoServicios();

    // Llama al servicio para obtener la lista, pero formatea el texto 
    // para que se muestre directamente en el panel de texto de la vista
    public String obtenerTextoEmpleados() {
        ArrayList<String> lista = servicio.obtenerTop10Empleados();
        String textoFinal = "--- TOP 10 EMPLEADOS ---\n\n";
        
        // Bucle que recorre la lista y añade saltos de línea (\n)
        for (String emp : lista) {
            textoFinal += emp + "\n";
        }
        
        return textoFinal;
    }

    // Llama al servicio para añadir, pasándole los datos empaquetados en un DTO
    public boolean registrarEmpleado(String nombre, String departamento) {
        EmpleadoDTO dto = new EmpleadoDTO(nombre, departamento);
        return servicio.anadirEmpleado(dto);
    }

    // Llama al servicio para eliminar pasándole solo el nombre
    public boolean borrarEmpleado(String nombre) {
        return servicio.eliminarEmpleado(nombre);
    }
}