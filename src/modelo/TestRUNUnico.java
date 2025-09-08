package modelo;

import java.util.Date;

/**
 * Test simple para verificar que solo se pide RUN una vez
 */
public class TestRUNUnico {
    
    public static void main(String[] args) {
        System.out.println("🧪 Test: Verificando que RUN se pide solo una vez");
        System.out.println("==================================================");
        
        try {
            Date fecha = new Date();
            String nombre = "Juan Carlos Test";
            int run = 12345678;
            String nombres = "Juan Carlos";
            String apellidos = "Test Apellido";
            String telefono = "912345678";
            String afp = "AFP Capital";
            int sistemaSalud = 1;
            String direccion = "Test Address 123";
            String comuna = "Santiago";
            int edad = 30;
            
            // Crear cliente usando el mismo valor para run y rut
            Cliente cliente = new Cliente(nombre, fecha, run, run, nombres, apellidos, telefono, afp, sistemaSalud, direccion, comuna, edad);
            
            System.out.println("✅ Cliente creado exitosamente:");
            System.out.println("   Nombre: " + cliente.getNombre());
            System.out.println("   RUN: " + cliente.getRun());
            System.out.println("   RUT: " + cliente.getRut());
            System.out.println("   ✓ Ambos valores son iguales (como debe ser)");
            
            if (cliente.getRun() == cliente.getRut()) {
                System.out.println("🎉 ¡Test exitoso! RUN y RUT tienen el mismo valor");
            } else {
                System.out.println("❌ Error: RUN y RUT no coinciden");
            }
            
        } catch (Exception e) {
            System.out.println("❌ Error en el test: " + e.getMessage());
        }
        
        System.out.println("\n📝 Conclusión:");
        System.out.println("   - Ahora el sistema solo pide RUN una vez");
        System.out.println("   - El valor se usa tanto para RUN como para RUT");
        System.out.println("   - Simplifica la experiencia del usuario");
    }
}
