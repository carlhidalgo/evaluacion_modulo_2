package modelo;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Date;

/**
 * Test simplificado para validar funcionamiento básico del sistema
 */
@DisplayName("Tests Básicos del Sistema")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class SistemaBasicoTest {
    
    @Test
    @Order(1)
    @DisplayName("Test - Crear Cliente Válido")
    void testCrearClienteValido() {
        Date fecha = new Date();
        
        // Test usando constructor completo
        assertDoesNotThrow(() -> {
            Cliente cliente = new Cliente("Juan Pérez", fecha, 12345678, 87654321, "Juan", "Pérez", "912345678", "AFP Capital", 1, "Calle 123", "Santiago", 35);
            assertNotNull(cliente);
            assertEquals("Juan Pérez", cliente.getNombre());
            assertEquals(12345678, cliente.getRun());
        });
    }
    
    @Test
    @Order(2)
    @DisplayName("Test - Crear Profesional Válido")
    void testCrearProfesionalValido() {
        Date fecha = new Date();
        Date fechaIngreso = new Date();
        
        assertDoesNotThrow(() -> {
            Profesional profesional = new Profesional("María González", fecha, 87654321, "Ingeniero Civil", fechaIngreso);
            assertNotNull(profesional);
            assertEquals("María González", profesional.getNombre());
            assertEquals(87654321, profesional.getRun());
        });
    }
    
    @Test
    @Order(3)
    @DisplayName("Test - Crear Administrativo Válido")
    void testCrearAdministrativoValido() {
        Date fecha = new Date();
        
        assertDoesNotThrow(() -> {
            Administrativo admin = new Administrativo("Carlos López", fecha, 11223344, "Recursos Humanos", "Contador Senior");
            assertNotNull(admin);
            assertEquals("Carlos López", admin.getNombre());
            assertEquals(11223344, admin.getRun());
        });
    }
    
    @Test
    @Order(4)
    @DisplayName("Test - Crear Capacitación Válida")
    void testCrearCapacitacionValida() {
        assertDoesNotThrow(() -> {
            Capacitacion capacitacion = new Capacitacion(1, 12345678, "lunes", "09:00", "Sede Central", "120 minutos", 20);
            assertNotNull(capacitacion);
            assertEquals(1, capacitacion.getIdentificador());
            assertEquals(12345678, capacitacion.getRutCliente());
        });
    }
    
    @Test
    @Order(5)
    @DisplayName("Test - Contenedor Almacenar Usuario")
    void testContenedorAlmacenarUsuario() {
        Contenedor contenedor = new Contenedor();
        Date fecha = new Date();
        
        assertDoesNotThrow(() -> {
            Cliente cliente = new Cliente("Ana Silva", fecha, 98765432, 11111111, "Ana", "Silva", "987654321", "AFP Habitat", 2, "Av. Principal 456", "Valparaíso", 28);
            contenedor.almacenarCliente(cliente);
            
            Profesional profesional = new Profesional("Pedro Morales", fecha, 55555555, "Arquitecto", fecha);
            contenedor.almacenarProfesional(profesional);
            
            Administrativo admin = new Administrativo("Laura Rojas", fecha, 33333333, "Finanzas", "Jefe de Área");
            contenedor.almacenarAdministrativo(admin);
        });
    }
    
    @Test
    @Order(6)
    @DisplayName("Test - Contenedor Almacenar Capacitación")
    void testContenedorAlmacenarCapacitacion() {
        Contenedor contenedor = new Contenedor();
        
        assertDoesNotThrow(() -> {
            Capacitacion capacitacion = new Capacitacion(1, 98765432, "martes", "14:00", "Sala de Conferencias", "90 minutos", 15);
            contenedor.almacenarCapacitacion(capacitacion);
        });
    }
    
    @Test
    @Order(7)
    @DisplayName("Test - Implementación Interface Asesoria")
    void testImplementacionAsesoria() {
        Date fecha = new Date();
        
        Cliente cliente = new Cliente("Test Cliente", fecha, 12345678, 87654321, "Test", "Cliente", "912345678", "AFP", 1, "Test", "Test", 25);
        Profesional profesional = new Profesional("Test Profesional", fecha, 87654321, "Test", fecha);
        Administrativo admin = new Administrativo("Test Admin", fecha, 11111111, "Test", "Test");
        
        // Verificar que implementan la interfaz Asesoria
        assertTrue(cliente instanceof Asesoria);
        assertTrue(profesional instanceof Asesoria);
        assertTrue(admin instanceof Asesoria);
        
        // Verificar que el método analizarUsuario() funciona (es void, así que solo verificamos que no lance excepción)
        assertDoesNotThrow(() -> cliente.analizarUsuario());
        assertDoesNotThrow(() -> profesional.analizarUsuario());
        assertDoesNotThrow(() -> admin.analizarUsuario());
    }
    
    @Test
    @Order(8)
    @DisplayName("Test - Validador de Entrada")
    void testValidadorEntrada() {
        // Test validaciones de ValidadorEntrada
        assertDoesNotThrow(() -> {
            ValidadorEntrada.validarEntero("123", "test");
            ValidadorEntrada.validarEnteroEnRango("50", "test", 1, 100);
            ValidadorEntrada.validarTexto("Texto válido", "test", 5, 20);
            ValidadorEntrada.validarTelefono("912345678");
            ValidadorEntrada.validarDiaSemana("lunes");
            ValidadorEntrada.validarHora("09:30");
            ValidadorEntrada.validarSistemaSalud("1");
        });
    }
    
    @Test
    @Order(9)
    @DisplayName("Test - Manejo de Errores ValidadorEntrada")
    void testManejoErroresValidadorEntrada() {
        // Test que las validaciones lanzan excepciones apropiadas
        assertThrows(NumberFormatException.class, () -> ValidadorEntrada.validarEntero("abc", "test"));
        assertThrows(IllegalArgumentException.class, () -> ValidadorEntrada.validarEnteroEnRango("150", "test", 1, 100));
        assertThrows(IllegalArgumentException.class, () -> ValidadorEntrada.validarTexto("", "test", 5, 20));
        assertThrows(IllegalArgumentException.class, () -> ValidadorEntrada.validarDiaSemana("invalidday"));
        assertThrows(IllegalArgumentException.class, () -> ValidadorEntrada.validarHora("25:00"));
        assertThrows(IllegalArgumentException.class, () -> ValidadorEntrada.validarSistemaSalud("3"));
    }
    
    @Test
    @Order(10)
    @DisplayName("Test - Sistema Completo")
    void testSistemaCompleto() {
        Contenedor contenedor = new Contenedor();
        Date fecha = new Date();
        
        assertDoesNotThrow(() -> {
            // Crear y almacenar usuarios
            Cliente cliente = new Cliente("Sistema Test", fecha, 99999999, 88888888, "Sistema", "Test", "999999999", "AFP Test", 1, "Test Address", "Test Comuna", 30);
            Profesional profesional = new Profesional("Profesional Test", fecha, 77777777, "Tester", fecha);
            Administrativo admin = new Administrativo("Admin Test", fecha, 66666666, "Testing", "Senior Tester");
            
            contenedor.almacenarCliente(cliente);
            contenedor.almacenarProfesional(profesional);
            contenedor.almacenarAdministrativo(admin);
            
            // Crear y almacenar capacitación
            Capacitacion capacitacion = new Capacitacion(1, 99999999, "viernes", "16:00", "Laboratorio de Testing", "180 minutos", 5);
            contenedor.almacenarCapacitacion(capacitacion);
            
            // El sistema debería funcionar sin errores
            System.out.println("✅ Sistema funcionando correctamente");
        });
    }
}
