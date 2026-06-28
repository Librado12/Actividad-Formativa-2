/**
 * CLASE: Main
 * -----------
 * Punto de entrada del programa.
 * Aquí se crean (instancian) los objetos y se prueban los métodos.
 *
 * Para ejecutar:
 *   1. Compilar:  javac Estudiante.java Salon.java Main.java
 *   2. Ejecutar:  java Main
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("=== SISTEMA DE GESTIÓN DE ESTUDIANTES ===\n");


        // ─────────────────────────────────────────────────────────────────
        // 1. INSTANCIACIÓN DE OBJETOS
        //    "new ClaseNombre(argumentos)" llama al constructor
        //    y reserva espacio en memoria para el objeto.
        // ─────────────────────────────────────────────────────────────────

        // Usa el constructor completo (4 parámetros)
        Estudiante e1 = new Estudiante("Ana García",   "ING-2024-001", 9.2, 3);
        Estudiante e3 = new Estudiante("María López",  "ING-2024-003", 6.5, 2);

        // Usa el constructor simplificado (2 parámetros)
        // calificación = 0.0 y semestre = 1 por defecto
        Estudiante e2 = new Estudiante("Luis Pérez", "ING-2024-002");


        // ─────────────────────────────────────────────────────────────────
        // 2. USO DE MÉTODOS SETTER
        //    Como e2 se creó sin calificación, la asignamos con un setter.
        // ─────────────────────────────────────────────────────────────────

        e2.setCalificacion(8.5);
        e2.setSemestre(2);

        // Probamos la validación del setter (valor inválido)
        System.out.println("Intento de calificación inválida:");
        e1.setCalificacion(15.0);   // debe mostrar mensaje de error
        System.out.println();


        // ─────────────────────────────────────────────────────────────────
        // 3. LLAMADA A MÉTODOS — mostrarInfo()
        //    Sintaxis: objeto.metodo()
        // ─────────────────────────────────────────────────────────────────

        e1.mostrarInfo();
        e2.mostrarInfo();
        e3.mostrarInfo();
        System.out.println();


        // ─────────────────────────────────────────────────────────────────
        // 4. MÉTODOS QUE DEVUELVEN VALORES — estaAprobado(), getCalificacion()
        // ─────────────────────────────────────────────────────────────────

        System.out.println("=== ESTADO DE APROBACIÓN ===");

        Estudiante[] lista    = { e1, e2, e3 };
        String[]     nombres  = { "Ana García", "Luis Pérez", "María López" };

        for (int i = 0; i < lista.length; i++) {
            // estaAprobado() devuelve boolean; usamos ternario para el texto
            String estado = lista[i].estaAprobado() ? "✓ Aprobado" : "✗ Reprobado";
            System.out.printf("%-14s : %s (%.1f)%n",
                nombres[i], estado, lista[i].getCalificacion());
        }
        System.out.println();


        // ─────────────────────────────────────────────────────────────────
        // 5. USO DE LA CLASE Salon — objeto que contiene otros objetos
        // ─────────────────────────────────────────────────────────────────

        Salon salon = new Salon("DS-31", "Programación Orientada a Objetos");

        salon.agregarEstudiante(e1);
        salon.agregarEstudiante(e2);
        salon.agregarEstudiante(e3);

        System.out.println("=== SALÓN: " + salon.getGrupo() + " ===");
        salon.mostrarLista();
        System.out.printf("Promedio del grupo: %.2f%n", salon.calcularPromedio());
        System.out.println("\nTotal de estudiantes registrados: " + salon.getTotal());
    }
}
