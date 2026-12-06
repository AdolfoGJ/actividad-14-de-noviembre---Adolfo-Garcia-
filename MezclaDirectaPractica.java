package mezcla;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Practica de ordenamiento externo: Mezcla Directa (Straight Merge).
 * Intercala dos archivos que contienen corridas ordenadas de longitud L.
 */
public class MezclaDirectaPractica {

    public static void intercalarBloques(String archivoF1, String archivoF2,
                                         String archivoSalida, int L) {
        if (L <= 0) {
            throw new IllegalArgumentException("El tamano del bloque L debe ser mayor que cero.");
        }

        try (
            BufferedReader lector1 = new BufferedReader(new FileReader(archivoF1));
            BufferedReader lector2 = new BufferedReader(new FileReader(archivoF2));
            PrintWriter escritor = new PrintWriter(new FileWriter(archivoSalida))
        ) {
            String linea1 = lector1.readLine();
            String linea2 = lector2.readLine();

            // Cada vuelta del ciclo procesa un par de bloques (corridas) de hasta L elementos.
            while (linea1 != null || linea2 != null) {
                int elementosEscritos1 = 0;
                int elementosEscritos2 = 0;

                // Caso 1: hay elementos disponibles en ambos bloques.
                while (linea1 != null && linea2 != null
                        && elementosEscritos1 < L && elementosEscritos2 < L) {
                    int val1 = Integer.parseInt(linea1.trim());
                    int val2 = Integer.parseInt(linea2.trim());

                    // TODO 1 completado: elegir el menor de los dos valores.
                    if (val1 <= val2) {
                        escritor.println(val1);
                        linea1 = lector1.readLine();
                        elementosEscritos1++;
                    } else {
                        // TODO 2 completado: escribir y avanzar el archivo F2.
                        escritor.println(val2);
                        linea2 = lector2.readLine();
                        elementosEscritos2++;
                    }
                }

                // Caso 2: se termino el bloque de F2; vaciar lo que resta del bloque F1.
                while (linea1 != null && elementosEscritos1 < L) {
                    escritor.println(linea1.trim());
                    linea1 = lector1.readLine();
                    elementosEscritos1++;
                }

                // Caso 3: se termino el bloque de F1; vaciar lo que resta del bloque F2.
                while (linea2 != null && elementosEscritos2 < L) {
                    // TODO 3 completado: escribir, leer la siguiente linea y contar.
                    escritor.println(linea2.trim());
                    linea2 = lector2.readLine();
                    elementosEscritos2++;
                }
            }

            if (escritor.checkError()) {
                System.out.println("Error al escribir el archivo de salida.");
            } else {
                System.out.println("Bloque intercalado con exito!");
                System.out.println("Archivo generado: " + archivoSalida);
            }

        } catch (IOException e) {
            System.out.println("Error en E/S de archivos: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error: los archivos deben contener un numero entero por renglon.");
        }
    }

    public static void main(String[] args) {
        // f1.txt y f2.txt deben estar en la carpeta raiz del proyecto.
        // Cada archivo contiene corridas ordenadas de longitud L = 2.
        intercalarBloques("f1.txt", "f2.txt", "f3.txt", 2);
    }
}
