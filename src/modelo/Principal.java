package modelo;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Contenedor contenedor = new Contenedor();
        Scanner sc = new Scanner(System.in);
        boolean salir = false;
        while (!salir) {
            System.out.println("\n--- Menú Principal ---");
            System.out.println("1. Almacenar Cliente");
            System.out.println("2. Almacenar Profesional");
            System.out.println("3. Almacenar Administrativo");
            System.out.println("4. Almacenar Capacitación");
            System.out.println("5. Eliminar Usuario por RUN");
            System.out.println("6. Listar Usuarios");
            System.out.println("7. Listar Usuarios por Tipo");
            System.out.println("8. Listar Capacitaciones");
            System.out.println("9. Salir");
            System.out.print("Seleccione una opción: ");
            int opcion = sc.hasNextInt() ? sc.nextInt() : -1;
            sc.nextLine();
            switch (opcion) {
                case 1:
                    try {
                        System.out.print("Nombre (10-50): ");
                        String nombre = sc.nextLine();
                        System.out.print("Fecha nacimiento (dd/MM/yyyy): ");
                        Date fechaNacimiento = new SimpleDateFormat("dd/MM/yyyy").parse(sc.nextLine());
                        System.out.print("RUN (<99.999.999): ");
                        int run = Integer.parseInt(sc.nextLine());
                        System.out.print("RUT (<99.999.999): ");
                        int rut = Integer.parseInt(sc.nextLine());
                        System.out.print("Nombres (5-30): ");
                        String nombres = sc.nextLine();
                        System.out.print("Apellidos (5-30): ");
                        String apellidos = sc.nextLine();
                        System.out.print("Teléfono: ");
                        String telefono = sc.nextLine();
                        System.out.print("AFP (4-30): ");
                        String afp = sc.nextLine();
                        System.out.print("Sistema salud (1=Fonasa, 2=Isapre): ");
                        int sistemaSalud = Integer.parseInt(sc.nextLine());
                        System.out.print("Dirección (max 70): ");
                        String direccion = sc.nextLine();
                        System.out.print("Comuna (max 50): ");
                        String comuna = sc.nextLine();
                        System.out.print("Edad (0-149): ");
                        int edad = Integer.parseInt(sc.nextLine());
                        Cliente cliente = new Cliente(nombre, fechaNacimiento, run, rut, nombres, apellidos, telefono, afp, sistemaSalud, direccion, comuna, edad);
                        contenedor.almacenarCliente(cliente);
                        System.out.println("Cliente almacenado correctamente.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 2:
                    try {
                        System.out.print("Nombre (10-50): ");
                        String nombre = sc.nextLine();
                        System.out.print("Fecha nacimiento (dd/MM/yyyy): ");
                        Date fechaNacimiento = new SimpleDateFormat("dd/MM/yyyy").parse(sc.nextLine());
                        System.out.print("RUN (<99.999.999): ");
                        int run = Integer.parseInt(sc.nextLine());
                        System.out.print("Título (10-50): ");
                        String titulo = sc.nextLine();
                        System.out.print("Fecha ingreso (dd/MM/yyyy): ");
                        Date fechaIngreso = new SimpleDateFormat("dd/MM/yyyy").parse(sc.nextLine());
                        Profesional profesional = new Profesional(nombre, fechaNacimiento, run, titulo, fechaIngreso);
                        contenedor.almacenarProfesional(profesional);
                        System.out.println("Profesional almacenado correctamente.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 3:
                    try {
                        System.out.print("Nombre (10-50): ");
                        String nombre = sc.nextLine();
                        System.out.print("Fecha nacimiento (dd/MM/yyyy): ");
                        Date fechaNacimiento = new SimpleDateFormat("dd/MM/yyyy").parse(sc.nextLine());
                        System.out.print("RUN (<99.999.999): ");
                        int run = Integer.parseInt(sc.nextLine());
                        System.out.print("Área (5-20): ");
                        String area = sc.nextLine();
                        System.out.print("Experiencia previa (max 100): ");
                        String experienciaPrevia = sc.nextLine();
                        Administrativo administrativo = new Administrativo(nombre, fechaNacimiento, run, area, experienciaPrevia);
                        contenedor.almacenarAdministrativo(administrativo);
                        System.out.println("Administrativo almacenado correctamente.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 4:
                    try {
                        System.out.print("Identificador: ");
                        int identificador = Integer.parseInt(sc.nextLine());
                        System.out.print("RUT cliente: ");
                        int rutCliente = Integer.parseInt(sc.nextLine());
                        System.out.print("Día (lunes-domingo): ");
                        String dia = sc.nextLine();
                        System.out.print("Hora (HH:MM): ");
                        String hora = sc.nextLine();
                        System.out.print("Lugar (10-50): ");
                        String lugar = sc.nextLine();
                        System.out.print("Duración (max 70): ");
                        String duracion = sc.nextLine();
                        System.out.print("Cantidad asistentes (<1000): ");
                        int cantidadAsistentes = Integer.parseInt(sc.nextLine());
                        Capacitacion capacitacion = new Capacitacion(identificador, rutCliente, dia, hora, lugar, duracion, cantidadAsistentes);
                        contenedor.almacenarCapacitacion(capacitacion);
                        System.out.println("Capacitación almacenada correctamente.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 5:
                    try {
                        System.out.print("RUN del usuario a eliminar: ");
                        int run = Integer.parseInt(sc.nextLine());
                        boolean eliminado = contenedor.eliminarUsuarioPorRun(run);
                        System.out.println(eliminado ? "Usuario eliminado." : "Usuario no encontrado.");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 6:
                    contenedor.listarUsuarios();
                    break;
                case 7:
                    System.out.print("Tipo de usuario (cliente/profesional/administrativo): ");
                    String tipo = sc.nextLine();
                    contenedor.listarUsuariosPorTipo(tipo);
                    break;
                case 8:
                    contenedor.listarCapacitaciones();
                    break;
                case 9:
                    salir = true;
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción incorrecta. Intente nuevamente.");
            }
        }
        sc.close();
    }
}
