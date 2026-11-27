package aulalogic;

import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final GestionAcademica gestion =
            new GestionAcademica();

    public static void main(String[] args) {

        GestorArchivos.cargarRegistros(gestion);

        int opcion;
        boolean salir = false;

        do {

            mostrarMenu();
            opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {

                case 1:
                    registrarEstudiante();
                    break;

                case 2:
                    gestion.listarEstudiantes();
                    break;

                case 3:
                    buscarEstudiante();
                    break;

                case 4:
                    gestion.generarReporte();
                    break;

                case 5:
                    GestorArchivos.guardarRegistros(
                            gestion.getEstudiantes());
                    break;

                case 6:
                    if (GestorArchivos.guardarRegistros(
                            gestion.getEstudiantes())) {

                        salir = true;
                        System.out.println("Gracias por utilizar AulaLogic.");
                    }
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (!salir);

        scanner.close();
    }

    public static void mostrarMenu() {

        System.out.println("\n=====================================");
        System.out.println("          SISTEMA AULALOGIC");
        System.out.println("=====================================");
        System.out.println("1. Registrar estudiante");
        System.out.println("2. Listar estudiantes");
        System.out.println("3. Buscar estudiante");
        System.out.println("4. Generar reporte academico");
        System.out.println("5. Guardar registros");
        System.out.println("6. Salir");
        System.out.println("=====================================");
    }

    public static void registrarEstudiante() {

        System.out.println("\n===== REGISTRO DE ESTUDIANTE =====");

        String codigo = leerTexto("Ingrese el codigo: ");

        if (gestion.buscarEstudiante(codigo) != null) {
            System.out.println("El codigo ya existe.");
            return;
        }

        String nombre = leerTexto("Ingrese el nombre completo: ");

        int[] notas = new int[3];

        for (int i = 0; i < notas.length; i++) {

            do {

                notas[i] = leerEntero(
                        "Ingrese la nota " + (i + 1) + ": ");

                if (notas[i] < 0 || notas[i] > 20) {
                    System.out.println("La nota debe estar entre 0 y 20.");
                }

            } while (notas[i] < 0 || notas[i] > 20);
        }

        Estudiante estudiante = new Estudiante(codigo, nombre, notas);

        if (gestion.registrarEstudiante(estudiante)) {
            System.out.println("Estudiante registrado correctamente.");
        }
    }

    public static void buscarEstudiante() {

        String codigo = leerTexto("Ingrese el codigo a buscar: ");

        Estudiante estudiante = gestion.buscarEstudiante(codigo);

        if (estudiante != null) {
            estudiante.mostrarInformacion();
        } else {
            System.out.println("Estudiante no encontrado.");
        }
    }

    public static String leerTexto(String mensaje) {

        while (true) {

            System.out.print(mensaje);

            String texto = scanner.nextLine().trim();

            if (!texto.isEmpty() && !texto.contains(";")) {
                return texto;
            }

            System.out.println("El texto no puede estar vacio ni contener ';'.");
        }
    }

    public static int leerEntero(String mensaje) {

        while (true) {

            System.out.print(mensaje);

            try {

                return Integer.parseInt(scanner.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println("Ingrese un numero entero valido.");
            }
        }
    }
}