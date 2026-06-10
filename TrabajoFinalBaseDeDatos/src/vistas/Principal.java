package vistas;

//import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

// Importaciones de Controladores y DTOs generales
import controladores.AccesoControlador;
import controladores.EmpleadoControlador;
import controladores.ProductoControlador;
import controladores.AlmacenControlador;
import controladores.VentaControlador;
import controladores.InformeControlador; // Nuevo controlador Hito 6
import dto.VentaDTO;
import dto.InformeDTO; // Nuevo DTO Hito 6

public class Principal extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    
    // Componentes Gráficos Pestaña 1
    private JTextField txtNombreEmp, txtDeptEmp;
    private JTextArea txtAreaEmpleados;
    
    // Componentes Gráficos Pestaña 2
    private JTextField txtNomProd, txtPrecioProd, txtStockProd, txtIdAlmacen;
    
    // Componentes Gráficos Pestaña 3
    private JTextField txtPaisFiltro;
    private JTextArea txtAreaStockPais, txtAreaAlmacenesVacios;
    private JLabel lblDatoAlmacenMas;

    // Componentes Gráficos Pestaña 4
    private JTable tablaVentas;
    private DefaultTableModel modeloTablaVentas;

    // Componentes Gráficos Pestaña 5 (Hito 6)
    private JTextField txtFechaInicio;
    private JTextField txtFechaFin;
    private JTable tablaInformes;
    private DefaultTableModel modeloTablaInformes;
    private JLabel lblDatoProdMasVendido;
    private JLabel lblDatoTotalIngresos;

    // Instanciación unificada de Capa Controladora
    private AccesoControlador controllerLogin = new AccesoControlador();
    private EmpleadoControlador controllerEmp = new EmpleadoControlador();
    private ProductoControlador controllerProd = new ProductoControlador();
    private AlmacenControlador controllerAlm = new AlmacenControlador();
    private VentaControlador controllerVenta = new VentaControlador();
    private InformeControlador controllerInforme = new InformeControlador(); // Nuevo controlador

    private String usuarioActivo;

    public Principal(String usuarioLogueado) {
        this.usuarioActivo = usuarioLogueado;
        
        // --- CONFIGURACIÓN ESTRUCTURAL JFRAME ---
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 750, 580); 
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null); 
        
        // --- LOGINS HISTÓRICOS (HITO 1) ---
        JLabel lblInfoAcceso = new JLabel("");
        lblInfoAcceso.setFont(new Font("Times New Roman", Font.BOLD, 14));
        lblInfoAcceso.setBounds(20, 10, 600, 30);
        contentPane.add(lblInfoAcceso);
        
        String horaAcceso = controllerLogin.obtenerUltimoAcceso(usuarioLogueado);
        if (!horaAcceso.isEmpty()) {
            lblInfoAcceso.setText("Usuario activo: " + usuarioLogueado + "   |   Hora de acceso: " + horaAcceso);
        }
        
        // --- PANEL DE PESTAÑAS GENERAL ---
        JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        tabbedPane.setBounds(20, 50, 700, 460);
        contentPane.add(tabbedPane);
        
        // ====================================================================
        // PESTAÑA 1: EMPLEADOS
        // ====================================================================
        JPanel panelP1 = new JPanel(); panelP1.setLayout(null); 
        tabbedPane.addTab("Empleados", null, panelP1, null);
        txtAreaEmpleados = new JTextArea(); txtAreaEmpleados.setEditable(false); 
        JScrollPane scroll1 = new JScrollPane(txtAreaEmpleados); scroll1.setBounds(20, 20, 350, 300); panelP1.add(scroll1);
        actualizarListaEmpleados();
        JLabel lblControles = new JLabel("Controles Admin"); lblControles.setBounds(420, 20, 250, 25); panelP1.add(lblControles);
        txtNombreEmp = new JTextField("Nombre"); txtNombreEmp.setBounds(420, 60, 200, 25); panelP1.add(txtNombreEmp);
        txtDeptEmp = new JTextField("Departamento"); txtDeptEmp.setBounds(420, 100, 200, 25); panelP1.add(txtDeptEmp);
        JButton btnAnadir = new JButton("Añadir"); btnAnadir.setBounds(420, 140, 90, 25);
        btnAnadir.addActionListener(e -> {
            if(controllerEmp.registrarEmpleado(txtNombreEmp.getText(), txtDeptEmp.getText())) actualizarListaEmpleados(); 
        }); panelP1.add(btnAnadir);
        JButton btnEliminar = new JButton("Eliminar"); btnEliminar.setBounds(530, 140, 90, 25);
        btnEliminar.addActionListener(e -> {
            if(controllerEmp.borrarEmpleado(txtNombreEmp.getText())) actualizarListaEmpleados(); 
        }); panelP1.add(btnEliminar);
        if (!usuarioLogueado.equalsIgnoreCase("admin")) {
            lblControles.setVisible(false); txtNombreEmp.setVisible(false); txtDeptEmp.setVisible(false); btnAnadir.setVisible(false); btnEliminar.setVisible(false);
        }

        // --- Pestaña 2 ---
        JPanel panelP2 = new JPanel(); panelP2.setLayout(null); tabbedPane.addTab("Productos", null, panelP2, null);
        JLabel lblTituloProd = new JLabel("AÑADIR PRODUCTO"); lblTituloProd.setBounds(20, 20, 250, 25); panelP2.add(lblTituloProd);
        txtNomProd = new JTextField("Nombre"); txtNomProd.setBounds(20, 60, 180, 25); panelP2.add(txtNomProd);
        txtPrecioProd = new JTextField("Precio"); txtPrecioProd.setBounds(20, 100, 180, 25); panelP2.add(txtPrecioProd);
        txtStockProd = new JTextField("Stock"); txtStockProd.setBounds(20, 140, 180, 25); panelP2.add(txtStockProd);
        txtIdAlmacen = new JTextField("ID Almacén"); txtIdAlmacen.setBounds(20, 180, 180, 25); panelP2.add(txtIdAlmacen);
        JButton btnAnadirProd = new JButton("Guardar"); btnAnadirProd.setBounds(20, 220, 180, 30);
        btnAnadirProd.addActionListener(e -> {
            try {
                String msj = controllerProd.registrarProducto(txtNomProd.getText(), Double.parseDouble(txtPrecioProd.getText()), Integer.parseInt(txtStockProd.getText()), Integer.parseInt(txtIdAlmacen.getText()));
                JOptionPane.showMessageDialog(null, msj); actualizarAnaliticaAlmacenes();
            } catch (Exception ex) { JOptionPane.showMessageDialog(null, "Error numérico."); }
        }); panelP2.add(btnAnadirProd);
        JButton btnDescuento = new JButton("Aplicar Descuentos"); btnDescuento.setBounds(350, 60, 180, 40);
        btnDescuento.addActionListener(e -> {
            String input = JOptionPane.showInputDialog("Porcentaje:");
            if (input != null) try { JOptionPane.showMessageDialog(null, controllerProd.procesarDescuento(Double.parseDouble(input))); } catch (Exception ex) {}
        }); panelP2.add(btnDescuento);

        // --- Pestaña 3 ---
        JPanel panelP3 = new JPanel(); panelP3.setLayout(null); tabbedPane.addTab("Almacenes", null, panelP3, null);
        JLabel lblPais = new JLabel("País:"); lblPais.setBounds(20, 20, 50, 25); panelP3.add(lblPais);
        txtPaisFiltro = new JTextField("España"); txtPaisFiltro.setBounds(70, 20, 130, 25); panelP3.add(txtPaisFiltro);
        txtAreaStockPais = new JTextArea(); txtAreaStockPais.setEditable(false);
        JScrollPane scroll2 = new JScrollPane(txtAreaStockPais); scroll2.setBounds(20, 60, 310, 220); panelP3.add(scroll2);
        lblDatoAlmacenMas = new JLabel(""); lblDatoAlmacenMas.setBounds(20, 325, 310, 20); panelP3.add(lblDatoAlmacenMas);
        txtAreaAlmacenesVacios = new JTextArea(); txtAreaAlmacenesVacios.setEditable(false);
        JScrollPane scroll3 = new JScrollPane(txtAreaAlmacenesVacios); scroll3.setBounds(360, 60, 310, 220); panelP3.add(scroll3);
        JButton btnFiltrarPais = new JButton("Filtrar"); btnFiltrarPais.setBounds(210, 20, 100, 25);
        btnFiltrarPais.addActionListener(e -> actualizarAnaliticaAlmacenes()); panelP3.add(btnFiltrarPais);
        actualizarAnaliticaAlmacenes();

        // --- Pestaña 4 ---
        JPanel panelP4 = new JPanel(); panelP4.setLayout(null); tabbedPane.addTab("Ventas", null, panelP4, null);
        JButton btnRealizarVenta = new JButton("REALIZAR VENTA"); btnRealizarVenta.setBounds(250, 20, 200, 40);
        btnRealizarVenta.addActionListener(e -> {
            JTextField fProd = new JTextField(); JTextField fAlm = new JTextField(); JTextField fCant = new JTextField();
            Object[] form = {"ID Producto:", fProd, "ID Almacén:", fAlm, "Cantidad:", fCant};
            if (JOptionPane.showConfirmDialog(null, form, "Venta", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                try {
                    JOptionPane.showMessageDialog(null, controllerVenta.registrarVenta(Integer.parseInt(fProd.getText()), Integer.parseInt(fAlm.getText()), Integer.parseInt(fCant.getText()), usuarioActivo));
                    actualizarTablaVentas(); actualizarAnaliticaAlmacenes();
                } catch (Exception ex) { JOptionPane.showMessageDialog(null, "Error de datos."); }
            }
        }); panelP4.add(btnRealizarVenta);
        String[] colV = {"Producto", "Almacén", "Cantidad", "Fecha", "Usuario"};
        modeloTablaVentas = new DefaultTableModel(colV, 0); tablaVentas = new JTable(modeloTablaVentas);
        JScrollPane scrollV = new JScrollPane(tablaVentas); scrollV.setBounds(20, 100, 650, 280); panelP4.add(scrollV);
        actualizarTablaVentas();

        // ====================================================================
        // PESTAÑA 5: INFORMES CORPORATIVOS (HITO 6)
        // ====================================================================
        JPanel panelPestaña5 = new JPanel();
        panelPestaña5.setLayout(null);
        tabbedPane.addTab("Informes (Hito 6)", null, panelPestaña5, null);
        
        // Componentes visuales de filtrado por rango de fechas
        JLabel lblDesde = new JLabel("Desde (AAAA-MM-DD):");
        lblDesde.setBounds(20, 20, 140, 25);
        panelPestaña5.add(lblDesde);
        
        txtFechaInicio = new JTextField("2026-01-01"); // Rango inicial sugerido
        txtFechaInicio.setBounds(160, 20, 100, 25);
        panelPestaña5.add(txtFechaInicio);
        
        JLabel lblHasta = new JLabel("Hasta (AAAA-MM-DD):");
        lblHasta.setBounds(280, 20, 140, 25);
        panelPestaña5.add(lblHasta);
        
        txtFechaFin = new JTextField("2026-12-31");
        txtFechaFin.setBounds(420, 20, 100, 25);
        panelPestaña5.add(txtFechaFin);
        
        // Botón ejecutor de la agregación de informes
        JButton btnGenerarInforme = new JButton("Filtrar");
        btnGenerarInforme.setBounds(540, 20, 110, 25);
        panelPestaña5.add(btnGenerarInforme);
        
        // --- DISEÑO DEL JTABLE DE RESUMEN ---
        String[] columnasInforme = {"Nombre Producto", "Cantidad Total Vendida", "Total Generado"};
        modeloTablaInformes = new DefaultTableModel(columnasInforme, 0);
        tablaInformes = new JTable(modeloTablaInformes);
        
        JScrollPane scrollInforme = new JScrollPane(tablaInformes);
        scrollInforme.setBounds(20, 60, 650, 240);
        panelPestaña5.add(scrollInforme);
        
        // --- JLABELS EXIGIDOS PARA MÉTRICAS ---
        JLabel lblProdMas = new JLabel("Producto más vendido:");
        lblProdMas.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblProdMas.setBounds(20, 315, 200, 20);
        panelPestaña5.add(lblProdMas);
        
        lblDatoProdMasVendido = new JLabel("-");
        lblDatoProdMasVendido.setFont(new Font("Tahoma", Font.PLAIN, 12));
        lblDatoProdMasVendido.setBounds(220, 315, 400, 20);
        panelPestaña5.add(lblDatoProdMasVendido);
        
        JLabel lblIngresos = new JLabel("Total de ingresos:");
        lblIngresos.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblIngresos.setBounds(20, 345, 200, 20);
        panelPestaña5.add(lblIngresos);
        
        lblDatoTotalIngresos = new JLabel("0.00 €");
        lblDatoTotalIngresos.setFont(new Font("Tahoma", Font.PLAIN, 12));
        lblDatoTotalIngresos.setBounds(220, 345, 400, 20);
        panelPestaña5.add(lblDatoTotalIngresos);
        
        // Evento que actualiza el JTable y las etiquetas acumuladas
        btnGenerarInforme.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                actualizarFestañaInformes();
            }
        });
        
        // Carga inicial automática de datos en la Pestaña 5
        actualizarFestañaInformes();
    }
    
    // ====================================================================
    // MÉTODOS DE ACTUALIZACIÓN VISUAL
    // ====================================================================
    
    private void actualizarListaEmpleados() {
        txtAreaEmpleados.setText(controllerEmp.obtenerTextoEmpleados());
    }
    
    private void actualizarAnaliticaAlmacenes() {
        String pais = txtPaisFiltro.getText();
        txtAreaStockPais.setText(controllerAlm.procesarStockPorPais(pais));
        lblDatoAlmacenMas.setText(controllerAlm.procesarAlmacenMasUnidades(pais));
        txtAreaAlmacenesVacios.setText(controllerAlm.procesarAlmacenesVacios());
    }
    
    private void actualizarTablaVentas() {
        modeloTablaVentas.setRowCount(0);
        ArrayList<VentaDTO> lista = controllerVenta.pedirHistorial();
        for (VentaDTO v : lista) {
            Object[] fila = {v.getNombreProducto(), v.getNombreAlmacen(), v.getCantidad(), v.getFechaVenta(), v.getUsuario()};
            modeloTablaVentas.addRow(fila);
        }
    }

    /**
     * HITO 6: Refresca el JTable de Informes y calcula los acumulados financieros.
     */
    private void actualizarFestañaInformes() {
        // 1. Extraemos el rango temporal
        String inicio = txtFechaInicio.getText();
        String fin = txtFechaFin.getText();
        
        // 2. Limpiamos las líneas previas del JTable
        modeloTablaInformes.setRowCount(0);
        
        // 3. Solicitamos la lista agregada al controlador
        ArrayList<InformeDTO> lista = controllerInforme.pedirResumenVentas(inicio, fin);
        
        double ingresosAcumulados = 0;
        
        // 4. Volcamos los datos en la tabla y sumamos los ingresos totales de forma dinámica
        for (InformeDTO i : lista) {
            Object[] fila = {
                i.getNombreProducto(),
                i.getCantidadTotal() + " unidades",
                i.getTotalGenerado() + " €"
            };
            modeloTablaInformes.addRow(fila);
            ingresosAcumulados += i.getTotalGenerado();
        }
        
        // 5. Modificamos los JLabels dinámicos solicitados con los resultados directos
        lblDatoTotalIngresos.setText(ingresosAcumulados + " €");
        lblDatoProdMasVendido.setText(controllerInforme.pedirProductoEstrella(inicio, fin));
    }
}