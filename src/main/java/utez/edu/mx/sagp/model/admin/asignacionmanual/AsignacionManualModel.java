package utez.edu.mx.sagp.model.admin.asignacionmanual;

public class AsignacionManualModel {
    private int idSolicitud;
    private int idEspecialidad;
    private String folio;
    private String municipio;
    private String juzgadoOrigen;
    private String numeroExpediente;
    private String estado;
    private String especialidad;
    private Integer idPeritoActual;
    private String peritoActualLabel;

    public int getIdSolicitud() { return idSolicitud; }
    public void setIdSolicitud(int idSolicitud) { this.idSolicitud = idSolicitud; }

    public int getIdEspecialidad() { return idEspecialidad; }
    public void setIdEspecialidad(int idEspecialidad) { this.idEspecialidad = idEspecialidad; }

    public String getFolio() { return folio; }
    public void setFolio(String folio) { this.folio = folio; }

    public String getMunicipio() { return municipio; }
    public void setMunicipio(String municipio) { this.municipio = municipio; }

    public String getJuzgadoOrigen() { return juzgadoOrigen; }
    public void setJuzgadoOrigen(String juzgadoOrigen) { this.juzgadoOrigen = juzgadoOrigen; }

    public String getNumeroExpediente() { return numeroExpediente; }
    public void setNumeroExpediente(String numeroExpediente) { this.numeroExpediente = numeroExpediente; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public Integer getIdPeritoActual() { return idPeritoActual; }
    public void setIdPeritoActual(Integer idPeritoActual) { this.idPeritoActual = idPeritoActual; }

    public String getPeritoActualLabel() { return peritoActualLabel; }
    public void setPeritoActualLabel(String peritoActualLabel) { this.peritoActualLabel = peritoActualLabel; }

    public boolean isTienePerito() {
        return idPeritoActual != null;
    }
}
