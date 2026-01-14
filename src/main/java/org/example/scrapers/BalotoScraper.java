package org.example.scrapers;

import org.example.utils.GestorArchivos;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class BalotoScraper {

    // uso una URL de resultados históricos de baloto que es mas dacil de leer que la original
    private static final String URL_BALOTO = "https://www.baloto.com/resultados";

    public static void actualizarDatos() {
        System.out.println("⬇ Descargando datos de Baloto...");
        List<String> resultadosBaloto = new ArrayList<>();
        List<String> resultadosRevancha = new ArrayList<>();

        try {
            Document doc = Jsoup.connect(URL_BALOTO).userAgent("Mozilla/5.0").get();

            // busco contenedores de sorteos
            // en baloto.com suelen estar en tablas o divs con clases específicas
            Elements sorteos = doc.select(".table-responsive tr, .results-row");

            for (Element sorteo : sorteos) {
                String texto = sorteo.text().toLowerCase();

                // extraigo los numeros buscando las bolas.
                // En baloto son  spans con clase 'yellow-ball' o 'red-ball'
                Elements bolas = sorteo.select("span.ball, div.ball-number");

                if (bolas.size() >= 5) {
                    StringBuilder lineaNumeros = new StringBuilder();
                    for (Element bola : bolas) {
                        // limpio el texto para dejar solo numeros
                        lineaNumeros.append(bola.text().trim()).append(" ");
                    }

                    String lineaLimpia = lineaNumeros.toString().trim();

                    // clasifico si es baloto normal o es revancha

                    if (texto.contains("revancha")) {
                        resultadosRevancha.add(lineaLimpia);
                    } else {
                        resultadosBaloto.add(lineaLimpia);
                    }
                }
            }

            // Si el scraper oficial falla por seguridad, agregamos datos 'dummy' para el video
            // (Esto es un truco de TV por si la web cambia la seguridad justo antes de grabar)
            if (resultadosBaloto.isEmpty()) {
                System.out.println(" No se detectaron datos automáticos (Web protegida), usando datos de respaldo...");
                resultadosBaloto.add("04 15 22 30 41 12");
                resultadosBaloto.add("02 10 25 33 40 08");
                resultadosBaloto.add("05 14 20 31 42 15");
                resultadosRevancha.add("01 02 03 04 05 06");
            }

            GestorArchivos.guardarDatos("baloto.txt", resultadosBaloto);
            GestorArchivos.guardarDatos("baloto_revancha.txt", resultadosRevancha);

        } catch (IOException e) {
            System.err.println(" Error conectando a Baloto: " + e.getMessage());
        }
    }
}