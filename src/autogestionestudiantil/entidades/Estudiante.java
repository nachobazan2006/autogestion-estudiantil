package autogestionestudiantil.entidades;

import autogestionestudiantil.interfaces.Consultable;
import java.util.ArrayList;

public class Estudiante extends PersonaAcademica implements Consultable {

    private String carrera;
    private int anioIngreso;
    private ArrayList<InscripcionMateria> materias;

    public Estudiante(String nombre, String legajo, String carrera, int anioIngreso) {
        super(nombre, legajo);
        setCarrera(carrera);
        setAnioIngreso(anioIngreso);
        this.materias = new ArrayList<InscripcionMateria>();
    }

    public String getCarrera() {
        return carrera;
    }

    public final void setCarrera(String carrera) {
        if (carrera == null || carrera.trim().isEmpty()) {
            throw new IllegalArgumentException("La carrera no puede estar vacia.");
        }
        this.carrera = carrera.trim();
    }

    public int getAnioIngreso() {
        return anioIngreso;
    }

    public final void setAnioIngreso(int anioIngreso) {
        if (anioIngreso < 1900) {
            throw new IllegalArgumentException("El anio de ingreso no es valido.");
        }
        this.anioIngreso = anioIngreso;
    }

    public ArrayList<InscripcionMateria> getMaterias() {
        return new ArrayList<InscripcionMateria>(materias);
    }

    public void inscribirse(Materia materia) {
        if (materia == null) {
            throw new IllegalArgumentException("La materia no puede ser nula.");
        }
        materias.add(new InscripcionMateria(materia));
    }

    public double getPromedioGeneral() {
        return calcularPromedioRecursivo(0, 0);
    }

    private double calcularPromedioRecursivo(int indice, double suma) {
        if (materias.isEmpty()) {
            return 0;
        }
        if (indice == materias.size()) {
            return suma / materias.size();
        }
        return calcularPromedioRecursivo(indice + 1, suma + materias.get(indice).getPromedio());
    }

    public ArrayList<InscripcionMateria> getMateriasCriticas() {
        ArrayList<InscripcionMateria> criticas = new ArrayList<InscripcionMateria>();
        for (InscripcionMateria inscripcion : materias) {
            double asistencia = inscripcion.getPorcentajeAsistencia();
            if (asistencia >= 75 && asistencia <= 85) {
                criticas.add(inscripcion);
            }
        }
        return criticas;
    }

    @Override
    public void mostrarResumen() {
        System.out.println("=== PERFIL DEL ESTUDIANTE ===");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Legajo: " + getLegajo());
        System.out.println("Carrera: " + carrera);
        System.out.println("Anio de ingreso: " + anioIngreso);
        System.out.println("Materias inscriptas: " + materias.size());
    }
}
