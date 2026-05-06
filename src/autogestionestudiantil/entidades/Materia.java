package autogestionestudiantil.entidades;

import autogestionestudiantil.interfaces.Consultable;
import java.util.HashSet;
import java.util.Set;

public class Materia implements Consultable {

    private static final Set<String> CODIGOS_REGISTRADOS = new HashSet<String>();

    private String nombre;
    private String codigo;
    private int cuatrimestre;
    private int anio;

    public Materia(String nombre, String codigo, int cuatrimestre, int anio) {
        setNombre(nombre);
        setCodigo(codigo);
        setCuatrimestre(cuatrimestre);
        setAnio(anio);
    }

    public String getNombre() {
        return nombre;
    }

    public final void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la materia no puede estar vacio.");
        }
        this.nombre = nombre.trim();
    }

    public String getCodigo() {
        return codigo;
    }

    public final void setCodigo(String codigo) {
        if (codigo == null) {
            throw new IllegalArgumentException("El codigo no puede ser nulo.");
        }

        String codigoNormalizado = codigo.trim().toUpperCase();
        if (codigoNormalizado.length() < 3 || codigoNormalizado.length() > 10) {
            throw new IllegalArgumentException("El codigo debe tener entre 3 y 10 caracteres.");
        }

        if (this.codigo != null) {
            CODIGOS_REGISTRADOS.remove(this.codigo);
        }

        if (CODIGOS_REGISTRADOS.contains(codigoNormalizado)) {
            throw new IllegalArgumentException("El codigo de materia ya existe.");
        }

        this.codigo = codigoNormalizado;
        CODIGOS_REGISTRADOS.add(codigoNormalizado);
    }

    public int getCuatrimestre() {
        return cuatrimestre;
    }

    public final void setCuatrimestre(int cuatrimestre) {
        if (cuatrimestre != 1 && cuatrimestre != 2) {
            throw new IllegalArgumentException("El cuatrimestre debe ser 1 o 2.");
        }
        this.cuatrimestre = cuatrimestre;
    }

    public int getAnio() {
        return anio;
    }

    public final void setAnio(int anio) {
        if (anio < 1) {
            throw new IllegalArgumentException("El anio debe ser mayor a cero.");
        }
        this.anio = anio;
    }

    @Override
    public void mostrarResumen() {
        System.out.printf("%s (%s) - %d cuatrimestre %d%n", nombre, codigo, cuatrimestre, anio);
    }
}
