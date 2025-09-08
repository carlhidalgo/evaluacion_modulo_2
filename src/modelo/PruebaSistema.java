package modelo;

import java.text.SimpleDateFormat;
import java.util.Date;

public class PruebaSistema {
    public static void main(String[] args) {
        System.out.println("=== INICIANDO PRUEBAS DEL SISTEMA ===\n");
        
        Contenedor contenedor = new Contenedor();
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
        
        try {
            // Test 1: Crear y almacenar un cliente
            System.out.println("Test 1: Creando cliente...");
            Date fechaNac = formatter.parse("15/05/1985");
            Cliente cliente = new Cliente("Juan Carlos Perez Lopez", fechaNac, 12345678, 
                                        87654321, "Juan Carlos", "Perez Lopez", "+56912345678", 
                                        "AFP Capital", 1, "Av. Providencia 1234", "Providencia", 35);
            contenedor.almacenarCliente(cliente);
            System.out.println("✓ Cliente creado exitosamente");
            
            // Test 2: Crear y almacenar un profesional
            System.out.println("\nTest 2: Creando profesional...");
            Date fechaIng = formatter.parse("01/03/2020");
            Profesional profesional = new Profesional("Maria Gonzalez Martinez", fechaNac, 
                                                     98765432, "Ingeniero en Prevención de Riesgos", fechaIng);
            contenedor.almacenarProfesional(profesional);
            System.out.println("✓ Profesional creado exitosamente");
            
            // Test 3: Crear y almacenar un administrativo
            System.out.println("\nTest 3: Creando administrativo...");
            Administrativo admin = new Administrativo("Carlos Ruiz Sanchez", fechaNac, 
                                                     11223344, "Recursos Humanos", "5 años en administración");
            contenedor.almacenarAdministrativo(admin);
            System.out.println("✓ Administrativo creado exitosamente");
            
            // Test 4: Crear y almacenar una capacitación
            System.out.println("\nTest 4: Creando capacitación...");
            Capacitacion capacitacion = new Capacitacion(1001, 87654321, "lunes", "09:30", 
                                                        "Sala de Conferencias A", "120 minutos", 25);
            contenedor.almacenarCapacitacion(capacitacion);
            System.out.println("✓ Capacitación creada exitosamente");
            
            // Test 5: Listar todos los usuarios
            System.out.println("\nTest 5: Listando todos los usuarios...");
            contenedor.listarUsuarios();
            
            // Test 6: Listar usuarios por tipo
            System.out.println("\nTest 6: Listando clientes...");
            contenedor.listarUsuariosPorTipo("cliente");
            
            // Test 7: Listar capacitaciones
            System.out.println("\nTest 7: Listando capacitaciones...");
            contenedor.listarCapacitaciones();
            
            // Test 8: Probar métodos específicos
            System.out.println("\nTest 8: Probando métodos específicos...");
            System.out.println("Nombre completo cliente: " + cliente.obtenerNombre());
            System.out.println("Sistema de salud: " + cliente.obtenerSistemaSalud());
            System.out.println("Edad usuario: " + cliente.mostrarEdad());
            System.out.println("Detalle capacitación: " + capacitacion.mostrarDetalle());
            
            // Test 9: Probar método analizarUsuario
            System.out.println("\nTest 9: Probando método analizarUsuario...");
            System.out.println("--- Cliente ---");
            cliente.analizarUsuario();
            System.out.println("--- Profesional ---");
            profesional.analizarUsuario();
            System.out.println("--- Administrativo ---");
            admin.analizarUsuario();
            
            // Test 10: Eliminar usuario
            System.out.println("\nTest 10: Eliminando usuario...");
            boolean eliminado = contenedor.eliminarUsuarioPorRun(11223344);
            System.out.println("Usuario eliminado: " + eliminado);
            
            System.out.println("\n=== TODAS LAS PRUEBAS COMPLETADAS EXITOSAMENTE ===");
            
        } catch (Exception e) {
            System.out.println("Error en las pruebas: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
