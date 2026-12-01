package utez.edu.mx.sagp.model.admin.asignacionmanual;

public class PeritoDisponibleModel {
    private int idPerito;
    private int idEspecialidad;
    private String numeroCedula;
    private int disponible;
    private int cargaActiva;
    private String correo;

    public int getIdPerito() { return idPerito; }
    public void setIdPerito(int idPerito) { this.idPerito = idPerito; }

    public int getIdEspecialidad() { return idEspecialidad; }
    public void setIdEspecialidad(int idEspecialidad) { this.idEspecialidad = idEspecialidad; }

    public String getNumeroCedula() { return numeroCedula; }
    public void setNumeroCedula(String numeroCedula) { this.numeroCedula = numeroCedula; }

    public int getDisponible() { return disponible; }
    public void setDisponible(int disponible) { this.disponible = disponible; }

    public int getCargaActiva() { return cargaActiva; }
    public void setCargaActiva(int cargaActiva) { this.cargaActiva = cargaActiva; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
}