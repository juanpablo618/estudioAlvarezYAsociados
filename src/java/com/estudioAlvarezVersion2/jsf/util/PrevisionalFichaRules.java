package com.estudioAlvarezVersion2.jsf.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

/** Reglas de la ficha administrativa; los valores históricos no se modifican. */
public final class PrevisionalFichaRules {
    private static final Pattern NUMERO = Pattern.compile("[0-9]{3}-[0-9]{2}-[0-9]{8}-[0-9]-[0-9]{3}-[0-9]{5}");

    private PrevisionalFichaRules() { }

    public static List<String> tiposBeneficio(String anterior) {
        List<String> tipos = new ArrayList<>(Arrays.asList("Jubilación", "Pensión", "PUAM", "PNC", "Retiro", "Desempleo", "Otro"));
        // No normalizar ni perder el texto que ya tenía el legajo.
        if (anterior != null && !anterior.trim().isEmpty() && !tipos.contains(anterior)) {
            tipos.add(anterior);
        }
        return tipos;
    }

    public static boolean numeroExpedienteValido(String nuevo, String anterior) {
        // El valor es opcional. Un número histórico irregular no bloquea una edición ajena al campo.
        return nuevo == null || nuevo.isEmpty() || Objects.equals(nuevo, anterior) || NUMERO.matcher(nuevo).matches();
    }
}
