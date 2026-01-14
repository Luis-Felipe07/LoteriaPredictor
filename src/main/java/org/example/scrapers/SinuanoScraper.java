package org.example.scrapers;

import org.example.utils.GestorArchivos;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class SinuanoScraper {

    private static final String URL_SINUANO = "https://www.loteriasdehoy.com/sinuano";

    public static void actualizarDatos() {
        System.out.println(" Descargando datos de Sinuano...");
        List<String> sinuanoDia = new ArrayList<>();
        List<String> sinuanoNoche = new ArrayList<>();

        try {
            // me conecto a la web
            Document doc = Jsoup.connect(URL_SINUANO)
                    .userAgent("Mozilla/5.0")
                    .get();

            // NOTA PARA EL VIDEO... Busco en el HTML los bloques de resultados
            // La estructura exacta depende de la web, aquí busco filas de tablas o listas
            // Estrategia genérica para la web donde ponen los resultados de sinuano .... loteriasdehoy:
            Elements filas = doc.select("div.result-container, tr");

            for (Element fila : filas) {
                String textoCompleto = fila.text().toLowerCase();

                // busco el número generalmente 4 dígitos juntos
                // uso un REGEX simple para encontrar 4 dígitos seguidos
                String numero = fila.select(".winner-number, strong, b").text().replaceAll("[^0-9]", "");

                if (numero.length() == 4) {
                    if (textoCompleto.contains("día") || textoCompleto.contains("dia")) {
                        sinuanoDia.add(numero);
                    } else if (textoCompleto.contains("noche")) {
                        sinuanoNoche.add(numero);
                    }
                }
            }

            // guardo en archivos separados
            GestorArchivos.guardarDatos("sinuano_dia.txt", sinuanoDia);
            GestorArchivos.guardarDatos("sinuano_noche.txt", sinuanoNoche);

        } catch (IOException e) {
            System.err.println(" Error conectando a Sinuano: " + e.getMessage());
        }
    }
}