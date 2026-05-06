package autogestionestudiantil.entidades;

public abstract class PersonaAcademica {

    private String nombre;
    private String legajo;

    public PersonaAcademica(String nombre, String legajo) {
        setNombre(nombre);
        setLegajo(legajo);
    }

    public final String getNombre() {
        return nombre;
    }

    public final void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        }
        this.nombre = nombre.trim();
    }

    public final String getLegajo() {
        return legajo;
    }

    public final void setLegajo(String legajo) {
        if (legajo == null || legajo.trim().isEmpty()) {
            throw new IllegalArgumentException("El legajo no puede ser nulo ni vacio.");
        }
        this.legajo = legajo.trim();
    }

    public abstract void mostrarResumen();
}
