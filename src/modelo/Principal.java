package modelo;

import java.util.Date;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Contenedor contenedor = new Contenedor();
        Scanner sc = new Scanner(System.in);
        boolean salir = false;
        while (!salir) {
            System.out.println("\n=== SISTEMA DE GESTIÓN DE ASESORÍAS ===");
            System.out.println("--- Menú Principal ---");
            System.out.println("1. Almacenar Cliente");
            System.out.println("2. Almacenar Profesional");
            System.out.println("3. Almacenar Administrativo");
            System.out.println("4. Almacenar Capacitación");
            System.out.println("5. Eliminar Usuario por RUN");
            System.out.println("6. Listar Usuarios");
            System.out.println("7. Listar Usuarios por Tipo");
            System.out.println("8. Listar Capacitaciones");
            System.out.println("9. Salir");
            System.out.print("Seleccione una opción (1-9): ");
            
            int opcion;
            try {
                opcion = ValidadorEntrada.validarEnteroEnRango(sc.nextLine(), "Opción del menú", 1, 9);
            } catch (IllegalArgumentException e) {
                ValidadorEntrada.mostrarError(e);
                continue;
            }
            switch (opcion) {
                case 1:
                    System.out.println("\n=== REGISTRO DE CLIENTE ===");
                    try {
                        System.out.print("Nombre (10-50): ");
                        String nombre = ValidadorEntrada.validarTexto(sc.nextLine(), "Nombre", 10, 50);
                        
                        System.out.print("Fecha nacimiento (dd/MM/yyyy): ");
                        Date fechaNacimiento = ValidadorEntrada.validarFecha(sc.nextLine(), "Fecha de nacimiento");
                        
                        System.out.print("RUN (<99.999.999): ");
                        int run = ValidadorEntrada.validarEnteroEnRango(sc.nextLine(), "RUN", 1, 99999999);
                        
                        System.out.print("RUT (<99.999.999): ");
                        int rut = ValidadorEntrada.validarEnteroEnRango(sc.nextLine(), "RUT", 1, 99999999);
                        
                        System.out.print("Nombres (5-30): ");
                        String nombres = ValidadorEntrada.validarTexto(sc.nextLine(), "Nombres", 5, 30);
                        
                        System.out.print("Apellidos (5-30): ");
                        String apellidos = ValidadorEntrada.validarTexto(sc.nextLine(), "Apellidos", 5, 30);
                        
                        System.out.print("Teléfono: ");
                        String telefono = ValidadorEntrada.validarTelefono(sc.nextLine());
                        
                        System.out.print("AFP (4-30): ");
                        String afp = ValidadorEntrada.validarTexto(sc.nextLine(), "AFP", 4, 30);
                        
                        System.out.print("Sistema salud (1=Fonasa, 2=Isapre): ");
                        int sistemaSalud = ValidadorEntrada.validarSistemaSalud(sc.nextLine());
                        
                        System.out.print("Dirección (max 70): ");
                        String direccion = ValidadorEntrada.validarTextoOpcional(sc.nextLine(), "Dirección", 70);
                        
                        System.out.print("Comuna (max 50): ");
                        String comuna = ValidadorEntrada.validarTextoOpcional(sc.nextLine(), "Comuna", 50);
                        
                        System.out.print("Edad (0-149): ");
                        int edad = ValidadorEntrada.validarEnteroEnRango(sc.nextLine(), "Edad", 0, 149);
                        
                        Cliente cliente = new Cliente(nombre, fechaNacimiento, run, rut, nombres, apellidos, telefono, afp, sistemaSalud, direccion, comuna, edad);
                        contenedor.almacenarCliente(cliente);
                        ValidadorEntrada.mostrarMensajeExito("Cliente almacenado correctamente.");
                        
                    } catch (NumberFormatException e) {
                        ValidadorEntrada.mostrarError(e);
                    } catch (IllegalArgumentException e) {
                        ValidadorEntrada.mostrarError(e);
                    } catch (Exception e) {
                        ValidadorEntrada.mostrarError(new Exception("Error inesperado al crear cliente: " + e.getMessage()));
                    }
                    break;
                case 2:
                    System.out.println("\n=== REGISTRO DE PROFESIONAL ===");
                    try {
                        System.out.print("Nombre (10-50): ");
                        String nombre = ValidadorEntrada.validarTexto(sc.nextLine(), "Nombre", 10, 50);
                        
                        System.out.print("Fecha nacimiento (dd/MM/yyyy): ");
                        Date fechaNacimiento = ValidadorEntrada.validarFecha(sc.nextLine(), "Fecha de nacimiento");
                        
                        System.out.print("RUN (<99.999.999): ");
                        int run = ValidadorEntrada.validarEnteroEnRango(sc.nextLine(), "RUN", 1, 99999999);
                        
                        System.out.print("Título (10-50): ");
                        String titulo = ValidadorEntrada.validarTexto(sc.nextLine(), "Título", 10, 50);
                        
                        System.out.print("Fecha ingreso (dd/MM/yyyy): ");
                        Date fechaIngreso = ValidadorEntrada.validarFecha(sc.nextLine(), "Fecha de ingreso");
                        
                        Profesional profesional = new Profesional(nombre, fechaNacimiento, run, titulo, fechaIngreso);
                        contenedor.almacenarProfesional(profesional);
                        ValidadorEntrada.mostrarMensajeExito("Profesional almacenado correctamente.");
                        
                    } catch (NumberFormatException e) {
                        ValidadorEntrada.mostrarError(e);
                    } catch (IllegalArgumentException e) {
                        ValidadorEntrada.mostrarError(e);
                    } catch (Exception e) {
                        ValidadorEntrada.mostrarError(new Exception("Error inesperado al crear profesional: " + e.getMessage()));
                    }
                    break;
                case 3:
                    System.out.println("\n=== REGISTRO DE ADMINISTRATIVO ===");
                    try {
                        System.out.print("Nombre (10-50): ");
                        String nombre = ValidadorEntrada.validarTexto(sc.nextLine(), "Nombre", 10, 50);
                        
                        System.out.print("Fecha nacimiento (dd/MM/yyyy): ");
                        Date fechaNacimiento = ValidadorEntrada.validarFecha(sc.nextLine(), "Fecha de nacimiento");
                        
                        System.out.print("RUN (<99.999.999): ");
                        int run = ValidadorEntrada.validarEnteroEnRango(sc.nextLine(), "RUN", 1, 99999999);
                        
                        System.out.print("Área (5-20): ");
                        String area = ValidadorEntrada.validarTexto(sc.nextLine(), "Área", 5, 20);
                        
                        System.out.print("Experiencia previa (max 100): ");
                        String experienciaPrevia = ValidadorEntrada.validarTextoOpcional(sc.nextLine(), "Experiencia previa", 100);
                        
                        Administrativo administrativo = new Administrativo(nombre, fechaNacimiento, run, area, experienciaPrevia);
                        contenedor.almacenarAdministrativo(administrativo);
                        ValidadorEntrada.mostrarMensajeExito("Administrativo almacenado correctamente.");
                        
                    } catch (NumberFormatException e) {
                        ValidadorEntrada.mostrarError(e);
                    } catch (IllegalArgumentException e) {
                        ValidadorEntrada.mostrarError(e);
                    } catch (Exception e) {
                        ValidadorEntrada.mostrarError(new Exception("Error inesperado al crear administrativo: " + e.getMessage()));
                    }
                    break;
                case 4:
                    System.out.println("\n=== REGISTRO DE CAPACITACIÓN ===");
                    try {
                        System.out.print("Identificador: ");
                        int identificador = ValidadorEntrada.validarEntero(sc.nextLine(), "Identificador");
                        
                        System.out.print("RUT cliente: ");
                        int rutCliente = ValidadorEntrada.validarEnteroEnRango(sc.nextLine(), "RUT cliente", 1, 99999999);
                        
                        System.out.print("Día (lunes-domingo): ");
                        String dia = ValidadorEntrada.validarDiaSemana(sc.nextLine());
                        
                        System.out.print("Hora (HH:MM): ");
                        String hora = ValidadorEntrada.validarHora(sc.nextLine());
                        
                        System.out.print("Lugar (10-50): ");
                        String lugar = ValidadorEntrada.validarTexto(sc.nextLine(), "Lugar", 10, 50);
                        
                        System.out.print("Duración (max 70): ");
                        String duracion = ValidadorEntrada.validarTextoOpcional(sc.nextLine(), "Duración", 70);
                        
                        System.out.print("Cantidad asistentes (<1000): ");
                        int cantidadAsistentes = ValidadorEntrada.validarEnteroEnRango(sc.nextLine(), "Cantidad de asistentes", 1, 999);
                        
                        Capacitacion capacitacion = new Capacitacion(identificador, rutCliente, dia, hora, lugar, duracion, cantidadAsistentes);
                        contenedor.almacenarCapacitacion(capacitacion);
                        ValidadorEntrada.mostrarMensajeExito("Capacitación almacenada correctamente.");
                        
                    } catch (NumberFormatException e) {
                        ValidadorEntrada.mostrarError(e);
                    } catch (IllegalArgumentException e) {
                        ValidadorEntrada.mostrarError(e);
                    } catch (Exception e) {
                        ValidadorEntrada.mostrarError(new Exception("Error inesperado al crear capacitación: " + e.getMessage()));
                    }
                    break;
                case 5:
                    System.out.println("\n=== ELIMINAR USUARIO ===");
                    try {
                        System.out.print("RUN del usuario a eliminar: ");
                        int run = ValidadorEntrada.validarEnteroEnRango(sc.nextLine(), "RUN", 1, 99999999);
                        
                        boolean eliminado = contenedor.eliminarUsuarioPorRun(run);
                        if (eliminado) {
                            ValidadorEntrada.mostrarMensajeExito("Usuario eliminado correctamente.");
                        } else {
                            ValidadorEntrada.mostrarMensajeInfo("No se encontró ningún usuario con RUN: " + run);
                        }
                        
                    } catch (NumberFormatException e) {
                        ValidadorEntrada.mostrarError(e);
                    } catch (IllegalArgumentException e) {
                        ValidadorEntrada.mostrarError(e);
                    } catch (Exception e) {
                        ValidadorEntrada.mostrarError(new Exception("Error inesperado al eliminar usuario: " + e.getMessage()));
                    }
                    break;
                case 6:
                    System.out.println("\n=== LISTADO DE TODOS LOS USUARIOS ===");
                    try {
                        contenedor.listarUsuarios();
                    } catch (Exception e) {
                        ValidadorEntrada.mostrarError(new Exception("Error al listar usuarios: " + e.getMessage()));
                    }
                    break;
                case 7:
                    System.out.println("\n=== LISTADO DE USUARIOS POR TIPO ===");
                    try {
                        System.out.print("Tipo de usuario (cliente/profesional/administrativo): ");
                        String tipo = sc.nextLine().trim().toLowerCase();
                        
                        if (!tipo.equals("cliente") && !tipo.equals("profesional") && !tipo.equals("administrativo")) {
                            ValidadorEntrada.mostrarError(new IllegalArgumentException("Tipo de usuario debe ser: cliente, profesional o administrativo"));
                            break;
                        }
                        
                        System.out.println("\n--- " + tipo.toUpperCase() + "S ---");
                        contenedor.listarUsuariosPorTipo(tipo);
                        
                    } catch (Exception e) {
                        ValidadorEntrada.mostrarError(new Exception("Error al listar usuarios por tipo: " + e.getMessage()));
                    }
                    break;
                case 8:
                    System.out.println("\n=== LISTADO DE CAPACITACIONES ===");
                    try {
                        contenedor.listarCapacitaciones();
                    } catch (Exception e) {
                        ValidadorEntrada.mostrarError(new Exception("Error al listar capacitaciones: " + e.getMessage()));
                    }
                    break;
                case 9:
                    salir = true;
                    ValidadorEntrada.mostrarMensajeInfo("Saliendo del sistema... ¡Hasta pronto!");
                    break;
                default:
                    ValidadorEntrada.mostrarError(new IllegalArgumentException("Opción incorrecta. Por favor seleccione un número del 1 al 9."));
            }
        }
        sc.close();
    }
}
