package utez.edu.mx.sagp.model.admin;

import java.time.LocalDateTime;

public class Solicitud {
    // Campos exactos de la tabla Solicitudes
    private int idSolicitud;
    private int idMunicipio;
    private int idEspecialidad;
    private int idAdminRegistro;
    private String folio;
    private String juzgadoOrigen;
    private String numeroExpediente;
    private String descripcionCaso;
    private LocalDateTime fechaRegistro;
    private LocalDateTime fechaLimite;
    private String estado; // "Pendiente", "En proceso", "Finalizada", "Cancelada"

    // Campos auxiliares (para mostrar en las vistas sin perder estructura)
    private String municipioNombre;
    private String materiaEspecialidad;
    private String fechaFormateada;
    private int idPeritoAsignado;
    private String nombrePeritoAsignado;
    private String rutaArchivoPdf;
    private String fechaEntregaFormateada;

    public Solicitud() {}

    public Solicitud(int idSolicitud, String folio, String juzgadoOrigen, String numeroExpediente,
                     String municipioNombre, String materiaEspecialidad, String descripcionCaso,
                     String fechaFormateada, String estado, int idPeritoAsignado,
                     String nombrePeritoAsignado, String rutaArchivoPdf, String fechaEntregaFormateada) {
        this.idSolicitud = idSolicitud;
        this.folio = folio;
        this.juzgadoOrigen = juzgadoOrigen;
        this.numeroExpediente = numeroExpediente;
        this.municipioNombre = municipioNombre;
        this.materiaEspecialidad = materiaEspecialidad;
        this.descripcionCaso = descripcionCaso;
        this.fechaFormateada = fechaFormateada;
        this.estado = estado;
        this.idPeritoAsignado = idPeritoAsignado;
        this.nombrePeritoAsignado = nombrePeritoAsignado;
        this.rutaArchivoPdf = rutaArchivoPdf;
        this.fechaEntregaFormateada = fechaEntregaFormateada;
    }

    // Alias compatibles con tu JSP actual
    public String getNumeroSolicitud() { return this.folio; }
    public String getFecha() { return this.fechaFormateada; }

    // Getters y Setters
    public int getIdSolicitud() { return idSolicitud; }
    public void setIdSolicitud(int idSolicitud) { this.idSolicitud = idSolicitud; }
    public int getIdMunicipio() { return idMunicipio; }
    public void setIdMunicipio(int idMunicipio) { this.idMunicipio = idMunicipio; }
    public int getIdEspecialidad() { return idEspecialidad; }
    public void setIdEspecialidad(int idEspecialidad) { this.idEspecialidad = idEspecialidad; }
    public int getIdAdminRegistro() { return idAdminRegistro; }
    public void setIdAdminRegistro(int idAdminRegistro) { this.idAdminRegistro = idAdminRegistro; }
    public String getFolio() { return folio; }
    public void setFolio(String folio) { this.folio = folio; }
    public String getJuzgadoOrigen() { return juzgadoOrigen; }
    public void setJuzgadoOrigen(String juzgadoOrigen) { this.juzgadoOrigen = juzgadoOrigen; }
    public String getNumeroExpediente() { return numeroExpediente; }
    public void setNumeroExpediente(String numeroExpediente) { this.numeroExpediente = numeroExpediente; }
    public String getDescripcionCaso() { return descripcionCaso; }
    public void setDescripcionCaso(String descripcionCaso) { this.descripcionCaso = descripcionCaso; }
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }
    public LocalDateTime getFechaLimite() { return fechaLimite; }
    public void setFechaLimite(LocalDateTime fechaLimite) { this.fechaLimite = fechaLimite; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getMunicipioNombre() { return municipioNombre; }
    public void setMunicipioNombre(String municipioNombre) { this.municipioNombre = municipioNombre; }
    public String getMateriaEspecialidad() { return materiaEspecialidad; }
    public void setMateriaEspecialidad(String materiaEspecialidad) { this.materiaEspecialidad = materiaEspecialidad; }
    public String getFechaFormateada() { return fechaFormateada; }
    public void setFechaFormateada(String fechaFormateada) { this.fechaFormateada = fechaFormateada; }
    public int getIdPeritoAsignado() { return idPeritoAsignado; }
    public void setIdPeritoAsignado(int idPeritoAsignado) { this.idPeritoAsignado = idPeritoAsignado; }
    public String getNombrePeritoAsignado() { return nombrePeritoAsignado; }
    public void setNombrePeritoAsignado(String nombrePeritoAsignado) { this.nombrePeritoAsignado = nombrePeritoAsignado; }
    public String getRutaArchivoPdf() { return rutaArchivoPdf; }
    public void setRutaArchivoPdf(String rutaArchivoPdf) { this.rutaArchivoPdf = rutaArchivoPdf; }
    public String getFechaEntregaFormateada() { return fechaEntregaFormateada; }
    public void setFechaEntregaFormateada(String fechaEntregaFormateada) { this.fechaEntregaFormateada = fechaEntregaFormateada; }
}
