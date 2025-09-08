package modelo;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for Usuario hierarchy and implementations
 */
@DisplayName("Usuario y Subclases Tests")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class UsuarioTest {
    
    @Test
    @Order(1)
    @DisplayName("Test - Crear Cliente")
    void testCrearCliente() {
        Cliente cliente = new Cliente("Juan Pérez", "01/01/1980", 12345678, 123456789, 
                                     "Calle 123", "Santiago", "Teléfono", "Empresa ABC", 10);
        
        assertNotNull(cliente);
        assertEquals("Juan Pérez", cliente.getNombre());
        assertEquals("01/01/1980", cliente.getFechaNacimiento());
        assertEquals(12345678, cliente.getRun());
        assertEquals(123456789, cliente.getTelefono());
        assertEquals("Calle 123", cliente.getDireccion());
        assertEquals("Santiago", cliente.getComuna());
        assertEquals("Teléfono", cliente.getMedioContacto());
        assertEquals("Empresa ABC", cliente.getNombreEmpresa());
        assertEquals(10, cliente.getAntiguedadEmpresa());
    }
    
    @Test
    @Order(2)
    @DisplayName("Test - Crear Profesional")
    void testCrearProfesional() {
        Profesional profesional = new Profesional("María González", "02/02/1985", 87654321, 
                                                  987654321, "Ingeniero", "15/03/2020");
        
        assertNotNull(profesional);
        assertEquals("María González", profesional.getNombre());
        assertEquals("02/02/1985", profesional.getFechaNacimiento());
        assertEquals(87654321, profesional.getRun());
        assertEquals(987654321, profesional.getTelefono());
        assertEquals("Ingeniero", profesional.getTitulo());
        assertEquals("15/03/2020", profesional.getFechaIngreso());
    }
    
    @Test
    @Order(3)
    @DisplayName("Test - Crear Administrativo")
    void testCrearAdministrativo() {
        Administrativo admin = new Administrativo("Carlos López", "03/03/1990", 11223344, 
                                                  555666777, "Recursos Humanos", "Contador", 5);
        
        assertNotNull(admin);
        assertEquals("Carlos López", admin.getNombre());
        assertEquals("03/03/1990", admin.getFechaNacimiento());
        assertEquals(11223344, admin.getRun());
        assertEquals(555666777, admin.getTelefono());
        assertEquals("Recursos Humanos", admin.getArea());
        assertEquals("Contador", admin.getExperienciaPrevia());
        assertEquals(5, admin.getAntiguedadEmpresa());
    }
    
    @Test
    @Order(4)
    @DisplayName("Test - Validar Interface Asesoria en Cliente")
    void testClienteImplementaAsesoria() {
        Cliente cliente = new Cliente("Test", "01/01/1990", 12345678, 987654321, 
                                     "Test", "Test", "Test", "Test", 5);
        
        // Verificar que implementa la interfaz
        assertTrue(cliente instanceof Asesoria);
        
        // Verificar que el método analizarUsuario() funciona
        String analisis = cliente.analizarUsuario();
        assertNotNull(analisis);
        assertTrue(analisis.contains("Cliente"));
        assertTrue(analisis.contains("Test"));
    }
    
    @Test
    @Order(5)
    @DisplayName("Test - Validar Interface Asesoria en Profesional")
    void testProfesionalImplementaAsesoria() {
        Profesional profesional = new Profesional("Test", "01/01/1985", 87654321, 
                                                  123456789, "Test", "01/01/2020");
        
        // Verificar que implementa la interfaz
        assertTrue(profesional instanceof Asesoria);
        
        // Verificar que el método analizarUsuario() funciona
        String analisis = profesional.analizarUsuario();
        assertNotNull(analisis);
        assertTrue(analisis.contains("Profesional"));
        assertTrue(analisis.contains("Test"));
    }
    
    @Test
    @Order(6)
    @DisplayName("Test - Validar Interface Asesoria en Administrativo")
    void testAdministrativoImplementaAsesoria() {
        Administrativo admin = new Administrativo("Test", "01/01/1980", 11111111, 
                                                  222222222, "Test", "Test", 3);
        
        // Verificar que implementa la interfaz
        assertTrue(admin instanceof Asesoria);
        
        // Verificar que el método analizarUsuario() funciona
        String analisis = admin.analizarUsuario();
        assertNotNull(analisis);
        assertTrue(analisis.contains("Administrativo"));
        assertTrue(analisis.contains("Test"));
    }
    
    @Test
    @Order(7)
    @DisplayName("Test - Mostrar Datos Cliente")
    void testMostrarDatosCliente() {
        Cliente cliente = new Cliente("Juan Pérez", "01/01/1980", 12345678, 123456789, 
                                     "Calle 123", "Santiago", "Teléfono", "Empresa ABC", 10);
        
        String datos = cliente.toString();
        assertNotNull(datos);
        assertTrue(datos.contains("Juan Pérez"));
        assertTrue(datos.contains("Cliente"));
    }
    
    @Test
    @Order(8)
    @DisplayName("Test - Mostrar Datos Profesional")
    void testMostrarDatosProfesional() {
        Profesional profesional = new Profesional("María González", "02/02/1985", 87654321, 
                                                  987654321, "Ingeniero", "15/03/2020");
        
        String datos = profesional.toString();
        assertNotNull(datos);
        assertTrue(datos.contains("María González"));
        assertTrue(datos.contains("Profesional"));
    }
    
    @Test
    @Order(9)
    @DisplayName("Test - Mostrar Datos Administrativo")
    void testMostrarDatosAdministrativo() {
        Administrativo admin = new Administrativo("Carlos López", "03/03/1990", 11223344, 
                                                  555666777, "Recursos Humanos", "Contador", 5);
        
        String datos = admin.toString();
        assertNotNull(datos);
        assertTrue(datos.contains("Carlos López"));
        assertTrue(datos.contains("Administrativo"));
    }
    
    @Test
    @Order(10)
    @DisplayName("Test - Herencia Usuario")
    void testHerenciaUsuario() {
        Cliente cliente = new Cliente("Test", "01/01/1990", 12345678, 987654321, 
                                     "Test", "Test", "Test", "Test", 5);
        Profesional profesional = new Profesional("Test", "01/01/1985", 87654321, 
                                                  123456789, "Test", "01/01/2020");
        Administrativo admin = new Administrativo("Test", "01/01/1980", 11111111, 
                                                  222222222, "Test", "Test", 3);
        
        // Verificar que todos heredan de Usuario
        assertTrue(cliente instanceof Usuario);
        assertTrue(profesional instanceof Usuario);
        assertTrue(admin instanceof Usuario);
        
        // Verificar que tienen acceso a métodos de Usuario
        assertEquals("Test", cliente.getNombre());
        assertEquals("Test", profesional.getNombre());
        assertEquals("Test", admin.getNombre());
    }
}
