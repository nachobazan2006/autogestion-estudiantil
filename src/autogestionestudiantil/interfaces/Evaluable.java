package autogestionestudiantil.interfaces;

public interface Evaluable {

    String getCondicion();

    double getPromedio();

    boolean estaAprobada();

    default void mostrarEstadoAcademico() {
        System.out.printf("Condicion: %s | Promedio: %.2f%n", getCondicion(), getPromedio());
    }
}
