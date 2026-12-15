git: warning: confstr() failed with code 5: couldn't get path of DARWIN_USER_TEMP_DIR; using /tmp instead
git: error: couldn't create cache file '/tmp/xcrun_db-rjygQDmi' (errno=Operation not permitted)
git: warning: confstr() failed with code 5: couldn't get path of DARWIN_USER_TEMP_DIR; using /tmp instead
git: error: couldn't create cache file '/tmp/xcrun_db-OP9JEsEU' (errno=Operation not permitted)
import com.estudioAlvarezVersion2.jsf.util.RangoFechaSql;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

public class RangoFechaSqlTest {
    public static void main(String[] args) {
        comprobar(null, true);
        comprobar(fecha(999), false);
        comprobar(fecha(1000), true);
        comprobar(fecha(1970), true);
        comprobar(java.sql.Date.valueOf("1970-01-01"), true);
        comprobar(fecha(9999), true);
        comprobar(fecha(10000), false);
    }

    private static Date fecha(int anio) {
        return Date.from(LocalDate.of(anio, 7, 1)
                .atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    private static void comprobar(Date fecha, boolean esperado) {
        if (RangoFechaSql.admite(fecha) != esperado) {
            throw new AssertionError("Resultado incorrecto para " + fecha);
        }
    }
}
