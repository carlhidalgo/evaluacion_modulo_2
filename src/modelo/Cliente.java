package modelo;

public class Cliente extends Usuario {
    private int rut;
    private String nombres;
    private String apellidos;
    private String telefono;
    private String afp;
    private int sistemaSalud; // 1: Fonasa, 2: Isapre
    private String direccion;
    private String comuna;
    private int edad;

    public Cliente() {
        super();
        this.rut = 0;
        this.nombres = "";
        this.apellidos = "";
        this.telefono = "";
        this.afp = "";
        this.sistemaSalud = 1;
        this.direccion = "";
        this.comuna = "";
        this.edad = 0;
    }

    public Cliente(String nombre, java.util.Date fechaNacimiento, int run, int rut, String nombres, String apellidos, String telefono, String afp, int sistemaSalud, String direccion, String comuna, int edad) {
        super(nombre, fechaNacimiento, run);
        setRut(rut);
        setNombres(nombres);
        setApellidos(apellidos);
        setTelefono(telefono);
        setAfp(afp);
        setSistemaSalud(sistemaSalud);
        setDireccion(direccion);
        setComuna(comuna);
        setEdad(edad);
    }

    public int getRut() { return rut; }
    public void setRut(int rut) {
        if (rut > 0 && rut < 99999999) this.rut = rut;
        else throw new IllegalArgumentException("RUT debe ser menor a 99.999.999");
    }
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) {
        if (nombres != null && nombres.length() >= 5 && nombres.length() <= 30) this.nombres = nombres;
        else throw new IllegalArgumentException("Nombres debe tener entre 5 y 30 caracteres");
    }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) {
        if (apellidos != null && apellidos.length() >= 5 && apellidos.length() <= 30) this.apellidos = apellidos;
        else throw new IllegalArgumentException("Apellidos debe tener entre 5 y 30 caracteres");
    }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) {
        if (telefono != null && !telefono.isEmpty()) this.telefono = telefono;
        else throw new IllegalArgumentException("Teléfono obligatorio");
    }
    public String getAfp() { return afp; }
    public void setAfp(String afp) {
        if (afp != null && afp.length() >= 4 && afp.length() <= 30) this.afp = afp;
        else throw new IllegalArgumentException("AFP debe tener entre 4 y 30 caracteres");
    }
    public int getSistemaSalud() { return sistemaSalud; }
    public void setSistemaSalud(int sistemaSalud) {
        if (sistemaSalud == 1 || sistemaSalud == 2) this.sistemaSalud = sistemaSalud;
        else throw new IllegalArgumentException("Sistema de salud debe ser 1 (Fonasa) o 2 (Isapre)");
    }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) {
        if (direccion != null && direccion.length() <= 70) this.direccion = direccion;
        else throw new IllegalArgumentException("Dirección máximo 70 caracteres");
    }
    public String getComuna() { return comuna; }
    public void setComuna(String comuna) {
        if (comuna != null && comuna.length() <= 50) this.comuna = comuna;
        else throw new IllegalArgumentException("Comuna máximo 50 caracteres");
    }
    public int getEdad() { return edad; }
    public void setEdad(int edad) {
        if (edad >= 0 && edad < 150) this.edad = edad;
        else throw new IllegalArgumentException("Edad debe ser mayor o igual a 0 y menor a 150");
    }

    public String obtenerNombre() {
        return nombres + " " + apellidos;
    }

    public String obtenerSistemaSalud() {
        return sistemaSalud == 1 ? "Fonasa" : "Isapre";
    }

    @Override
    public void analizarUsuario() {
        super.analizarUsuario();
        System.out.println("Dirección: " + direccion);
        System.out.println("Comuna: " + comuna);
    }

    @Override
    public String toString() {
        return "Cliente{rut=" + rut + ", nombres='" + nombres + "', apellidos='" + apellidos + "', telefono='" + telefono + "', afp='" + afp + "', sistemaSalud=" + obtenerSistemaSalud() + ", direccion='" + direccion + "', comuna='" + comuna + "', edad=" + edad + "}";
    }
}
