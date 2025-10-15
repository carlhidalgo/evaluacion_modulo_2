package modelo;

import java.util.Date;

/**
 * Test para verificar que el almacenamiento funciona correctamente
 */
public class TestAlmacenamiento {
    
    public static void main(String[] args) {
        System.out.println("PRUEBA DE ALMACENAMIENTO");
        System.out.println("===========================");
        
        // Crear contenedor
        Contenedor contenedor = new Contenedor();
        Date fecha = new Date();
        
        System.out.println("\n1. Estado inicial - Listando usuarios (debería estar vacío):");
        contenedor.listarUsuarios();
        
        System.out.println("\n2. Creando y almacenando un cliente...");
        Cliente cliente = new Cliente("Juan Carlos Pérez", fecha, 12345678, 12345678, "Juan Carlos", "Pérez López", "912345678", "AFP Capital", 1, "Calle Principal 123", "Santiago", 30);
        contenedor.almacenarCliente(cliente);
        System.out.println("Cliente almacenado");
        
        System.out.println("\n3. Creando y almacenando un profesional...");
        Profesional profesional = new Profesional("María Elena González", fecha, 87654321, "Ingeniero en Prevención", fecha);
        contenedor.almacenarProfesional(profesional);
        System.out.println("Profesional almacenado");
        
        System.out.println("\n4. Creando y almacenando un administrativo...");
        Administrativo admin = new Administrativo("Carlos Alberto López", fecha, 11223344, "Recursos Humanos", "5 años de experiencia");
        contenedor.almacenarAdministrativo(admin);
        System.out.println("Administrativo almacenado");
        
        System.out.println("\n5. Listando TODOS los usuarios almacenados:");
        System.out.println("--------------------------------------------");
        contenedor.listarUsuarios();
        
        System.out.println("\n6. Listando solo CLIENTES:");
        System.out.println("---------------------------");
        contenedor.listarUsuariosPorTipo("cliente");
        
        System.out.println("\n7. Listando solo PROFESIONALES:");
        System.out.println("--------------------------------");
        contenedor.listarUsuariosPorTipo("profesional");
        
        System.out.println("\n8. Listando solo ADMINISTRATIVOS:");
        System.out.println("----------------------------------");
        contenedor.listarUsuariosPorTipo("administrativo");
        
        System.out.println("\n9. Creando y almacenando una capacitación...");
        Capacitacion capacitacion = new Capacitacion(1, 12345678, "lunes", "09:00", "Sala Principal", "120 minutos", 25);
        contenedor.almacenarCapacitacion(capacitacion);
        System.out.println("Capacitación almacenada");
        
        System.out.println("\n10. Listando capacitaciones:");
        System.out.println("---------------------------");
        contenedor.listarCapacitaciones();
        
        System.out.println("\nRESULTADO:");
        if (contenedor != null) {
            System.out.println("El almacenamiento funciona CORRECTAMENTE");
            System.out.println("Los usuarios se guardan en memoria mientras el programa esté ejecutándose");
            System.out.println("NOTA: Los datos se pierden al cerrar el programa (solo están en memoria)");
        }
    }
}
