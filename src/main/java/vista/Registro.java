package vista;
 
import javax.swing.*;
import java.awt.event.*;
import controlador.UsuarioDAO;
import modelo.Usuario;
 
public class Registro extends JFrame {
 
    private JTextField txtNombreUsuario;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtTelefono;
    private JTextField txtCorreo;
    private JPasswordField txtContrasena;
    private JPasswordField txtConfirmarContrasena;
    private JButton btnRegistrar;
    private JButton btnVolver;
 
    public Registro() {
        setTitle("Registro de Usuario");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // FIX: no cerrar toda la app
        setLayout(null);
        setLocationRelativeTo(null);
 
        JLabel lblNombreUsuario = new JLabel("Nombre de Usuario:");
        lblNombreUsuario.setBounds(20, 20, 130, 25);
        add(lblNombreUsuario);
 
        txtNombreUsuario = new JTextField();
        txtNombreUsuario.setBounds(160, 20, 190, 25);
        add(txtNombreUsuario);
 
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 60, 130, 25);
        add(lblNombre);
 
        txtNombre = new JTextField();
        txtNombre.setBounds(160, 60, 190, 25);
        add(txtNombre);
 
        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(20, 100, 130, 25);
        add(lblApellido);
 
        txtApellido = new JTextField();
        txtApellido.setBounds(160, 100, 190, 25);
        add(txtApellido);
 
        JLabel lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setBounds(20, 140, 130, 25);
        add(lblTelefono);
 
        txtTelefono = new JTextField();
        txtTelefono.setBounds(160, 140, 190, 25);
        add(txtTelefono);
 
        JLabel lblCorreo = new JLabel("Correo:");
        lblCorreo.setBounds(20, 180, 130, 25);
        add(lblCorreo);
 
        txtCorreo = new JTextField();
        txtCorreo.setBounds(160, 180, 190, 25);
        add(txtCorreo);
 
        JLabel lblContrasena = new JLabel("Contraseña:");
        lblContrasena.setBounds(20, 220, 130, 25);
        add(lblContrasena);
 
        txtContrasena = new JPasswordField();
        txtContrasena.setBounds(160, 220, 190, 25);
        add(txtContrasena);
 
        JLabel lblConfirmar = new JLabel("Confirmar Contraseña:");
        lblConfirmar.setBounds(20, 260, 150, 25);
        add(lblConfirmar);
 
        txtConfirmarContrasena = new JPasswordField();
        txtConfirmarContrasena.setBounds(170, 260, 180, 25);
        add(txtConfirmarContrasena);
 
        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(50, 310, 120, 30);
        add(btnRegistrar);
 
        btnVolver = new JButton("Volver");
        btnVolver.setBounds(200, 310, 120, 30);
        add(btnVolver);
 
        // ✅ ActionListener con validación completa
        btnRegistrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String nombreUsuario = txtNombreUsuario.getText().trim();
                    String nombre        = txtNombre.getText().trim();
                    String apellido      = txtApellido.getText().trim();
                    String telefono      = txtTelefono.getText().trim();
                    String correo        = txtCorreo.getText().trim();
                    String contrasena    = new String(txtContrasena.getPassword());
                    String confirmar     = new String(txtConfirmarContrasena.getPassword());
 
                    // FIX: Validar campos obligatorios uno por uno
                    if (nombreUsuario.isEmpty()) {
                        JOptionPane.showMessageDialog(Registro.this, "El campo 'Nombre de Usuario' es obligatorio.");
                        return;
                    }
                    if (nombre.isEmpty()) {
                        JOptionPane.showMessageDialog(Registro.this, "El campo 'Nombre' es obligatorio.");
                        return;
                    }
                    if (apellido.isEmpty()) {
                        JOptionPane.showMessageDialog(Registro.this, "El campo 'Apellido' es obligatorio.");
                        return;
                    }
                    if (telefono.isEmpty()) {
                        JOptionPane.showMessageDialog(Registro.this, "El campo 'Teléfono' es obligatorio.");
                        return;
                    }
                    if (correo.isEmpty()) {
                        JOptionPane.showMessageDialog(Registro.this, "El campo 'Correo' es obligatorio.");
                        return;
                    }
                    if (contrasena.isEmpty()) {
                        JOptionPane.showMessageDialog(Registro.this, "El campo 'Contraseña' es obligatorio.");
                        return;
                    }
                    if (confirmar.isEmpty()) {
                        JOptionPane.showMessageDialog(Registro.this, "Debe confirmar la contraseña.");
                        return;
                    }
 
                    // FIX: Validar que contraseñas coincidan
                    if (!contrasena.equals(confirmar)) {
                        JOptionPane.showMessageDialog(Registro.this, "Las contraseñas no coinciden.");
                        return;
                    }
 
                    UsuarioDAO dao = new UsuarioDAO();
                    Usuario u = new Usuario(nombreUsuario, nombre, apellido, telefono, correo, contrasena);
                    boolean exito = dao.registrarUsuario(u);
 
                    if (exito) {
                        JOptionPane.showMessageDialog(Registro.this, "Usuario registrado con éxito.");
                        // Limpiar campos
                        txtNombreUsuario.setText("");
                        txtNombre.setText("");
                        txtApellido.setText("");
                        txtTelefono.setText("");
                        txtCorreo.setText("");
                        txtContrasena.setText("");
                        txtConfirmarContrasena.setText("");
                    } else {
                        JOptionPane.showMessageDialog(Registro.this, "Error al registrar usuario. Verifique que el nombre de usuario no esté en uso.");
                    }
 
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(Registro.this, "Ocurrió un error: " + ex.getMessage());
                }
            }
        });
 
        // FIX: Al volver, reabrir el Login
        btnVolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new Login().setVisible(true);
                dispose();
            }
        });
    }
}
 