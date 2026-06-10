package dto;

// Clase DTO para transportar los datos del empleado
public class EmpleadoDTO {
    
    // Atributos privados del empleado
    private String nombre;
    private String departamento;

    // Constructor que inicializa el DTO con el nombre y el departamento
    public EmpleadoDTO(String nombre, String departamento) {
        this.nombre = nombre;
        this.departamento = departamento;
    }

    // Método para obtener el nombre del empleado
    public String getNombre() { 
        return nombre; 
    }

    // Método para obtener el departamento del empleado
    public String getDepartamento() { 
        return departamento; 
    }
}