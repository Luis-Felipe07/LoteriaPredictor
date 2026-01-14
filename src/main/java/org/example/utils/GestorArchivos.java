package org.example.utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Collections;
import java.util.List;

public class GestorArchivos {

    private static final String CARPETA_DATA = "data";

    // Guarda una lista de resultados en un archivo .txt
    public static void guardarDatos(String nombreArchivo, List<String> datos) {
        try {
            // me aseguro que la carpeta data exista
            Path rutaCarpeta = Paths.get(CARPETA_DATA);
            if (!Files.exists(rutaCarpeta)) {
                Files.createDirectories(rutaCarpeta);
            }

            Path rutaArchivo = rutaCarpeta.resolve(nombreArchivo);

            // Escribo los datos
            Files.write(rutaArchivo, datos, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println(" Datos guardados en: " + rutaArchivo.toString() + " (" + datos.size() + " registros)");

        } catch (IOException e) {
            System.err.println(" Error guardando archivo " + nombreArchivo + ": " + e.getMessage());
        }
    }

    // Leo los resultados del txt para pasarlos al algoritmo
    public static List<String> leerDatos(String nombreArchivo) {
        Path rutaArchivo = Paths.get(CARPETA_DATA, nombreArchivo);
        try {
            if (!Files.exists(rutaArchivo)) {
                System.out.println(" El archivo " + nombreArchivo + " no existe aún. Ejecuta los scrapers primero.");
                return Collections.emptyList();
            }
            return Files.readAllLines(rutaArchivo);
        } catch (IOException e) {
            System.err.println(" Error leyendo archivo " + nombreArchivo + ": " + e.getMessage());
            return Collections.emptyList();
        }
    }
}