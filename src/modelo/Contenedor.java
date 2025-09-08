package modelo;

import java.util.ArrayList;
import java.util.List;

public class Contenedor {
    private List<Asesoria> usuarios;
    private List<Capacitacion> capacitaciones;

    public Contenedor() {
        usuarios = new ArrayList<>();
        capacitaciones = new ArrayList<>();
    }

    public void almacenarCliente(Cliente cliente) {
        usuarios.add(cliente);
    }

    public void almacenarProfesional(Profesional profesional) {
        usuarios.add(profesional);
    }

    public void almacenarAdministrativo(Administrativo administrativo) {
        usuarios.add(administrativo);
    }

    public void almacenarCapacitacion(Capacitacion capacitacion) {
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
        for (Asesoria usuario : usuarios) {
            if (usuario instanceof Usuario) {
                System.out.println(usuario.toString());
            }
        }
    }

    public void listarUsuariosPorTipo(String tipo) {
        for (Asesoria usuario : usuarios) {
            switch (tipo.toLowerCase()) {
                case "cliente":
                    if (usuario instanceof Cliente) System.out.println(usuario.toString());
                    break;
                case "profesional":
                    if (usuario instanceof Profesional) System.out.println(usuario.toString());
                    break;
                case "administrativo":
                    if (usuario instanceof Administrativo) System.out.println(usuario.toString());
                    break;
            }
        }
    }

    public void listarCapacitaciones() {
        for (Capacitacion c : capacitaciones) {
            System.out.println(c.toString());
            // Buscar cliente asociado
            for (Asesoria usuario : usuarios) {
                if (usuario instanceof Cliente && ((Cliente) usuario).getRut() == c.getRutCliente()) {
                    System.out.println("Cliente asociado: " + ((Cliente) usuario).obtenerNombre());
                }
            }
        }
    }
}
