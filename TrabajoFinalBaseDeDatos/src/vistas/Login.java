package vistas;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

// Importamos el controlador
import controladores.AccesoControlador;

public class Login extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtUsuario;
    private JTextField txtContrasea;
    private int intentos = 0; 
    
    // Instanciamos nuestro controlador
    private AccesoControlador controller = new AccesoControlador();

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Login frame = new Login();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public Login() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 350);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        JPanel panel = new JPanel();
        panel.setBounds(10, 10, 460, 290);
        contentPane.add(panel);
        panel.setLayout(null);
        
        JLabel lblTitulo = new JLabel("INICIO DE SESIÓN");
        lblTitulo.setFont(new Font("Times New Roman", Font.PLAIN, 30));
        lblTitulo.setBounds(100, 30, 280, 40);
        panel.add(lblTitulo);
        
        txtUsuario = new JTextField();
        txtUsuario.setText("Usuario");
        txtUsuario.setBounds(150, 100, 150, 25);
        panel.add(txtUsuario);
        txtUsuario.setColumns(10);
        
        txtContrasea = new JTextField();
        txtContrasea.setText("Contraseña");
        txtContrasea.setBounds(150, 150, 150, 25);
        panel.add(txtContrasea);
        txtContrasea.setColumns(10);
        
        JButton btnAcceder = new JButton("Acceder");
        btnAcceder.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                
                if (intentos >= 3) {
                    javax.swing.JOptionPane.showMessageDialog(null, "Límite superado. Reinicie la interfaz.");
                    return; 
                }
                
                String usuario = txtUsuario.getText();
                String contrasena = txtContrasea.getText();
                
                // DELEGAMOS LA LÓGICA AL CONTROLADOR
                boolean exito = controller.procesarLogin(usuario, contrasena);
                
                if (exito) {
                    javax.swing.JOptionPane.showMessageDialog(null, "¡Acceso concedido!");
                    Principal app = new Principal(usuario);
                    app.setVisible(true);
                    dispose(); 
                } else {
                    intentos++;
                    if (intentos >= 3) {
                        javax.swing.JOptionPane.showMessageDialog(null, "Límite de intentos alcanzado. Interfaz bloqueada.");
                        btnAcceder.setEnabled(false); 
                    } else {
                        javax.swing.JOptionPane.showMessageDialog(null, "Datos incorrectos. Intento " + intentos + " de 3.");
                    }
                }
            }
        });
        btnAcceder.setBounds(180, 210, 100, 25);
        panel.add(btnAcceder);
    }
}