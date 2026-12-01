package utez.edu.mx.sagp.model.peritos;

public class EspecialidadPerito {

    private String idMateria;
    private String materia;

    private String idEspecialidad;
    private String especialidad;

    private boolean esPrincipal;

    public EspecialidadPerito() {
    }

    // Constructor compatible con el código anterior
    public EspecialidadPerito(String materia, String especialidad) {
        this.materia = materia;
        this.especialidad = especialidad;
        this.esPrincipal = false;
    }

    // Constructor para trabajar con los identificadores de Oracle
    public EspecialidadPerito(
            String idMateria,
            String materia,
            String idEspecialidad,
            String especialidad,
            boolean esPrincipal
    ) {
        this.idMateria = idMateria;
        this.materia = materia;
        this.idEspecialidad = idEspecialidad;
        this.especialidad = especialidad;
        this.esPrincipal = esPrincipal;
    }

    // ID de materia
    public String getIdMateria() {
        return idMateria;
    }

    public void setIdMateria(String idMateria) {
        this.idMateria = idMateria;
    }

    // Nombre de materia
    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    // ID de especialidad
    public String getIdEspecialidad() {
        return idEspecialidad;
    }

    public void setIdEspecialidad(String idEspecialidad) {
        this.idEspecialidad = idEspecialidad;
    }

    // Nombre de especialidad
    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    // Especialidad principal
    public boolean isEsPrincipal() {
        return esPrincipal;
    }

    public boolean getEsPrincipal() {
        return esPrincipal;
    }

    public void setEsPrincipal(boolean esPrincipal) {
        this.esPrincipal = esPrincipal;
    }

    // Compatibilidad con PeritoDao
    public boolean isPrincipal() {
        return esPrincipal;
    }

    public void setPrincipal(boolean principal) {
        this.esPrincipal = principal;
    }

    // Mostrar materia y especialidad
    @Override
    public String toString() {
        return materia + " / " + especialidad;
    }
}
