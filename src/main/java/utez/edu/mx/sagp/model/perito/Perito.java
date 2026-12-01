package utez.edu.mx.sagp.model.perito;

public class Perito {
    private int idPerito;
    private int idUsuario;
    private int idEspecialidad;
    private int idMunicipio;
    private String numeroCedula;
    private boolean disponible;
    private int cargaActiva;

    // Auxiliares para mostrar en pantalla
    private String nombreCompleto;
    private String especialidadNombre;
    private String municipioNombre;

    public Perito() {}

    public Perito(int idPerito, String nombreCompleto, String numeroCedula,
                  String especialidadNombre, String municipioNombre, boolean disponible, int cargaActiva) {
        this.idPerito = idPerito;
        this.nombreCompleto = nombreCompleto;
        this.numeroCedula = numeroCedula;
        this.especialidadNombre = especialidadNombre;
        this.municipioNombre = municipioNombre;
        this.disponible = disponible;
        this.cargaActiva = cargaActiva;
    }

    // Getters y Setters
    public int getIdPerito() { return idPerito; }
    public void setIdPerito(int idPerito) { this.idPerito = idPerito; }
    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }
    public int getIdEspecialidad() { return idEspecialidad; }
    public void setIdEspecialidad(int idEspecialidad) { this.idEspecialidad = idEspecialidad; }
    public int getIdMunicipio() { return idMunicipio; }
    public void setIdMunicipio(int idMunicipio) { this.idMunicipio = idMunicipio; }
    public String getNumeroCedula() { return numeroCedula; }
    public void setNumeroCedula(String numeroCedula) { this.numeroCedula = numeroCedula; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
    public int getCargaActiva() { return cargaActiva; }
    public void setCargaActiva(int cargaActiva) { this.cargaActiva = cargaActiva; }
    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
    public String getEspecialidadNombre() { return especialidadNombre; }
    public void setEspecialidadNombre(String especialidadNombre) { this.especialidadNombre = especialidadNombre; }
    public String getMunicipioNombre() { return municipioNombre; }
    public void setMunicipioNombre(String municipioNombre) { this.municipioNombre = municipioNombre; }
}
