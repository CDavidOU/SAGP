package utez.edu.mx.sagp.model.peritos;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Perito {

    private String idPerito;

    private String nombre;
    private String apellidos;
    private String correo;
    private String telefono;

    private String numeroCedula;
    private String idMunicipio;
    private String idEspecialidad;

    private boolean activo;
    private boolean disponible;

    private int cargaActiva;

    private LocalDate fechaBaja;

    private List<EspecialidadPerito> especialidades;

    public Perito() {
        this.especialidades = new ArrayList<>();
        this.activo = true;
        this.disponible = true;
        this.cargaActiva = 0;
    }

    // Constructor compatible con el modelo anterior
    public Perito(
            String idPerito,
            String nombreCompleto,
            String correo,
            String telefono,
            boolean disponible,
            int cargaActiva,
            List<EspecialidadPerito> especialidades
    ) {

        this();

        this.idPerito = idPerito;
        setNombreCompleto(nombreCompleto);

        this.correo = correo;
        this.telefono = telefono;
        this.disponible = disponible;
        this.cargaActiva = cargaActiva;

        setEspecialidades(especialidades);
    }

    public String getIdPerito() {
        return idPerito;
    }

    public void setIdPerito(String idPerito) {
        this.idPerito = idPerito;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    // Mantener compatibilidad con las vistas anteriores
    public String getNombreCompleto() {

        String nombreCompleto =
                ((nombre != null ? nombre : "") + " " +
                        (apellidos != null ? apellidos : "")).trim();

        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {

        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            this.nombre = "";
            this.apellidos = "";
            return;
        }

        String texto = nombreCompleto.trim();
        int posicion = texto.lastIndexOf(' ');

        if (posicion > 0) {
            this.nombre = texto.substring(0, posicion).trim();
            this.apellidos = texto.substring(posicion + 1).trim();
        } else {
            this.nombre = texto;
            this.apellidos = "";
        }
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getNumeroCedula() {
        return numeroCedula;
    }

    public void setNumeroCedula(String numeroCedula) {
        this.numeroCedula = numeroCedula;
    }

    public String getIdMunicipio() {
        return idMunicipio;
    }

    public void setIdMunicipio(String idMunicipio) {
        this.idMunicipio = idMunicipio;
    }

    public String getIdEspecialidad() {
        return idEspecialidad;
    }

    public void setIdEspecialidad(String idEspecialidad) {
        this.idEspecialidad = idEspecialidad;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {

        this.activo = activo;

        if (activo) {
            this.fechaBaja = null;
        } else if (this.fechaBaja == null) {
            this.fechaBaja = LocalDate.now();
        }
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public int getCargaActiva() {
        return cargaActiva;
    }

    public void setCargaActiva(int cargaActiva) {
        this.cargaActiva = cargaActiva;
    }

    public LocalDate getFechaBaja() {
        return fechaBaja;
    }

    public void setFechaBaja(LocalDate fechaBaja) {

        this.fechaBaja = fechaBaja;

        if (fechaBaja != null) {
            this.activo = false;
        }
    }

    public List<EspecialidadPerito> getEspecialidades() {
        return especialidades;
    }

    public void setEspecialidades(
            List<EspecialidadPerito> especialidades
    ) {

        this.especialidades = especialidades != null
                ? new ArrayList<>(especialidades)
                : new ArrayList<>();
    }
}
