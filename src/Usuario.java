public class Usuario {private int id;
    private String correo;
    private String nombre;
    private String direccion;
    private String telefono;
    private String rol;

    // Constructor
    public Usuario(int id, String correo, String nombre, String direccion, String telefono, String rol) {
        this.id = id;
        this.correo = correo;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.rol = rol;
    }
}