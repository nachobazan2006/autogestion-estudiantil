package autogestionestudiantil.principal;

import autogestionestudiantil.entidades.Estudiante;
import autogestionestudiantil.entidades.Materia;

public class Main {

    public static void main(String[] args) {
        Estudiante estudiante = new Estudiante("Ana Garcia", "22001", "Interfaz Grafica", 2023);
        estudiante.inscribirse(new Materia("Programacion 1", "PRG101", 1, 2026));
        estudiante.inscribirse(new Materia("Base de Datos", "BDD201", 2, 2026));

        estudiante.mostrarResumen();
        System.out.printf("Promedio general inicial: %.2f%n", estudiante.getPromedioGeneral());
        System.out.println("Base de entidades e interfaces cargada correctamente.");
    }
}
