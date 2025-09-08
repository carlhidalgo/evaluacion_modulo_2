package modelo;

import java.util.Date;

/**
 * Test class for error handling validation
 */
public class PruebaManejadorErrores {
    public static void main(String[] args) {
        System.out.println("=== PRUEBAS DE MANEJO DE ERRORES ===\n");
        
        // Test 1: Validación de enteros
        System.out.println("Test 1: Validación de enteros");
        try {
            ValidadorEntrada.validarEntero("abc", "Test campo");
        } catch (Exception e) {
            System.out.println("✓ Error capturado correctamente: " + e.getMessage());
        }
        
        // Test 2: Validación de rango
        System.out.println("\nTest 2: Validación de rango");
        try {
            ValidadorEntrada.validarEnteroEnRango("150", "Edad", 0, 149);
        } catch (Exception e) {
            System.out.println("✓ Error capturado correctamente: " + e.getMessage());
        }
        
        // Test 3: Validación de fecha
        System.out.println("\nTest 3: Validación de fecha");
        try {
            ValidadorEntrada.validarFecha("30/02/2023", "Fecha de nacimiento");
        } catch (Exception e) {
            System.out.println("✓ Error capturado correctamente: " + e.getMessage());
        }
        
        // Test 4: Validación de texto
        System.out.println("\nTest 4: Validación de texto");
        try {
            ValidadorEntrada.validarTexto("abc", "Nombre", 10, 50);
        } catch (Exception e) {
            System.out.println("✓ Error capturado correctamente: " + e.getMessage());
        }
        
        // Test 5: Validación de día de la semana
        System.out.println("\nTest 5: Validación de día de la semana");
        try {
            ValidadorEntrada.validarDiaSemana("domingo"); // Válido
            System.out.println("✓ Día válido aceptado: domingo");
        } catch (Exception e) {
            System.out.println("✗ Error inesperado: " + e.getMessage());
        }
        
        try {
            ValidadorEntrada.validarDiaSemana("invalid");
        } catch (Exception e) {
            System.out.println("✓ Error capturado correctamente: " + e.getMessage());
        }
        
        // Test 6: Validación de hora
        System.out.println("\nTest 6: Validación de hora");
        try {
            ValidadorEntrada.validarHora("09:30"); // Válido
            System.out.println("✓ Hora válida aceptada: 09:30");
        } catch (Exception e) {
            System.out.println("✗ Error inesperado: " + e.getMessage());
        }
        
        try {
            ValidadorEntrada.validarHora("25:30"); // Inválido
        } catch (Exception e) {
            System.out.println("✓ Error capturado correctamente: " + e.getMessage());
        }
        
        // Test 7: Validación de sistema de salud
        System.out.println("\nTest 7: Validación de sistema de salud");
        try {
            int sistema = ValidadorEntrada.validarSistemaSalud("1");
            System.out.println("✓ Sistema de salud válido: " + sistema);
        } catch (Exception e) {
            System.out.println("✗ Error inesperado: " + e.getMessage());
        }
        
        try {
            ValidadorEntrada.validarSistemaSalud("3"); // Inválido
        } catch (Exception e) {
            System.out.println("✓ Error capturado correctamente: " + e.getMessage());
        }
        
        // Test 8: Probar creación de cliente con datos inválidos
        System.out.println("\nTest 8: Creación de cliente con datos inválidos");
        try {
            Date fecha = ValidadorEntrada.validarFecha("15/05/1985", "Fecha");
            Cliente cliente = new Cliente("abc", fecha, 12345678, 87654321, "Juan", "Perez", "+56912345678", "AFP", 1, "Dirección", "Comuna", 35);
        } catch (Exception e) {
            System.out.println("✓ Error capturado en validación del constructor: " + e.getMessage());
        }
        
        System.out.println("\n=== TODAS LAS PRUEBAS DE MANEJO DE ERRORES COMPLETADAS ===");
    }
}
