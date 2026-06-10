package dto;

// Clase DTO para mover los datos de los productos entre capas
public class ProductoDTO {
    
    // Atributos del producto
    private String nombre;
    private double precio;
    private int stock;
    private int idAlmacen;

    // Constructor para inicializar todos los datos cuando lo creamos
    public ProductoDTO(String nombre, double precio, int stock, int idAlmacen) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.idAlmacen = idAlmacen;
    }

    // Métodos Getters para poder leer los valores desde otras clases
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }
    public int getIdAlmacen() { return idAlmacen; }
}