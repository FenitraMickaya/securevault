package com.securevault.util;

import java.util.Locale;

/**
 * Formatage lisible d'une taille en octets (utilitaire pur, sans etat).
 *
 * <p>Exemple : 38_745_000 -> "36.9 MB". Toujours en base 1024, locale ROOT
 * pour que le separateur decimal soit un point quel que soit le systeme.</p>
 */
public final class FileSizeFormatter {

    private static final String[] UNITS = {"B", "KB", "MB", "GB", "TB"};
    private static final long STEP = 1024L;

    private FileSizeFormatter() {
        // classe utilitaire : pas d'instance
    }

    public static String format(long bytes) {
        if (bytes < 0) {
            throw new IllegalArgumentException("La taille ne peut pas etre negative : " + bytes);
        }
        if (bytes < STEP) {
            return bytes + " B";
        }
        double value = bytes;
        int unit = 0;
        while (value >= STEP && unit < UNITS.length - 1) {
            value /= STEP;
            unit++;
        }
        return String.format(Locale.ROOT, "%.1f %s", value, UNITS[unit]);
    }
}
