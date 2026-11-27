package aulalogic;

import java.util.ArrayList;
import java.util.Comparator;

public class GestionAcademica {

    private ArrayList<Estudiante> estudiantes = new ArrayList<>();

    public ArrayList<Estudiante> getEstudiantes() {
        return new ArrayList<>(estudiantes);
    }

    public boolean registrarEstudiante(Estudiante estudiante) {

        if (buscarEstudiante(estudiante.getCodigo()) != null) {
            return false;
        }

        estudiantes.add(estudiante);
        return true;
    }

    public Estudiante buscarEstudiante(String codigo) {

        for (Estudiante estudiante : estudiantes) {
            if (estudiante.getCodigo().equalsIgnoreCase(codigo)) {
                return estudiante;
            }
        }

        return null;
    }

    public void listarEstudiantes() {

        if (estudiantes.isEmpty()) {
            System.out.println("No existen estudiantes registrados.");
            return;
        }

        for (Estudiante estudiante : estudiantes) {
            estudiante.mostrarInformacion();
        }
    }

    public void generarReporte() {

        if (estudiantes.isEmpty()) {
            System.out.println("No existen estudiantes para generar el reporte.");
            return;
        }

        int total = estudiantes.size();
        int aprobados = 0;
        int reprobados = 0;
        double sumaPromedios = 0;

        Estudiante mayor = estudiantes.get(0);
        Estudiante menor = estudiantes.get(0);

        for (Estudiante estudiante : estudiantes) {

            double promedio = estudiante.calcularPromedio();
            sumaPromedios += promedio;

            if (estudiante.obtenerEstado().equals("APROBADO")) {
                aprobados++;
            } else {
                reprobados++;
            }

            if (promedio > mayor.calcularPromedio()) {
                mayor = estudiante;
            }

            if (promedio < menor.calcularPromedio()) {
                menor = estudiante;
            }
        }

        double promedioGeneral = sumaPromedios / total;
        double porcentajeAprobados = aprobados * 100.0 / total;

        System.out.println("\n===== REPORTE ACADEMICO =====");
        System.out.println("Total de estudiantes: " + total);
        System.out.println("Aprobados: " + aprobados);
        System.out.println("Reprobados: " + reprobados);

        System.out.printf("Promedio general: %.2f%n", promedioGeneral);
        System.out.printf("Porcentaje de aprobados: %.2f%%%n",
                porcentajeAprobados);

        System.out.printf("Mejor estudiante: %s - %.2f%n",
                mayor.getNombre(), mayor.calcularPromedio());

        System.out.printf("Menor promedio: %s - %.2f%n",
                menor.getNombre(), menor.calcularPromedio());

        System.out.println("\nEstudiantes bajo el promedio general:");

        boolean encontrados = false;

        for (Estudiante estudiante : estudiantes) {

            if (estudiante.calcularPromedio() < promedioGeneral) {

                System.out.printf("%s - %.2f%n",
                        estudiante.getNombre(),
                        estudiante.calcularPromedio());

                encontrados = true;
            }
        }

        if (!encontrados) {
            System.out.println("Ninguno.");
        }

        ArrayList<Estudiante> ordenados = new ArrayList<>(estudiantes);

        ordenados.sort(
                Comparator.comparingDouble(Estudiante::calcularPromedio)
                        .reversed()
        );

        System.out.println("\nListado de mayor a menor promedio:");

        for (Estudiante estudiante : ordenados) {
            System.out.printf("%s - %.2f%n",
                    estudiante.getNombre(),
                    estudiante.calcularPromedio());
        }
    }
}