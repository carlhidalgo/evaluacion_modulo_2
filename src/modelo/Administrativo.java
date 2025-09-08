package modelo;

public class Administrativo extends Usuario {
    private String area;
    private String experienciaPrevia;

    public Administrativo() {
        super();
        this.area = "";
        this.experienciaPrevia = "";
    }

    public Administrativo(String nombre, java.util.Date fechaNacimiento, int run, String area, String experienciaPrevia) {
        super(nombre, fechaNacimiento, run);
        setArea(area);
        setExperienciaPrevia(experienciaPrevia);
    }

    public String getArea() { return area; }
    public void setArea(String area) {
        if (area != null && area.length() >= 5 && area.length() <= 20) this.area = area;
        else throw new IllegalArgumentException("Área debe tener entre 5 y 20 caracteres");
    }
    public String getExperienciaPrevia() { return experienciaPrevia; }
    public void setExperienciaPrevia(String experienciaPrevia) {
        if (experienciaPrevia != null && experienciaPrevia.length() <= 100) this.experienciaPrevia = experienciaPrevia;
        else throw new IllegalArgumentException("Experiencia previa máximo 100 caracteres");
    }

    @Override
    public void analizarUsuario() {
        super.analizarUsuario();
        System.out.println("Área: " + area);
        System.out.println("Experiencia previa: " + experienciaPrevia);
    }

    @Override
    public String toString() {
        return "Administrativo{area='" + area + "', experienciaPrevia='" + experienciaPrevia + "'}";
    }
}
