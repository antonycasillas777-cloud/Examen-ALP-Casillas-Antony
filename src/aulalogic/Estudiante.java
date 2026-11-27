package aulalogic;

public class Estudiante {

    private String codigo;
    private String nombre;
    private int[] notas;

    public static final double LIMITE_APROBACION = 14;

    public Estudiante(String codigo, String nombre, int[] notas) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.notas = notas.clone();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int[] getNotas() {
        return notas.clone();
    }

    public double calcularPromedio() {
        double suma = 0;

        for (int nota : notas) {
            suma += nota;
        }

        return suma / notas.length;
    }

    public int obtenerNotaMaxima() {
        int maxima = notas[0];

        for (int nota : notas) {
            if (nota > maxima) {
                maxima = nota;
            }
        }

        return maxima;
    }

    public int obtenerNotaMinima() {
        int minima = notas[0];

        for (int nota : notas) {
            if (nota < minima) {
                minima = nota;
            }
        }

        return minima;
    }

    public String obtenerEstado() {
        if (calcularPromedio() >= LIMITE_APROBACION) {
            return "APROBADO";
        } else {
            return "REPROBADO";
        }
    }

    public void mostrarInformacion() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Nombre: " + nombre);

        for (int i = 0; i < notas.length; i++) {
            System.out.println("Nota " + (i + 1) + ": " + notas[i]);
        }

        System.out.printf("Promedio: %.2f%n", calcularPromedio());
        System.out.println("Nota maxima: " + obtenerNotaMaxima());
        System.out.println("Nota minima: " + obtenerNotaMinima());
        System.out.println("Estado: " + obtenerEstado());
        System.out.println("-----------------------------------");
    }
}