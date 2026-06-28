/**
 * CLASE: Salon
 * ------------
 * Representa un salón de clases que agrupa objetos Estudiante.
 * Demuestra cómo una clase puede contener objetos de otra clase
 * como atributos (relación de composición).
 */
public class Salon {

    // ── ATRIBUTOS ──────────────────────────────────────────────────────
    private String     grupo;
    private String     materia;
    private Estudiante[] estudiantes;   // arreglo de objetos Estudiante
    private int        total;          // cuántos estudiantes hay registrados


    // ── CONSTRUCTOR ────────────────────────────────────────────────────

    /**
     * Crea un salón con capacidad máxima de 30 estudiantes.
     */
    public Salon(String grupo, String materia) {
        this.grupo        = grupo;
        this.materia      = materia;
        this.estudiantes  = new Estudiante[30]; // espacio para 30 objetos
        this.total        = 0;
    }


    // ── MÉTODOS ────────────────────────────────────────────────────────

    /**
     * Agrega un objeto Estudiante al salón.
     */
    public void agregarEstudiante(Estudiante e) {
        if (total < estudiantes.length) {
            estudiantes[total] = e;   // guarda la referencia al objeto
            total++;
        } else {
            System.out.println("Salón lleno, no se puede agregar más estudiantes.");
        }
    }

    /**
     * Imprime la lista de todos los estudiantes registrados.
     */
    public void mostrarLista() {
        System.out.println("Materia: " + materia);
        for (int i = 0; i < total; i++) {
            // Usamos el getter del objeto Estudiante
            System.out.printf("%d. %-16s — %.1f%n",
                i + 1,
                estudiantes[i].getNombre(),
                estudiantes[i].getCalificacion());
        }
    }

    /**
     * Calcula y devuelve el promedio de calificaciones del grupo.
     */
    public double calcularPromedio() {
        if (total == 0) return 0;

        double suma = 0;
        for (int i = 0; i < total; i++) {
            suma += estudiantes[i].getCalificacion();
        }
        return suma / total;
    }

    // ── GETTERS ────────────────────────────────────────────────────────

    public String getGrupo()   { return grupo; }
    public String getMateria() { return materia; }
    public int    getTotal()   { return total; }
}
