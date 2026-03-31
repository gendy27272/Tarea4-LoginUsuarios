package vista;
 
import javax.swing.*;
import java.awt.event.*;
import controlador.UsuarioDAO;
 
public class Login extends JFrame {
 
    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JButton btnIniciar;
    private JButton btnRegistrarse;
 
    public Login() {
        setTitle("Login");
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);
 
        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(20, 20, 100, 25);
        add(lblUsuario);
 
        txtUsuario = new JTextField();
        txtUsuario.setBounds(120, 20, 180, 25);
        add(txtUsuario);
 
        JLabel lblContrasena = new JLabel("Contraseña:");
        lblContrasena.setBounds(20, 60, 100, 25);
        add(lblContrasena);
 
        txtContrasena = new JPasswordField();
        txtContrasena.setBounds(120, 60, 180, 25);
        add(txtContrasena);
 
        btnIniciar = new JButton("Iniciar Sesión");
        btnIniciar.setBounds(50, 110, 120, 30);
        add(btnIniciar);
 
        btnRegistrarse = new JButton("Registrarse");
        btnRegistrarse.setBounds(180, 110, 120, 30);
        add(btnRegistrarse);
 
        // FIX: Validar campos y abrir ventana Principal al iniciar sesión
        btnIniciar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String usuario   = txtUsuario.getText().trim();
                String contrasena = new String(txtContrasena.getPassword());
 
                if (usuario.isEmpty() || contrasena.isEmpty()) {
                    JOptionPane.showMessageDialog(Login.this,
                        "Debe ingresar su usuario y contraseña. Si no está registrado debe registrarse.");
                    return;
                }
 
                UsuarioDAO dao = new UsuarioDAO();
                if (dao.validarLogin(usuario, contrasena)) {
                    // FIX: Abrir la ventana Principal y cerrar Login
                    new Principal().setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(Login.this, "Usuario o contraseña incorrectos.");
                }
            }
        });
 
        btnRegistrarse.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new Registro().setVisible(true);
                dispose();
            }
        });
    }
}
 