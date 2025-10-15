package modelo;

public class Capacitacion {
    private int identificador;
    private int rutCliente;
    private String dia;
    private String hora;
    private String lugar;
    private String duracion;
    private int cantidadAsistentes;

    public Capacitacion() {
        this.identificador = 0;
        this.rutCliente = 0;
        this.dia = "";
        this.hora = "";
        this.lugar = "";
        this.duracion = "";
        this.cantidadAsistentes = 0;
    }

    public Capacitacion(int identificador, int rutCliente, String dia, String hora, String lugar, String duracion, int cantidadAsistentes) {
        setIdentificador(identificador);
        setRutCliente(rutCliente);
        setDia(dia);
        setHora(hora);
        setLugar(lugar);
        setDuracion(duracion);
        setCantidadAsistentes(cantidadAsistentes);
    }

    public int getIdentificador() { return identificador; }
    public void setIdentificador(int identificador) {
        if (identificador > 0) this.identificador = identificador;
        else throw new IllegalArgumentException("Identificador obligatorio");
    }
    public int getRutCliente() { return rutCliente; }
    public void setRutCliente(int rutCliente) {
        if (rutCliente > 0) this.rutCliente = rutCliente;
        else throw new IllegalArgumentException("RUT cliente obligatorio");
    }
    public String getDia() { return dia; }
    public void setDia(String dia) {
        if (dia == null) throw new IllegalArgumentException("Día obligatorio");
        // Normalize accents and whitespace to compare reliably
        String normalized = removeAccents(dia.trim().toLowerCase());
        String[] diasValidos = {"lunes","martes","miercoles","jueves","viernes","sabado","domingo"};
        boolean valido = false;
        for (String d : diasValidos) if (d.equalsIgnoreCase(normalized)) { valido = true; break; }
        if (valido) this.dia = normalized;
        else throw new IllegalArgumentException("Día debe ser entre lunes y domingo. Valor ingresado: '" + dia + "'");
    }
    public String getHora() { return hora; }
    public void setHora(String hora) {
        if (hora != null && hora.matches("^([01]?\\d|2[0-3]):[0-5]\\d$")) {
            this.hora = hora;
        } else {
            throw new IllegalArgumentException("Hora debe ser válida en formato HH:MM");
        }
    }
    public String getLugar() { return lugar; }
    public void setLugar(String lugar) {
        if (lugar != null && lugar.length() >= 10 && lugar.length() <= 50) this.lugar = lugar;
        else throw new IllegalArgumentException("Lugar debe tener entre 10 y 50 caracteres");
    }
    public String getDuracion() { return duracion; }
    public void setDuracion(String duracion) {
        if (duracion != null && duracion.length() <= 70) this.duracion = duracion;
        else throw new IllegalArgumentException("Duración máximo 70 caracteres");
    }
    public int getCantidadAsistentes() { return cantidadAsistentes; }
    public void setCantidadAsistentes(int cantidadAsistentes) {
        if (cantidadAsistentes > 0 && cantidadAsistentes < 1000) this.cantidadAsistentes = cantidadAsistentes;
        else throw new IllegalArgumentException("Cantidad de asistentes debe ser menor que 1000");
    }

    public String mostrarDetalle() {
        return "La capacitación será en " + lugar + " a las " + hora + " del día " + dia + ", y durará " + duracion;
    }

    @Override
    public String toString() {
        return "Capacitacion{identificador=" + identificador + ", rutCliente=" + rutCliente + ", dia='" + dia + "', hora='" + hora + "', lugar='" + lugar + "', duracion='" + duracion + "', cantidadAsistentes=" + cantidadAsistentes + "}";
    }

    // Helper: remove common Spanish accents to allow flexible input
    private String removeAccents(String input) {
        return input.replace('á','a').replace('é','e').replace('í','i').replace('ó','o').replace('ú','u').replace('Á','A').replace('É','E').replace('Í','I').replace('Ó','O').replace('Ú','U').replace('ü','u').replace('Ü','U');
    }
}
