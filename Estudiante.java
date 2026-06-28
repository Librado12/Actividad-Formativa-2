/**
 * CLASE: Estudiante
 * -----------------
 * Define el "molde" para crear objetos de tipo Estudiante.
 * Cada atributo es "private" (encapsulamiento): solo se accede
 * desde dentro de esta clase, y desde fuera mediante getters/setters.
 */
public class Estudiante {

    // ── ATRIBUTOS ──────────────────────────────────────────────────────
    // Variables que pertenecen a CADA objeto creado con esta clase.
    // "private" = encapsulados, no accesibles directamente desde fuera.
    private String nombre;
    private String matricula;
    private double calificacion;
    private int    semestre;


    // ── CONSTRUCTORES ──────────────────────────────────────────────────
    // Se llaman automáticamente al usar "new Estudiante(...)".
    // Mismo nombre que la clase, sin tipo de retorno.

    /**
     * Constructor completo: inicializa todos los atributos.
     */
    public Estudiante(String nombre, String matricula,
                      double calificacion, int semestre) {
        // "this." distingue el atributo del objeto del parámetro recibido
        this.nombre       = nombre;
        this.matricula    = matricula;
        this.calificacion = calificacion;
        this.semestre     = semestre;
    }

    /**
     * Constructor simplificado: solo nombre y matrícula.
     * La calificación y semestre toman valores por defecto.
     * (Sobrecarga de constructores)
     */
    public Estudiante(String nombre, String matricula) {
        this.nombre       = nombre;
        this.matricula    = matricula;
        this.calificacion = 0.0;  // valor por defecto
        this.semestre     = 1;    // valor por defecto
    }


    // ── MÉTODOS ────────────────────────────────────────────────────────

    /**
     * Muestra en consola la información del estudiante.
     * Tipo "void" porque no devuelve ningún valor.
     */
    public void mostrarInfo() {
        System.out.println("──────────────────────────");
        System.out.println("Nombre    : " + nombre);
        System.out.println("Matrícula : " + matricula);
        System.out.println("Semestre  : " + semestre);
        System.out.printf ("Calif.    : %.1f%n", calificacion);
    }

    /**
     * Devuelve true si el estudiante está aprobado (calif >= 6.0).
     * Tipo "boolean" porque regresa verdadero o falso.
     */
    public boolean estaAprobado() {
        return calificacion >= 6.0;
    }

    // ── GETTERS: métodos para LEER atributos privados ─────────────────

    public String getNombre()       { return nombre; }
    public String getMatricula()    { return matricula; }
    public double getCalificacion() { return calificacion; }
    public int    getSemestre()     { return semestre; }

    // ── SETTERS: métodos para MODIFICAR atributos privados ───────────

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Setter con validación: solo acepta calificaciones de 0 a 10.
     */
    public void setCalificacion(double nuevaCalif) {
        if (nuevaCalif >= 0 && nuevaCalif <= 10) {
            this.calificacion = nuevaCalif;
        } else {
            System.out.println("Error: calificación debe estar entre 0 y 10.");
        }
    }

    public void setSemestre(int semestre) {
        if (semestre > 0) {
            this.semestre = semestre;
        }
    }
}
