package modelo;

public class Revision {
    private int identificador;
    private int idVisitaTerreno;
    private String nombreRevision;
    private String detalle;
    private int estado; // 1: sin problemas, 2: con observaciones, 3: no aprueba

    public Revision() {
        this.identificador = 0;
        this.idVisitaTerreno = 0;
        this.nombreRevision = "";
        this.detalle = "";
        this.estado = 1;
    }

    public Revision(int identificador, int idVisitaTerreno, String nombreRevision, String detalle, int estado) {
        setIdentificador(identificador);
        setIdVisitaTerreno(idVisitaTerreno);
        setNombreRevision(nombreRevision);
        setDetalle(detalle);
        setEstado(estado);
    }

    public int getIdentificador() { return identificador; }
    public void setIdentificador(int identificador) {
        if (identificador > 0) this.identificador = identificador;
        else throw new IllegalArgumentException("Identificador obligatorio");
    }
    public int getIdVisitaTerreno() { return idVisitaTerreno; }
    public void setIdVisitaTerreno(int idVisitaTerreno) {
        if (idVisitaTerreno > 0) this.idVisitaTerreno = idVisitaTerreno;
        else throw new IllegalArgumentException("ID visita terreno obligatorio");
    }
    public String getNombreRevision() { return nombreRevision; }
    public void setNombreRevision(String nombreRevision) {
        if (nombreRevision != null && nombreRevision.length() >= 10 && nombreRevision.length() <= 50) this.nombreRevision = nombreRevision;
        else throw new IllegalArgumentException("Nombre revisión debe tener entre 10 y 50 caracteres");
    }
    public String getDetalle() { return detalle; }
    public void setDetalle(String detalle) {
        if (detalle != null && detalle.length() <= 100) this.detalle = detalle;
        else throw new IllegalArgumentException("Detalle máximo 100 caracteres");
    }
    public int getEstado() { return estado; }
    public void setEstado(int estado) {
        if (estado == 1 || estado == 2 || estado == 3) this.estado = estado;
        else throw new IllegalArgumentException("Estado debe ser 1, 2 o 3");
    }

    @Override
    public String toString() {
        return "Revision{identificador=" + identificador + ", idVisitaTerreno=" + idVisitaTerreno + ", nombreRevision='" + nombreRevision + "', detalle='" + detalle + "', estado=" + estado + "}";
    }
}
