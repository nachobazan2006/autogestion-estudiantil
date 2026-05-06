package autogestionestudiantil.entidades;

import autogestionestudiantil.interfaces.Evaluable;
import java.util.ArrayList;
import java.util.List;

public class InscripcionMateria implements Evaluable {

    private Materia materia;
    private int totalClases;
    private int clasesAsistidas;
    private ArrayList<Double> notas;

    public InscripcionMateria(Materia materia) {
        setMateria(materia);
        this.notas = new ArrayList<Double>();
    }

    public Materia getMateria() {
        return materia;
    }

    public final void setMateria(Materia materia) {
        if (materia == null) {
            throw new IllegalArgumentException("La materia no puede ser nula.");
        }
        this.materia = materia;
    }

    public int getTotalClases() {
        return totalClases;
    }

    public int getClasesAsistidas() {
        return clasesAsistidas;
    }

    public List<Double> getNotas() {
        return new ArrayList<Double>(notas);
    }

    public void registrarAsistencia(boolean presente) {
        totalClases++;
        if (presente) {
            clasesAsistidas++;
        }
    }

    public void agregarNota(double nota) {
        if (nota < 0 || nota > 10) {
            throw new IllegalArgumentException("La nota debe estar entre 0 y 10.");
        }
        notas.add(nota);
    }

    public double getPorcentajeAsistencia() {
        if (totalClases == 0) {
            return 0;
        }
        return (clasesAsistidas * 100.0) / totalClases;
    }

    @Override
    public String getCondicion() {
        return getPorcentajeAsistencia() >= 75 ? "Regular" : "Libre";
    }

    @Override
    public double getPromedio() {
        if (notas.isEmpty()) {
            return 0;
        }

        double suma = 0;
        for (Double nota : notas) {
            suma += nota;
        }
        return suma / notas.size();
    }

    @Override
    public boolean estaAprobada() {
        return getPromedio() >= 6 && "Regular".equals(getCondicion());
    }
}
