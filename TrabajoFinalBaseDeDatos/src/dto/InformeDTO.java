package dto;

// Clase DTO (Data Transfer Object) para empaquetar el resumen de ventas de un producto
public class InformeDTO {
    
    // Atributos privados que exige el hito para el JTable
    private String nombreProducto;
    private int cantidadTotal;
    private double totalGenerado;

    // Constructor completo para inicializar los datos agregados
    public InformeDTO(String nombreProducto, int cantidadTotal, double totalGenerado) {
        this.nombreProducto = nombreProducto;
        this.cantidadTotal = cantidadTotal;
        this.totalGenerado = totalGenerado;
    }

    // Métodos Getters para permitir al modelo de la tabla leer la información
    public String getNombreProducto() { return nombreProducto; }
    public int getCantidadTotal() { return cantidadTotal; }
    public double getTotalGenerado() { return totalGenerado; }
}
