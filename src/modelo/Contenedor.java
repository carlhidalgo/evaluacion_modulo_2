package modelo;

import java.util.ArrayList;
import java.util.List;

public class Contenedor {
    private final List<Asesoria> usuarios;
    private final List<Capacitacion> capacitaciones;

    public Contenedor() {
        usuarios = new ArrayList<>();
        capacitaciones = new ArrayList<>();
    }

    public void almacenarCliente(Cliente cliente) {
        if (cliente == null) throw new IllegalArgumentException("Cliente nulo no permitido");
        if (existeUsuarioRun(cliente.getRun())) {
            throw new IllegalArgumentException("Ya existe un usuario con RUN: " + cliente.getRun());
        }
        usuarios.add(cliente);
    }

    public void almacenarProfesional(Profesional profesional) {
        if (profesional == null) throw new IllegalArgumentException("Profesional nulo no permitido");
        if (existeUsuarioRun(profesional.getRun())) {
            throw new IllegalArgumentException("Ya existe un usuario con RUN: " + profesional.getRun());
        }
        usuarios.add(profesional);
    }

    public void almacenarAdministrativo(Administrativo administrativo) {
        if (administrativo == null) throw new IllegalArgumentException("Administrativo nulo no permitido");
        if (existeUsuarioRun(administrativo.getRun())) {
            throw new IllegalArgumentException("Ya existe un usuario con RUN: " + administrativo.getRun());
        }
        usuarios.add(administrativo);
    }

    public void almacenarCapacitacion(Capacitacion capacitacion) {
        if (capacitacion == null) throw new IllegalArgumentException("Capacitación nula no permitida");
        if (existeCapacitacionIdentificador(capacitacion.getIdentificador())) {
            throw new IllegalArgumentException("Ya existe una capacitación con identificador: " + capacitacion.getIdentificador());
        }
        capacitaciones.add(capacitacion);
    }

    public boolean eliminarUsuarioPorRun(int run) {
        return usuarios.removeIf(u -> {
            if (u instanceof Usuario) {
                return ((Usuario) u).getRun() == run;
            }
            return false;
        });
    }

    public void listarUsuarios() {
        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios almacenados.");
            return;
        }
        for (Asesoria usuario : usuarios) {
            String tipo = "Usuario";
            if (usuario instanceof Cliente) tipo = "Cliente";
            else if (usuario instanceof Profesional) tipo = "Profesional";
            else if (usuario instanceof Administrativo) tipo = "Administrativo";
            System.out.println("[" + tipo + "] " + usuario);
        }
    }

    public void listarUsuariosPorTipo(String tipo) {
        boolean any = false;
        for (Asesoria usuario : usuarios) {
            switch (tipo.toLowerCase()) {
                case "cliente":
                    if (usuario instanceof Cliente) { System.out.println(usuario); any = true; }
                    break;
                case "profesional":
                    if (usuario instanceof Profesional) { System.out.println(usuario); any = true; }
                    break;
                case "administrativo":
                    if (usuario instanceof Administrativo) { System.out.println(usuario); any = true; }
                    break;
                default:
                    // invalid type handled by caller
            }
        }
        if (!any) System.out.println("No hay usuarios del tipo especificado: " + tipo);
    }

    public void listarCapacitaciones() {
        if (capacitaciones.isEmpty()) {
            System.out.println("No hay capacitaciones registradas.");
            return;
        }
        for (Capacitacion c : capacitaciones) {
            System.out.println(c);
            // Buscar cliente asociado
            boolean found = false;
            for (Asesoria usuario : usuarios) {
                if (usuario instanceof Cliente && ((Cliente) usuario).getRut() == c.getRutCliente()) {
                    System.out.println("Cliente asociado: " + ((Cliente) usuario).obtenerNombre());
                    found = true;
                    break;
                }
            }
            if (!found) System.out.println("Cliente asociado: No encontrado (RUT: " + c.getRutCliente() + ")");
        }
    }

    // Helper methods
    public boolean existeUsuarioRun(int run) {
        for (Asesoria usuario : usuarios) {
            if (usuario instanceof Usuario && ((Usuario) usuario).getRun() == run) return true;
        }
        return false;
    }

    public boolean existeCapacitacionIdentificador(int id) {
        for (Capacitacion c : capacitaciones) if (c.getIdentificador() == id) return true;
        return false;
    }
}
