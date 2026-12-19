package com.pallol.novela.util;

/** Configuración externa compartida por la aplicación histórica y sus pruebas manuales. */
public final class ConfiguracionLocal {

    private ConfiguracionLocal() {
    }

    public static String requerida(String nombre) {
        String valor = System.getenv(nombre);
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalStateException("Falta la variable de entorno " + nombre);
        }
        return valor;
    }
}
