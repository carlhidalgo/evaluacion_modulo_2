package modelo;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for Capacitacion
 */
@DisplayName("Capacitacion Tests")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CapacitacionTest {
    
    @Test
    @Order(1)
    @DisplayName("Test - Crear Capacitación Válida")
    void testCrearCapacitacionValida() {
        Capacitacion capacitacion = new Capacitacion(1, 12345678, "01/01/2024", "09:00", "Sede Central", 120, 20);
        
        assertNotNull(capacitacion);
        assertEquals(1, capacitacion.getIdentificador());
        assertEquals(12345678, capacitacion.getRutCliente());
        assertEquals("01/01/2024", capacitacion.getDia());
        assertEquals("09:00", capacitacion.getHora());
        assertEquals("Sede Central", capacitacion.getLugar());
        assertEquals(120, capacitacion.getDuracion());
        assertEquals(20, capacitacion.getCantidadAsistentes());
    }
    
    @Test
    @Order(2)
    @DisplayName("Test - Mostrar Datos Capacitación")
    void testMostrarDatosCapacitacion() {
        Capacitacion capacitacion = new Capacitacion(2, 87654321, "15/02/2024", "14:00", "Sala de Conferencias", 90, 15);
        
        String datos = capacitacion.mostrarDetalle();
        assertNotNull(datos);
        assertTrue(datos.contains("Identificador: 2"));
        assertTrue(datos.contains("RUT Cliente: 87654321"));
        assertTrue(datos.contains("15/02/2024"));
        assertTrue(datos.contains("14:00"));
        assertTrue(datos.contains("Sala de Conferencias"));
    }
    
    @Test
    @Order(3)
    @DisplayName("Test - ToString Capacitación")
    void testToStringCapacitacion() {
        Capacitacion capacitacion = new Capacitacion(3, 11111111, "20/03/2024", "10:30", "Auditorio", 180, 25);
        
        String resultado = capacitacion.toString();
        assertNotNull(resultado);
        assertTrue(resultado.contains("Identificador: 3"));
        assertTrue(resultado.contains("RUT Cliente: 11111111"));
    }
    
    @Test
    @Order(4)
    @DisplayName("Test - Capacitación con Diferentes Valores")
    void testCapacitacionDiferentesValores() {
        // Test con valores límite
        Capacitacion cap1 = new Capacitacion(999, 99999999, "31/12/2024", "23:59", "Sede Remota", 1, 1);
        assertNotNull(cap1);
        assertEquals(999, cap1.getIdentificador());
        assertEquals(1, cap1.getDuracion());
        assertEquals(1, cap1.getCantidadAsistentes());
        
        // Test con valores grandes
        Capacitacion cap2 = new Capacitacion(1000, 10000000, "01/01/2025", "00:00", "Centro de Convenciones", 480, 100);
        assertNotNull(cap2);
        assertEquals(1000, cap2.getIdentificador());
        assertEquals(480, cap2.getDuracion());
        assertEquals(100, cap2.getCantidadAsistentes());
    }
    
    @Test
    @Order(5)
    @DisplayName("Test - Múltiples Capacitaciones")
    void testMultiplesCapacitaciones() {
        Capacitacion cap1 = new Capacitacion(1, 12345678, "01/01/2024", "09:00", "Sede A", 120, 20);
        Capacitacion cap2 = new Capacitacion(2, 87654321, "02/01/2024", "10:00", "Sede B", 90, 15);
        Capacitacion cap3 = new Capacitacion(3, 11111111, "03/01/2024", "11:00", "Sede C", 60, 10);
        
        // Verificar que son objetos diferentes
        assertNotEquals(cap1, cap2);
        assertNotEquals(cap2, cap3);
        assertNotEquals(cap1, cap3);
        
        // Verificar que tienen identificadores únicos
        assertNotEquals(cap1.getIdentificador(), cap2.getIdentificador());
        assertNotEquals(cap2.getIdentificador(), cap3.getIdentificador());
        assertNotEquals(cap1.getIdentificador(), cap3.getIdentificador());
    }
    
    @Test
    @Order(6)
    @DisplayName("Test - Getters y Setters")
    void testGettersSetters() {
        Capacitacion capacitacion = new Capacitacion(1, 12345678, "01/01/2024", "09:00", "Sede Central", 120, 20);
        
        // Test getters
        assertEquals(1, capacitacion.getIdentificador());
        assertEquals(12345678, capacitacion.getRutCliente());
        assertEquals("01/01/2024", capacitacion.getDia());
        assertEquals("09:00", capacitacion.getHora());
        assertEquals("Sede Central", capacitacion.getLugar());
        assertEquals(120, capacitacion.getDuracion());
        assertEquals(20, capacitacion.getCantidadAsistentes());
        
        // Test setters si existen
        capacitacion.setIdentificador(2);
        assertEquals(2, capacitacion.getIdentificador());
        
        capacitacion.setRutCliente(87654321);
        assertEquals(87654321, capacitacion.getRutCliente());
    }
}
