package modelo;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Usuario implements Asesoria {
    private String nombre;
    private Date fechaNacimiento;
    private int run;

    public Usuario() {
        this.nombre = "";
        this.fechaNacimiento = new Date();
        this.run = 0;
    }

    public Usuario(String nombre, Date fechaNacimiento, int run) {
        setNombre(nombre);
        setFechaNacimiento(fechaNacimiento);
        setRun(run);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null && nombre.length() >= 10 && nombre.length() <= 50) {
            this.nombre = nombre;
        } else {
            throw new IllegalArgumentException("Nombre debe tener entre 10 y 50 caracteres");
        }
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        if (fechaNacimiento != null) {
            this.fechaNacimiento = fechaNacimiento;
        } else {
            throw new IllegalArgumentException("Fecha de nacimiento obligatoria");
        }
    }

    public int getRun() {
        return run;
    }

    public void setRun(int run) {
        if (run > 0 && run < 99999999) {
            this.run = run;
        } else {
            throw new IllegalArgumentException("RUN debe ser menor a 99.999.999");
        }
    }

    public String mostrarEdad() {
        // Calcula la edad en años
        Date hoy = new Date();
        long edadMs = hoy.getTime() - fechaNacimiento.getTime();
        int edad = (int) (edadMs / (1000L * 60 * 60 * 24 * 365));
        return "El usuario tiene " + edad + " años";
    }

    @Override
    public void analizarUsuario() {
        System.out.println("Nombre: " + nombre);
        System.out.println("RUN: " + run);
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        return "Usuario{nombre='" + nombre + "', fechaNacimiento='" + sdf.format(fechaNacimiento) + "', run=" + run + "}";
    }
}
