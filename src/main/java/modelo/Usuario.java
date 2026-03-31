package modelo;

public class Usuario {
    private int id;
    private String username;
    private String nombre;
    private String apellido;
    private String telefono;
    private String correo;
    private String password;

    // Constructor con id
    public Usuario(int id, String username, String nombre, String apellido, String telefono, String correo, String password) {
        this.id = id;
        this.username = username;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.correo = correo;
        this.password = password;
    }

    // Constructor sin id (para registrar)
    public Usuario(String username, String nombre, String apellido, String telefono, String correo, String password) {
        this(0, username, nombre, apellido, telefono, correo, password);
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombreUsuario() { return username; }
    public void setNombreUsuario(String username) { this.username = username; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getContrasena() { return password; }
    public void setContrasena(String password) { this.password = password; }
}