package modelo;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.InputMismatchException;

/**
 * Utility class for input validation and error handling
 */
public class ValidadorEntrada {
    
    public static int validarEntero(String input, String campo) throws NumberFormatException {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new NumberFormatException("Error: " + campo + " debe ser un número entero válido. Valor ingresado: '" + input + "'");
        }
    }
    
    public static int validarEnteroEnRango(String input, String campo, int min, int max) throws NumberFormatException, IllegalArgumentException {
        int valor = validarEntero(input, campo);
        if (valor < min || valor > max) {
            throw new IllegalArgumentException("Error: " + campo + " debe estar entre " + min + " y " + max + ". Valor ingresado: " + valor);
        }
        return valor;
    }
    
    public static Date validarFecha(String input, String campo) throws ParseException {
        try {
            SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
            formatter.setLenient(false); // Strict date parsing
            return formatter.parse(input.trim());
        } catch (ParseException e) {
            throw new ParseException("Error: " + campo + " debe tener formato DD/MM/AAAA válido. Valor ingresado: '" + input + "'", e.getErrorOffset());
        }
    }
    
    public static String validarTexto(String input, String campo, int minLength, int maxLength) throws IllegalArgumentException {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: " + campo + " es obligatorio y no puede estar vacío.");
        }
        
        String texto = input.trim();
        if (texto.length() < minLength || texto.length() > maxLength) {
            throw new IllegalArgumentException("Error: " + campo + " debe tener entre " + minLength + " y " + maxLength + " caracteres. Longitud actual: " + texto.length());
        }
        return texto;
    }
    
    public static String validarTextoOpcional(String input, String campo, int maxLength) throws IllegalArgumentException {
        if (input == null || input.trim().isEmpty()) {
            return "";
        }
        
        String texto = input.trim();
        if (texto.length() > maxLength) {
            throw new IllegalArgumentException("Error: " + campo + " no puede tener más de " + maxLength + " caracteres. Longitud actual: " + texto.length());
        }
        return texto;
    }
    
    public static String validarTelefono(String input) throws IllegalArgumentException {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: Teléfono es obligatorio.");
        }
        return input.trim();
    }
    
    public static String validarDiaSemana(String input) throws IllegalArgumentException {
        String[] diasValidos = {"lunes", "martes", "miercoles", "jueves", "viernes", "sabado", "domingo"};
        String dia = input.trim().toLowerCase();
        
        for (String diaValido : diasValidos) {
            if (dia.equals(diaValido)) {
                return dia;
            }
        }
        
        throw new IllegalArgumentException("Error: Día debe ser uno de los siguientes: lunes, martes, miercoles, jueves, viernes, sabado, domingo. Valor ingresado: '" + input + "'");
    }
    
    public static String validarHora(String input) throws IllegalArgumentException {
        String hora = input.trim();
        if (!hora.matches("^([0-1]?[0-9]|2[0-3]):[0-5][0-9]$")) {
            throw new IllegalArgumentException("Error: Hora debe tener formato HH:MM válido (00:00 - 23:59). Valor ingresado: '" + input + "'");
        }
        return hora;
    }
    
    public static int validarSistemaSalud(String input) throws IllegalArgumentException {
        int sistema = validarEntero(input, "Sistema de salud");
        if (sistema != 1 && sistema != 2) {
            throw new IllegalArgumentException("Error: Sistema de salud debe ser 1 (Fonasa) o 2 (Isapre). Valor ingresado: " + sistema);
        }
        return sistema;
    }
    
    public static void mostrarError(Exception e) {
        System.out.println("\n⚠️  " + e.getMessage());
        System.out.println("Por favor, intente nuevamente con un valor válido.\n");
    }
    
    public static void mostrarMensajeExito(String mensaje) {
        System.out.println("\n✅ " + mensaje + "\n");
    }
    
    public static void mostrarMensajeInfo(String mensaje) {
        System.out.println("\nℹ️  " + mensaje + "\n");
    }
}
