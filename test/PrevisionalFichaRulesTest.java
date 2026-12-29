import com.estudioAlvarezVersion2.jsf.util.PrevisionalFichaRules;

public class PrevisionalFichaRulesTest {
    private static void verificar(boolean valor) { if (!valor) throw new AssertionError(); }
    public static void main(String[] args) {
        verificar(PrevisionalFichaRules.tiposBeneficio(null).size() == 7);
        verificar(PrevisionalFichaRules.tiposBeneficio("Pensión").size() == 7);
        verificar(PrevisionalFichaRules.tiposBeneficio("beneficio anterior").contains("beneficio anterior"));
        verificar(PrevisionalFichaRules.numeroExpedienteValido("000-00-00000000-0-000-00000", null));
        verificar(PrevisionalFichaRules.numeroExpedienteValido(null, "anterior"));
        verificar(PrevisionalFichaRules.numeroExpedienteValido("", "anterior"));
        verificar(PrevisionalFichaRules.numeroExpedienteValido("anterior", "anterior"));
        verificar(!PrevisionalFichaRules.numeroExpedienteValido("distinto", "anterior"));
        verificar(!PrevisionalFichaRules.numeroExpedienteValido("000-00-0000000-0-000-00000", null));
        System.out.println("9 casos OK");
    }
}
