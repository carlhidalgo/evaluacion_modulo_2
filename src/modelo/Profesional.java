package modelo;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Profesional extends Usuario {
    private String titulo;
    private Date fechaIngreso;

    public Profesional() {
        super();
        this.titulo = "";
        this.fechaIngreso = new Date();
    }

    public Profesional(String nombre, Date fechaNacimiento, int run, String titulo, Date fechaIngreso) {
        super(nombre, fechaNacimiento, run);
        setTitulo(titulo);
        setFechaIngreso(fechaIngreso);
    }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) {
        if (titulo != null && titulo.length() >= 10 && titulo.length() <= 50) this.titulo = titulo;
        else throw new IllegalArgumentException("Título debe tener entre 10 y 50 caracteres");
    }
    public Date getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(Date fechaIngreso) {
        if (fechaIngreso != null) this.fechaIngreso = fechaIngreso;
        else throw new IllegalArgumentException("Fecha de ingreso obligatoria");
    }

    @Override
    public void analizarUsuario() {
        super.analizarUsuario();
        System.out.println("Título: " + titulo);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("Fecha de ingreso: " + sdf.format(fechaIngreso));
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        return "Profesional{titulo='" + titulo + "', fechaIngreso='" + sdf.format(fechaIngreso) + "'}";
    }
}
