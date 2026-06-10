package dto;

public class VentaDTO {
    
    private String nombreProducto;
    private String nombreAlmacen; // NUEVO: Para diferenciar por almacén en el histórico
    private int cantidad;
    private String fechaVenta;
    private String usuario;

    public VentaDTO(String nombreProducto, String nombreAlmacen, int cantidad, String fechaVenta, String usuario) {
        this.nombreProducto = nombreProducto;
        this.nombreAlmacen = nombreAlmacen;
        this.cantidad = cantidad;
        this.fechaVenta = fechaVenta;
        this.usuario = usuario;
    }

    public String getNombreProducto() { return nombreProducto; }
    public String getNombreAlmacen() { return nombreAlmacen; }
    public int getCantidad() { return cantidad; }
    public String getFechaVenta() { return fechaVenta; }
    public String getUsuario() { return usuario; }
}