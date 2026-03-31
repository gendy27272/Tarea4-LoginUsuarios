package vista;
 
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import controlador.UsuarioDAO;
import modelo.Usuario;
 
public class Principal extends JFrame {
 
    private JTable tabla;
    private DefaultTableModel modelo;
    private JButton btnActualizar, btnEliminar, btnCerrar;
    private UsuarioDAO dao;
 
    public Principal() {
        setTitle("Usuarios Registrados");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
 
        dao = new UsuarioDAO();
 
        modelo = new DefaultTableModel() {
            // FIX: Hacer la tabla no editable directamente
            public boolean isCellEditable(int row, int column) { return false; }
        };
        tabla = new JTable(modelo);
        modelo.addColumn("ID");
        modelo.addColumn("Usuario");
        modelo.addColumn("Nombre");
        modelo.addColumn("Apellido");
        modelo.addColumn("Teléfono");
        modelo.addColumn("Correo");
 
        actualizarTabla();
 
        JScrollPane scroll = new JScrollPane(tabla);
        add(scroll, BorderLayout.CENTER);
 
        JPanel panelBotones = new JPanel();
        btnActualizar = new JButton("Actualizar");
        btnEliminar   = new JButton("Eliminar");
        btnCerrar     = new JButton("Cerrar Sesión");
 
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnCerrar);
        add(panelBotones, BorderLayout.SOUTH);
 
        btnActualizar.addActionListener(e -> actualizarUsuario());
        btnEliminar.addActionListener(e -> eliminarUsuario());
        btnCerrar.addActionListener(e -> cerrarSesion());
    }
 
    private void actualizarTabla() {
        modelo.setRowCount(0);
        ArrayList<Usuario> lista = dao.listarUsuarios();
        for (Usuario u : lista) {
            modelo.addRow(new Object[]{
                u.getId(), u.getNombreUsuario(), u.getNombre(),
                u.getApellido(), u.getTelefono(), u.getCorreo()
            });
        }
    }
 
    private void actualizarUsuario() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un usuario para actualizar.");
            return;
        }
 
        int    id       = (int)    modelo.getValueAt(fila, 0);
        String usuario  = (String) modelo.getValueAt(fila, 1);
        String nombre   = (String) modelo.getValueAt(fila, 2);
        String apellido = (String) modelo.getValueAt(fila, 3);
        String telefono = (String) modelo.getValueAt(fila, 4);
        String correo   = (String) modelo.getValueAt(fila, 5);
 
        String nuevoNombre = JOptionPane.showInputDialog(this, "Nombre:", nombre);
        if (nuevoNombre == null || nuevoNombre.trim().isEmpty()) return;
 
        String nuevoApellido = JOptionPane.showInputDialog(this, "Apellido:", apellido);
        if (nuevoApellido == null || nuevoApellido.trim().isEmpty()) return;
 
        String nuevoTelefono = JOptionPane.showInputDialog(this, "Teléfono:", telefono);
        if (nuevoTelefono == null || nuevoTelefono.trim().isEmpty()) return;
 
        String nuevoCorreo = JOptionPane.showInputDialog(this, "Correo:", correo);
        if (nuevoCorreo == null || nuevoCorreo.trim().isEmpty()) return;
 
        // FIX: Obtener la contraseña actual del usuario para no borrarla
        String contrasenaActual = dao.obtenerContrasena(id);
 
        Usuario u = new Usuario(id, usuario, nuevoNombre, nuevoApellido, nuevoTelefono, nuevoCorreo, contrasenaActual);
        if (dao.actualizarUsuario(u)) {
            JOptionPane.showMessageDialog(this, "Usuario actualizado correctamente.");
            actualizarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "Error al actualizar usuario.");
        }
    }
 
    private void eliminarUsuario() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un usuario para eliminar.");
            return;
        }
 
        int id = (int) modelo.getValueAt(fila, 0);
        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Desea eliminar este usuario?", "Confirmar", JOptionPane.YES_NO_OPTION);
 
        if (confirm == JOptionPane.YES_OPTION) {
            if (dao.eliminarUsuario(id)) {
                JOptionPane.showMessageDialog(this, "Usuario eliminado correctamente.");
                actualizarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar usuario.");
            }
        }
    }
 
    private void cerrarSesion() {
        new Login().setVisible(true);
        this.dispose();
    }
}
 