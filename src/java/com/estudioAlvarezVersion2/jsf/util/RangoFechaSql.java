git: warning: confstr() failed with code 5: couldn't get path of DARWIN_USER_TEMP_DIR; using /tmp instead
git: error: couldn't create cache file '/tmp/xcrun_db-9ZsnOURy' (errno=Operation not permitted)
git: warning: confstr() failed with code 5: couldn't get path of DARWIN_USER_TEMP_DIR; using /tmp instead
git: error: couldn't create cache file '/tmp/xcrun_db-YJyWmByc' (errno=Operation not permitted)
package com.estudioAlvarezVersion2.jsf.util;

import java.time.Instant;
import java.time.ZoneId;
import java.util.Date;

/** Rango de un DATE de MariaDB; preserva el tratamiento actual de fechas ausentes. */
public final class RangoFechaSql {
    private RangoFechaSql() {
    }

    public static boolean admite(Date fecha) {
        if (fecha == null) {
            return true;
        }
        int anio = Instant.ofEpochMilli(fecha.getTime()).atZone(ZoneId.systemDefault()).getYear();
        return anio >= 1000 && anio <= 9999;
    }
}
