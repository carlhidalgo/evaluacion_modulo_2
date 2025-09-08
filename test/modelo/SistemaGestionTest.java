package modelo;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Date;

/**
 * Tests for complete system management functionality
 */
@DisplayName("Sistema de Gestión de Consultora Tests")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class SistemaGestionTest {
    
    private Contenedor contenedor;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    
    @BeforeEach
    void setUp() {
        contenedor = new Contenedor();
        System.setOut(new PrintStream(outputStream));
    }
    
    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
        outputStream.reset();
    }
    
    @Test
    @Order(1)
    @DisplayName("Test - Agregar Cliente")
    void testAgregarCliente() {
        Date fecha = new Date();
        Cliente cliente = new Cliente("Juan Pérez", fecha, 12345678, 87654321, "Juan", "Pérez", "912345678", "AFP Capital", 1, "Calle 123", "Santiago", 35);
        
        contenedor.almacenarCliente(cliente);
        
        assertEquals(1, contenedor.obtenerListaUsuarios().size());
        assertTrue(contenedor.obtenerListaUsuarios().get(0) instanceof Cliente);
        assertEquals("Juan Pérez", contenedor.obtenerListaUsuarios().get(0).getNombre());
    }
    
    @Test
    @Order(2)
    @DisplayName("Test - Agregar Profesional")
    void testAgregarProfesional() {
        Profesional profesional = new Profesional("María González", "02/02/1985", 87654321, 987654321, "Ingeniero", "15/03/2020");
        
        contenedor.almacenarProfesional(profesional);
        
        assertEquals(1, contenedor.getUsuarios().size());
        assertTrue(contenedor.getUsuarios().get(0) instanceof Profesional);
        assertEquals("María González", contenedor.getUsuarios().get(0).getNombre());
    }
    
    @Test
    @Order(3)
    @DisplayName("Test - Agregar Administrativo")
    void testAgregarAdministrativo() {
        Administrativo admin = new Administrativo("Carlos López", "03/03/1990", 11223344, 555666777, "Recursos Humanos", "Contador", 5);
        
        contenedor.almacenarAdministrativo(admin);
        
        assertEquals(1, contenedor.getUsuarios().size());
        assertTrue(contenedor.getUsuarios().get(0) instanceof Administrativo);
        assertEquals("Carlos López", contenedor.getUsuarios().get(0).getNombre());
    }
    
    @Test
    @Order(4)
    @DisplayName("Test - Agregar Capacitación")
    void testAgregarCapacitacion() {
        Capacitacion capacitacion = new Capacitacion(1, 12345678, "01/01/2024", "09:00", "Sede Central", 120, 20);
        
        contenedor.almacenarCapacitacion(capacitacion);
        
        assertEquals(1, contenedor.getCapacitaciones().size());
        assertEquals(1, contenedor.getCapacitaciones().get(0).getIdentificador());
    }
    
    @Test
    @Order(5)
    @DisplayName("Test - Listar Usuarios Vacío")
    void testListarUsuariosVacio() {
        contenedor.listarUsuarios();
        
        String output = outputStream.toString();
        assertTrue(output.contains("📋 Lista de Usuarios:"));
        assertTrue(output.contains("No hay usuarios registrados"));
    }
    
    @Test
    @Order(6)
    @DisplayName("Test - Listar Capacitaciones Vacío")
    void testListarCapacitacionesVacio() {
        contenedor.listarCapacitaciones();
        
        String output = outputStream.toString();
        assertTrue(output.contains("📚 Lista de Capacitaciones:"));
        assertTrue(output.contains("No hay capacitaciones registradas"));
    }
    
    @Test
    @Order(7)
    @DisplayName("Test - Sistema Integrado")
    void testSistemaIntegrado() {
        // Add users
        Cliente cliente = new Cliente("Ana Silva", "15/05/1985", 98765432, 123456789, "Av. Principal 456", "Valparaíso", "Email", "Tech Corp", 5);
        Profesional profesional = new Profesional("Pedro Morales", "20/08/1982", 11111111, 222222222, "Arquitecto", "10/01/2019");
        Administrativo admin = new Administrativo("Laura Rojas", "25/12/1988", 33333333, 444444444, "Finanzas", "Jefe", 8);
        
        contenedor.almacenarCliente(cliente);
        contenedor.almacenarProfesional(profesional);
        contenedor.almacenarAdministrativo(admin);
        
        // Add training
        Capacitacion capacitacion = new Capacitacion(1, 98765432, "15/02/2024", "14:00", "Sala de Conferencias", 90, 15);
        contenedor.almacenarCapacitacion(capacitacion);
        
        // Verify system state
        assertEquals(3, contenedor.getUsuarios().size());
        assertEquals(1, contenedor.getCapacitaciones().size());
        
        // Test listing functionality
        contenedor.listarUsuarios();
        String userOutput = outputStream.toString();
        assertTrue(userOutput.contains("Ana Silva"));
        assertTrue(userOutput.contains("Pedro Morales"));
        assertTrue(userOutput.contains("Laura Rojas"));
        
        outputStream.reset();
        
        contenedor.listarCapacitaciones();
        String capacitacionOutput = outputStream.toString();
        assertTrue(capacitacionOutput.contains("Identificador: 1"));
    }
    
    @Test
    @Order(8)
    @DisplayName("Test - Interface Asesoria Implementation")
    void testAsesoriaInterface() {
        Cliente cliente = new Cliente("Test Cliente", "01/01/1990", 12345678, 987654321, "Test", "Test", "Test", "Test", 5);
        Profesional profesional = new Profesional("Test Profesional", "01/01/1985", 87654321, 123456789, "Test", "01/01/2020");
        Administrativo admin = new Administrativo("Test Admin", "01/01/1980", 11111111, 222222222, "Test", "Test", 3);
        
        // All should implement Asesoria interface
        assertNotNull(cliente.analizarUsuario());
        assertNotNull(profesional.analizarUsuario());
        assertNotNull(admin.analizarUsuario());
        
        // Test that they return appropriate analysis
        String clienteAnalisis = cliente.analizarUsuario();
        String profesionalAnalisis = profesional.analizarUsuario();
        String adminAnalisis = admin.analizarUsuario();
        
        assertTrue(clienteAnalisis.contains("Cliente"));
        assertTrue(profesionalAnalisis.contains("Profesional"));
        assertTrue(adminAnalisis.contains("Administrativo"));
    }
}
