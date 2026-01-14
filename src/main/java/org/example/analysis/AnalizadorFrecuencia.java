package org.example.analysis;

import java.util.*;

public class AnalizadorFrecuencia {

    // metodo público para obtener el MÁS probable

    public static String predecirMasProbable(List<String> historial) {
        return calcular(historial, true);
    }

    // metodo para obtener el MENOS probable

    public static String predecirMenosProbable(List<String> historial) {
        return calcular(historial, false);
    }

    // logica central privada

    private static String calcular(List<String> historial, boolean buscarMasProbable) {
        if (historial == null || historial.isEmpty()) {
            return "---";
        }

        //  Detectar formato sinuano o Baloto
        boolean usarEspacios = historial.get(0).contains(" ");
        int columnas;
        if (usarEspacios) {
            columnas = historial.get(0).split("\\s+").length;
        } else {
            columnas = historial.get(0).length();
        }

        StringBuilder resultado = new StringBuilder();
        String separador = usarEspacios ? " " : "";

        //  Bucle por columnas
        for (int col = 0; col < columnas; col++) {
            Map<String, Integer> frecuencias = new HashMap<>();

            for (String linea : historial) {
                if (linea.trim().isEmpty()) continue;

                String valor;
                if (usarEspacios) {
                    String[] partes = linea.split("\\s+");
                    valor = (col < partes.length) ? partes[col] : "00";
                } else {
                    valor = (col < linea.length()) ? String.valueOf(linea.charAt(col)) : "0";
                }
                frecuencias.put(valor, frecuencias.getOrDefault(valor, 0) + 1);
            }

            // Decidir ganador o perdedor de la columna

            String elegido = seleccionarCandidato(frecuencias, buscarMasProbable);
            resultado.append(elegido).append(separador);
        }

        return resultado.toString().trim();
    }

    private static String seleccionarCandidato(Map<String, Integer> map, boolean buscarMaximo) {
        String candidato = "?";
        int limite = buscarMaximo ? -1 : Integer.MAX_VALUE;

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            int frec = entry.getValue();
            String num = entry.getKey();

            boolean esMejor;

            if (buscarMaximo) {
                // busco el numero mayor
                // desempate gana el número mayor
                esMejor = (frec > limite) || (frec == limite && compararNumeros(num, candidato) > 0);
            } else {
                // Buscamos el menor que exista
                // Desempate: gana el número mayor
                esMejor = (frec < limite) || (frec == limite && compararNumeros(num, candidato) > 0);
            }

            if (esMejor) {
                limite = frec;
                candidato = num;
            }
        }
        return candidato;
    }


    private static int compararNumeros(String a, String b) {
        try {
            if (b.equals("?")) return 1; // Si el candidato actual es nulo, cualquiera gana
            return Integer.compare(Integer.parseInt(a), Integer.parseInt(b));
        } catch (NumberFormatException e) {
            return a.compareTo(b);
        }
    }
}