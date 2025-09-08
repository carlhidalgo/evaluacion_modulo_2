package modelo;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

/**
 * Test class for ValidadorEntrada utility
 */
@DisplayName("ValidadorEntrada Tests")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ValidadorEntradaTest {
    
    private final InputStream originalIn = System.in;
    
    @AfterEach
    void tearDown() {
        System.setIn(originalIn);
    }
    
    @Test
    @Order(1)
    @DisplayName("Test - Validar RUN Válido")
    void testValidarRunValido() {
        assertTrue(ValidadorEntrada.validarRun(12345678));
        assertTrue(ValidadorEntrada.validarRun(11111111));
        assertTrue(ValidadorEntrada.validarRun(99999999));
    }
    
    @Test
    @Order(2)
    @DisplayName("Test - Validar RUN Inválido")
    void testValidarRunInvalido() {
        assertFalse(ValidadorEntrada.validarRun(0));
        assertFalse(ValidadorEntrada.validarRun(-1));
        assertFalse(ValidadorEntrada.validarRun(1000000000));
        assertFalse(ValidadorEntrada.validarRun(123));
    }
    
    @Test
    @Order(3)
    @DisplayName("Test - Validar Teléfono Válido")
    void testValidarTelefonoValido() {
        assertTrue(ValidadorEntrada.validarTelefono(912345678));
        assertTrue(ValidadorEntrada.validarTelefono(223456789));
        assertTrue(ValidadorEntrada.validarTelefono(987654321));
    }
    
    @Test
    @Order(4)
    @DisplayName("Test - Validar Teléfono Inválido")
    void testValidarTelefonoInvalido() {
        assertFalse(ValidadorEntrada.validarTelefono(0));
        assertFalse(ValidadorEntrada.validarTelefono(-1));
        assertFalse(ValidadorEntrada.validarTelefono(1234567890));
        assertFalse(ValidadorEntrada.validarTelefono(12345));
    }
    
    @Test
    @Order(5)
    @DisplayName("Test - Validar Fecha Válida")
    void testValidarFechaValida() {
        assertTrue(ValidadorEntrada.validarFecha("01/01/2024"));
        assertTrue(ValidadorEntrada.validarFecha("31/12/2023"));
        assertTrue(ValidadorEntrada.validarFecha("15/06/1990"));
        assertTrue(ValidadorEntrada.validarFecha("29/02/2024")); // Año bisiesto
    }
    
    @Test
    @Order(6)
    @DisplayName("Test - Validar Fecha Inválida")
    void testValidarFechaInvalida() {
        assertFalse(ValidadorEntrada.validarFecha(""));
        assertFalse(ValidadorEntrada.validarFecha("32/01/2024"));
        assertFalse(ValidadorEntrada.validarFecha("01/13/2024"));
        assertFalse(ValidadorEntrada.validarFecha("29/02/2023")); // No bisiesto
        assertFalse(ValidadorEntrada.validarFecha("abc"));
        assertFalse(ValidadorEntrada.validarFecha("2024/01/01"));
    }
    
    @Test
    @Order(7)
    @DisplayName("Test - Validar Hora Válida")
    void testValidarHoraValida() {
        assertTrue(ValidadorEntrada.validarHora("00:00"));
        assertTrue(ValidadorEntrada.validarHora("23:59"));
        assertTrue(ValidadorEntrada.validarHora("12:30"));
        assertTrue(ValidadorEntrada.validarHora("09:15"));
    }
    
    @Test
    @Order(8)
    @DisplayName("Test - Validar Hora Inválida")
    void testValidarHoraInvalida() {
        assertFalse(ValidadorEntrada.validarHora(""));
        assertFalse(ValidadorEntrada.validarHora("24:00"));
        assertFalse(ValidadorEntrada.validarHora("12:60"));
        assertFalse(ValidadorEntrada.validarHora("abc"));
        assertFalse(ValidadorEntrada.validarHora("12"));
        assertFalse(ValidadorEntrada.validarHora("12:30:45"));
    }
    
    @Test
    @Order(9)
    @DisplayName("Test - Validar String No Vacío")
    void testValidarStringNoVacio() {
        assertTrue(ValidadorEntrada.validarStringNoVacio("Test"));
        assertTrue(ValidadorEntrada.validarStringNoVacio("Hola Mundo"));
        assertTrue(ValidadorEntrada.validarStringNoVacio("123"));
        assertTrue(ValidadorEntrada.validarStringNoVacio(" espacio "));
        
        assertFalse(ValidadorEntrada.validarStringNoVacio(""));
        assertFalse(ValidadorEntrada.validarStringNoVacio("   "));
        assertFalse(ValidadorEntrada.validarStringNoVacio("\t"));
        assertFalse(ValidadorEntrada.validarStringNoVacio("\n"));
    }
    
    @Test
    @Order(10)
    @DisplayName("Test - Validar Número Positivo")
    void testValidarNumeroPositivo() {
        assertTrue(ValidadorEntrada.validarNumeroPositivo(1));
        assertTrue(ValidadorEntrada.validarNumeroPositivo(100));
        assertTrue(ValidadorEntrada.validarNumeroPositivo(999999));
        
        assertFalse(ValidadorEntrada.validarNumeroPositivo(0));
        assertFalse(ValidadorEntrada.validarNumeroPositivo(-1));
        assertFalse(ValidadorEntrada.validarNumeroPositivo(-100));
    }
    
    @Test
    @Order(11)
    @DisplayName("Test - Leer String Válido")
    void testLeerStringValido() {
        String input = "Test String\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        
        String resultado = ValidadorEntrada.leerStringValido("Mensaje de prueba: ");
        assertEquals("Test String", resultado);
    }
    
    @Test
    @Order(12)
    @DisplayName("Test - Leer Entero Válido")
    void testLeerEnteroValido() {
        String input = "42\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        
        int resultado = ValidadorEntrada.leerEnteroValido("Ingrese número: ");
        assertEquals(42, resultado);
    }
    
    @Test
    @Order(13)
    @DisplayName("Test - Leer RUN con Validación")
    void testLeerRunConValidacion() {
        String input = "12345678\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        
        int resultado = ValidadorEntrada.leerRunValido("Ingrese RUN: ");
        assertEquals(12345678, resultado);
    }
    
    @Test
    @Order(14)
    @DisplayName("Test - Leer Fecha con Validación")
    void testLeerFechaConValidacion() {
        String input = "01/01/2024\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        
        String resultado = ValidadorEntrada.leerFechaValida("Ingrese fecha: ");
        assertEquals("01/01/2024", resultado);
    }
    
    @Test
    @Order(15)
    @DisplayName("Test - Validaciones Combinadas")
    void testValidacionesCombinadas() {
        // Test de múltiples validaciones en secuencia
        assertTrue(ValidadorEntrada.validarRun(12345678) && 
                   ValidadorEntrada.validarTelefono(912345678));
        
        assertTrue(ValidadorEntrada.validarFecha("01/01/2024") && 
                   ValidadorEntrada.validarHora("09:00"));
        
        assertTrue(ValidadorEntrada.validarStringNoVacio("Test") && 
                   ValidadorEntrada.validarNumeroPositivo(10));
    }
}
