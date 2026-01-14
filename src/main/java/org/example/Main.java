package org.example;

import org.example.analysis.AnalizadorFrecuencia;
import org.example.scrapers.BalotoScraper;
import org.example.scrapers.SinuanoScraper;
import org.example.utils.GestorArchivos;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("    SISTEMA PREDICTIVO DE LOTERÍA    ");
        System.out.println("   (Algoritmo de Frecuencia Inversa)     ");
        System.out.println("=========================================\n");

        // PASO 1: EXTRACCIÓN (Scraping)
        // System.out.println(" Conectando con los servidores de lotería...");
        // SinuanoScraper.actualizarDatos();
        // BalotoScraper.actualizarDatos();
        System.out.println(" MODO OFFLINE: Analizando base de datos local...");

        System.out.println("\n-----------------------------------------");
        System.out.println("    REPORTE DE PROBABILIDADES (HOY)    ");
        System.out.println("-----------------------------------------\n");

        procesarLoteria(" SINUANO DÍA", "sinuano_dia.txt");
        procesarLoteria(" SINUANO NOCHE", "sinuano_noche.txt");
        procesarLoteria(" BALOTO", "baloto.txt");
        procesarLoteria(" REVANCHA", "baloto_revancha.txt");

        System.out.println("\n=========================================");
        System.out.println(" Nota: 'Menos Probable' calcula números 'fríos'");
        System.out.println("   que han salido pocas veces recientemente.");
    }

    private static void procesarLoteria(String nombreLoteria, String nombreArchivo) {
        List<String> datos = GestorArchivos.leerDatos(nombreArchivo);

        if (datos.isEmpty()) {
            System.out.println(" " + nombreLoteria + ": Sin datos.");
            return;
        }

        String masProbable = AnalizadorFrecuencia.predecirMasProbable(datos);
        String menosProbable = AnalizadorFrecuencia.predecirMenosProbable(datos);

        System.out.println(nombreLoteria.toUpperCase());
        System.out.println("    Más Probable:  " + masProbable);
        System.out.println("    Menos Probable: " + menosProbable);
        System.out.println("");
    }
}