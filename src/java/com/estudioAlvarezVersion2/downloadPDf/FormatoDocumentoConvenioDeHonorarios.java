package com.estudioAlvarezVersion2.downloadPDf;

import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Image;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfPageEventHelper;
import com.lowagie.text.pdf.PdfWriter;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.faces.context.FacesContext;

public class FormatoDocumentoConvenioDeHonorarios extends PdfPageEventHelper {

    private static final Logger LOG = Logger.getLogger(FormatoDocumentoConvenioDeHonorarios.class.getName());

    private Image imagen;
    private final PdfPTable table = new PdfPTable(2);

    public FormatoDocumentoConvenioDeHonorarios() {
        table.setTotalWidth(350f);
        try {
            FacesContext context = FacesContext.getCurrentInstance();
            ConfiguracionesGeneralesController configuraciones = context.getApplication()
                    .evaluateExpressionGet(context, "#{configuracionesGeneralesController}", ConfiguracionesGeneralesController.class);
            String logo = configuraciones.getConfiguracionesGenerales(1).getUrlDeLogoMundoLimpieza();
            if (logo == null || logo.trim().isEmpty()) {
                LOG.warning("Logo del membrete sin configurar. El PDF se genera sin logo.");
                return;
            }
            Image imagenCargada = Image.getInstance(logo);
            imagenCargada.setAbsolutePosition(10, 650f);
            imagen = imagenCargada;
        } catch (Exception e) {
            LOG.log(Level.WARNING, "No se pudo cargar el logo del membrete ({0}). El PDF se genera sin logo.",
                    e.getClass().getSimpleName());
        }
    }

    @Override
    public void onEndPage(PdfWriter writer, Document document) {
        PdfContentByte pagina = writer.getDirectContent();
        if (imagen != null) {
            try {
                // El contenido del evento se dibuja en la página, no en el flujo del documento.
                pagina.addImage(imagen);
            } catch (DocumentException e) {
                LOG.log(Level.WARNING, "No se pudo dibujar el logo del membrete ({0}).",
                        e.getClass().getSimpleName());
                imagen = null;
            }
        }
        table.writeSelectedRows(0, -1, 140f, 700f, pagina);
    }
}
