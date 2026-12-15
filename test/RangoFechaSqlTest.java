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
