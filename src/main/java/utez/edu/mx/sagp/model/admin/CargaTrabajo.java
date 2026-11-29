package utez.edu.mx.sagp.model.admin;

import utez.edu.mx.sagp.model.perito.Perito;
import java.util.List;

public class CargaTrabajo {
    private String materia;
    private String especialidad;
    private List<Perito> peritosFiltrados;
    private Perito peritoMenorCarga;
    private int cargaMaxima;

    public CargaTrabajo() {}

    public CargaTrabajo(String materia, String especialidad, List<Perito> peritosFiltrados,
                        Perito peritoMenorCarga, int cargaMaxima) {
        this.materia = materia;
        this.especialidad = especialidad;
        this.peritosFiltrados = peritosFiltrados;
        this.peritoMenorCarga = peritoMenorCarga;
        this.cargaMaxima = cargaMaxima;
    }

    public String getMateria() { return materia; }
    public void setMateria(String materia) { this.materia = materia; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public List<Perito> getPeritosFiltrados() { return peritosFiltrados; }
    public void setPeritosFiltrados(List<Perito> peritosFiltrados) { this.peritosFiltrados = peritosFiltrados; }

    public Perito getPeritoMenorCarga() { return peritoMenorCarga; }
    public void setPeritoMenorCarga(Perito peritoMenorCarga) { this.peritoMenorCarga = peritoMenorCarga; }

    public int getCargaMaxima() { return cargaMaxima; }
    public void setCargaMaxima(int cargaMaxima) { this.cargaMaxima = cargaMaxima; }
}