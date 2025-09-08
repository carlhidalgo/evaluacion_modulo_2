package modelo;

import java.text.SimpleDateFormat;
import java.util.Date;

public class VisitaTerreno {
    private int identificador;
    private int rutCliente;
    private Date dia;
    private String hora;
    private String lugar;
    private String comentarios;

    public VisitaTerreno() {
        this.identificador = 0;
        this.rutCliente = 0;
        this.dia = new Date();
        this.hora = "";
        this.lugar = "";
        this.comentarios = "";
    }

    public VisitaTerreno(int identificador, int rutCliente, Date dia, String hora, String lugar, String comentarios) {
        setIdentificador(identificador);
        setRutCliente(rutCliente);
        setDia(dia);
        setHora(hora);
        setLugar(lugar);
        setComentarios(comentarios);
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
    public Date getDia() { return dia; }
    public void setDia(Date dia) {
        if (dia != null) this.dia = dia;
        else throw new IllegalArgumentException("Día obligatorio");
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
    public String getComentarios() { return comentarios; }
    public void setComentarios(String comentarios) {
        if (comentarios != null && comentarios.length() <= 100) this.comentarios = comentarios;
        else throw new IllegalArgumentException("Comentarios máximo 100 caracteres");
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        return "VisitaTerreno{identificador=" + identificador + ", rutCliente=" + rutCliente + ", dia='" + sdf.format(dia) + "', hora='" + hora + "', lugar='" + lugar + "', comentarios='" + comentarios + "'}";
    }
}
