package aulalogic;

import java.io.*;
import java.util.ArrayList;

public class GestorArchivos {
    

    private static final String RUTA = "datos/estudiantes.txt";

    public static boolean guardarRegistros(ArrayList<Estudiante> estudiantes) {

        File archivo = new File(RUTA);

        try {

            archivo.getParentFile().mkdirs();

            try (BufferedWriter escritor =
                    new BufferedWriter(new FileWriter(archivo))) {

                for (Estudiante estudiante : estudiantes) {

                    int[] notas = estudiante.getNotas();

                    escritor.write(
                            estudiante.getCodigo() + ";"
                            + estudiante.getNombre() + ";"
                            + notas[0] + ";"
                            + notas[1] + ";"
                            + notas[2]
                    );

                    escritor.newLine();
                }
            }

            System.out.println("Registros guardados correctamente.");
            return true;

        } catch (IOException e) {

            System.out.println("Error al guardar: " + e.getMessage());
            return false;
        }
    }

    public static void cargarRegistros(GestionAcademica gestion) {

        File archivo = new File(RUTA);

        if (!archivo.exists()) {
            System.out.println("No existen registros anteriores.");
            return;
        }

        try (BufferedReader lector =
                new BufferedReader(new FileReader(archivo))) {

            String linea;

            while ((linea = lector.readLine()) != null) {

                try {

                    String[] datos = linea.split(";", -1);

                    if (datos.length != 5
                            || datos[0].trim().isEmpty()
                            || datos[1].trim().isEmpty()) {

                        System.out.println("Registro invalido omitido.");
                        continue;
                    }

                    int[] notas = new int[3];

                    for (int i = 0; i < notas.length; i++) {

                        notas[i] = Integer.parseInt(datos[i + 2]);

                        if (notas[i] < 0 || notas[i] > 20) {
                            throw new IllegalArgumentException(
                                    "Nota fuera de rango");
                        }
                    }

                    Estudiante estudiante = new Estudiante(
                            datos[0].trim(), datos[1].trim(), notas
                    );

                    if (!gestion.registrarEstudiante(estudiante)) {
                        System.out.println("Codigo duplicado omitido.");
                    }

                } catch (IllegalArgumentException e) {

                    System.out.println("Registro invalido: " + linea);
                }
            }

            System.out.println("Registros recuperados correctamente.");

        } catch (IOException e) {

            System.out.println("Error al leer: " + e.getMessage());
        }
    }
}