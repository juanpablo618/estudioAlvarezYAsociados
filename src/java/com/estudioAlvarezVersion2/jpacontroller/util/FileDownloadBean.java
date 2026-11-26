package com.estudioAlvarezVersion2.jpacontroller.util;

/**
*
* @author cuello.juanpablo@gmail.com
* @author juanpablo618@hotmail.com
*/
import com.estudioAlvarezVersion2.jpa.DAO;
import com.estudioAlvarezVersion2.jsf.util.RequestCache;
import java.util.Arrays;
import com.estudioAlvarezVersion2.jpa.DatabaseErrors;
import java.io.InputStream;
import java.io.Serializable;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.faces.bean.RequestScoped;
import javax.annotation.PreDestroy;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.context.FacesContext;

import org.primefaces.model.StreamedContent;

@ManagedBean
@RequestScoped
public class FileDownloadBean implements Serializable {
    private final List<TemporaryDocument> documents = new ArrayList<>();

    private StreamedContent detachedContent(InputStream stream, String type, String name) throws SQLException {
        try {
            TemporaryDocument document = new TemporaryDocument(stream, type, name);
            documents.add(document);
            return document;
        } catch (IOException ex) {
            throw new SQLException("No se pudo preparar el documento para descargar.", "HY000", ex);
        }
    }

    @PreDestroy
    public void releaseDocuments() {
        for (TemporaryDocument document : documents) {
            try { document.close(); }
            catch (IOException ex) { DatabaseErrors.log("document.cleanup", ex); }
        }
        documents.clear();
    }


    private static final long serialVersionUID = 626953318628565453L;
    private static final String APPLICATION_PDF = "application/pdf";
    private static final String IMAGE_JPEG = "image/jpeg";
    private static final String ERROR = "Error";

    private StreamedContent filePdf;
    private StreamedContent filePdfDos;
    private StreamedContent filePdfTres;
    private StreamedContent filePdfCuatro;
    private StreamedContent filePdfCinco;

    private StreamedContent file;
    private StreamedContent fileDos;
    private StreamedContent fileTres;
    private StreamedContent fileCuatro;
    private StreamedContent fileCinco;

    private StreamedContent fileFrenteDni;
    private StreamedContent fileDorsoDni;
    private StreamedContent fileDemanda;
    private StreamedContent fileDemandaDos;

    private StreamedContent fileOtraDocumentacion;
    private StreamedContent fileOtraDocumentacionDos;
    private StreamedContent fileOtraDocumentacionTres;
    private StreamedContent fileOtraDocumentacionCuatro;
    private StreamedContent fileOtraDocumentacionCinco;
    private StreamedContent fileOtraDocumentacionSeis;

    private StreamedContent fileCartaPoder;
    private StreamedContent fileCartaPoderDos;
    private StreamedContent fileHistorialLaboralAnses;

    private StreamedContent fileHistorialLaboralOtrasCajas;
    private StreamedContent fileHistorialLaboralOtrasCajasDos;

    private StreamedContent fileBoletaDeAportes;
    private StreamedContent fileBoletaDeAportesDos;

    private StreamedContent fileDocumental;
    private StreamedContent fileDocumentalDos;

    private StreamedContent fileAfipDatosPersonalesPagosOtros;
    private StreamedContent fileAfipDatosPersonalesPagosOtrosDos;
    private StreamedContent fileAfipDatosPersonalesPagosOtrosTres;

    private StreamedContent fileExpAdministrativo;
    private StreamedContent fileExpAdministrativoDos;

    private StreamedContent fileRecibos;
    private StreamedContent fileRecibosDos;
    private StreamedContent fileRecibosTres;
    private StreamedContent fileRecibosCuatro;
    private StreamedContent fileSentencias;
    private StreamedContent fileSentenciasDos;
    private StreamedContent fileSentenciasTres;
    private StreamedContent fileSentenciasCuatro;
    private StreamedContent fileSentenciasCinco;


    private StreamedContent fileLiquidacionBlueCorp;
    private StreamedContent fileLiquidacionBlueCorpDos;
    private StreamedContent fileLiquidacionBlueCorpTres;

    private StreamedContent fileResolucionDenegatoria;
    private StreamedContent fileConvenioDeHonorarios;
    private StreamedContent fileConstanciaDeCbu;

    private StreamedContent fileCronoDeAportes;
    private StreamedContent fileCronoDeAportesDos;

    private StreamedContent frenteDniExpSinCarpeta;
    private StreamedContent dorsoDniExpSinCarpeta;

    private int codigo;

    public StreamedContent getFile() {
        return file;
    }

    public void setFile(StreamedContent file) {
        this.file = file;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public StreamedContent getFileDocumental() {
        return fileDocumental;
    }

    public void setFileDocumental(StreamedContent fileDocumental) {
        this.fileDocumental = fileDocumental;
    }

    public StreamedContent getFileDocumentalDos() {
        return fileDocumentalDos;
    }

    public void setFileDocumentalDos(StreamedContent fileDocumentalDos) {
        this.fileDocumentalDos = fileDocumentalDos;
    }



    public StreamedContent getFilePdf() {
        return filePdf;
    }

    public void setFilePdf(StreamedContent filePdf) {
        this.filePdf = filePdf;
    }

    public StreamedContent getFilePdfDos() {
        return filePdfDos;
    }

    public void setFilePdfDos(StreamedContent filePdfDos) {
        this.filePdfDos = filePdfDos;
    }

    public StreamedContent getFilePdfTres() {
        return filePdfTres;
    }

    public void setFilePdfTres(StreamedContent filePdfTres) {
        this.filePdfTres = filePdfTres;
    }

    public StreamedContent getFilePdfCuatro() {
        return filePdfCuatro;
    }

    public void setFilePdfCuatro(StreamedContent filePdfCuatro) {
        this.filePdfCuatro = filePdfCuatro;
    }

    public StreamedContent getFilePdfCinco() {
        return filePdfCinco;
    }

    public void setFilePdfCinco(StreamedContent filePdfCinco) {
        this.filePdfCinco = filePdfCinco;
    }

    public StreamedContent getFileDos() {
        return fileDos;
    }

    public void setFileDos(StreamedContent fileDos) {
        this.fileDos = fileDos;
    }

    public StreamedContent getFileTres() {
        return fileTres;
    }

    public void setFileTres(StreamedContent fileTres) {
        this.fileTres = fileTres;
    }

    public StreamedContent getFileCuatro() {
        return fileCuatro;
    }

    public void setFileCuatro(StreamedContent fileCuatro) {
        this.fileCuatro = fileCuatro;
    }

    public StreamedContent getFileCinco() {
        return fileCinco;
    }

    public void setFileCinco(StreamedContent fileCinco) {
        this.fileCinco = fileCinco;
    }

    public StreamedContent getFileFrenteDni() {
        return fileFrenteDni;
    }

    public void setFileFrenteDni(StreamedContent fileFrenteDni) {
        this.fileFrenteDni = fileFrenteDni;
    }

    public StreamedContent getFileDorsoDni() {
        return fileDorsoDni;
    }

    public void setFileDorsoDni(StreamedContent fileDorsoDni) {
        this.fileDorsoDni = fileDorsoDni;
    }

    public StreamedContent getFileDemanda() {
        return fileDemanda;
    }

    public void setFileDemanda(StreamedContent fileDemanda) {
        this.fileDemanda = fileDemanda;
    }

    public StreamedContent getFileDemandaDos() {
        return fileDemandaDos;
    }

    public void setFileDemandaDos(StreamedContent fileDemandaDos) {
        this.fileDemandaDos = fileDemandaDos;
    }

    public StreamedContent getFileOtraDocumentacion() {
        return fileOtraDocumentacion;
    }

    public void setFileOtraDocumentacion(StreamedContent fileOtraDocumentacion) {
        this.fileOtraDocumentacion = fileOtraDocumentacion;
    }

    public StreamedContent getFileCronoDeAportes() {
        return fileCronoDeAportes;
    }

    public void setFileCronoDeAportes(StreamedContent fileCronoDeAportes) {
        this.fileCronoDeAportes = fileCronoDeAportes;
    }

    public StreamedContent getFileCronoDeAportesDos() {
        return fileCronoDeAportesDos;
    }

    public void setFileCronoDeAportesDos(StreamedContent fileCronoDeAportesDos) {
        this.fileCronoDeAportesDos = fileCronoDeAportesDos;
    }

    public StreamedContent getFrenteDniExpSinCarpeta() {
        return frenteDniExpSinCarpeta;
    }

    public void setFrenteDniExpSinCarpeta(StreamedContent frenteDniExpSinCarpeta) {
        this.frenteDniExpSinCarpeta = frenteDniExpSinCarpeta;
    }

    public StreamedContent getDorsoDniExpSinCarpeta() {
        return dorsoDniExpSinCarpeta;
    }

    public void setDorsoDniExpSinCarpeta(StreamedContent dorsoDniExpSinCarpeta) {
        this.dorsoDniExpSinCarpeta = dorsoDniExpSinCarpeta;
    }

    public StreamedContent getFileCartaPoder() {
        return fileCartaPoder;
    }

    public void setFileCartaPoder(StreamedContent fileCartaPoder) {
        this.fileCartaPoder = fileCartaPoder;
    }

    public StreamedContent getFileCartaPoderDos() {
        return fileCartaPoderDos;
    }

    public void setFileCartaPoderDos(StreamedContent fileCartaPoderDos) {
        this.fileCartaPoderDos = fileCartaPoderDos;
    }

    public StreamedContent getFileExpAdministrativo() {
        return fileExpAdministrativo;
    }

    public void setFileExpAdministrativo(StreamedContent fileExpAdministrativo) {
        this.fileExpAdministrativo = fileExpAdministrativo;
    }

    public StreamedContent getFileRecibos() {
        return fileRecibos;
    }

    public void setFileRecibos(StreamedContent fileRecibos) {
        this.fileRecibos = fileRecibos;
    }

    public StreamedContent getFileRecibosDos() {
        return fileRecibosDos;
    }

    public void setFileRecibosDos(StreamedContent fileRecibosDos) {
        this.fileRecibosDos = fileRecibosDos;
    }

    public StreamedContent getFileRecibosTres() {
        return fileRecibosTres;
    }

    public void setFileRecibosTres(StreamedContent fileRecibosTres) {
        this.fileRecibosTres = fileRecibosTres;
    }

    public StreamedContent getFileRecibosCuatro() {
        return fileRecibosCuatro;
    }

    public void setFileRecibosCuatro(StreamedContent fileRecibosCuatro) {
        this.fileRecibosCuatro = fileRecibosCuatro;
    }

    public StreamedContent getFileSentencias() {
        return fileSentencias;
    }

    public void setFileSentencias(StreamedContent fileSentencias) {
        this.fileSentencias = fileSentencias;
    }

    public StreamedContent getFileSentenciasDos() {
        return fileSentenciasDos;
    }

    public void setFileSentenciasDos(StreamedContent fileSentenciasDos) {
        this.fileSentenciasDos = fileSentenciasDos;
    }

    public StreamedContent getFileSentenciasTres() {
        return fileSentenciasTres;
    }

    public void setFileSentenciasTres(StreamedContent fileSentenciasTres) {
        this.fileSentenciasTres = fileSentenciasTres;
    }

    public StreamedContent getFileSentenciasCuatro() {
        return fileSentenciasCuatro;
    }

    public void setFileSentenciasCuatro(StreamedContent fileSentenciasCuatro) {
        this.fileSentenciasCuatro = fileSentenciasCuatro;
    }

    public StreamedContent getFileSentenciasCinco() {
        return fileSentenciasCinco;
    }

    public void setFileSentenciasCinco(StreamedContent fileSentenciasCinco) {
        this.fileSentenciasCinco = fileSentenciasCinco;
    }

    public StreamedContent getFileLiquidacionBlueCorp() {
        return fileLiquidacionBlueCorp;
    }

    public void setFileLiquidacionBlueCorp(StreamedContent fileLiquidacionBlueCorp) {
        this.fileLiquidacionBlueCorp = fileLiquidacionBlueCorp;
    }

    public StreamedContent getFileResolucionDenegatoria() {
        return fileResolucionDenegatoria;
    }

    public void setFileResolucionDenegatoria(StreamedContent fileResolucionDenegatoria) {
        this.fileResolucionDenegatoria = fileResolucionDenegatoria;
    }

    public StreamedContent getFileOtraDocumentacionDos() {
        return fileOtraDocumentacionDos;
    }

    public void setFileOtraDocumentacionDos(StreamedContent fileOtraDocumentacionDos) {
        this.fileOtraDocumentacionDos = fileOtraDocumentacionDos;
    }

    public StreamedContent getFileOtraDocumentacionTres() {
        return fileOtraDocumentacionTres;
    }

    public void setFileOtraDocumentacionTres(StreamedContent fileOtraDocumentacionTres) {
        this.fileOtraDocumentacionTres = fileOtraDocumentacionTres;
    }

    public StreamedContent getFileOtraDocumentacionCuatro() {
        return fileOtraDocumentacionCuatro;
    }

    public void setFileOtraDocumentacionCuatro(StreamedContent fileOtraDocumentacionCuatro) {
        this.fileOtraDocumentacionCuatro = fileOtraDocumentacionCuatro;
    }

    public StreamedContent getFileOtraDocumentacionCinco() {
        return fileOtraDocumentacionCinco;
    }

    public void setFileOtraDocumentacionCinco(StreamedContent fileOtraDocumentacionCinco) {
        this.fileOtraDocumentacionCinco = fileOtraDocumentacionCinco;
    }

    public StreamedContent getFileOtraDocumentacionSeis() {
        return fileOtraDocumentacionSeis;
    }

    public void setFileOtraDocumentacionSeis(StreamedContent fileOtraDocumentacionSeis) {
        this.fileOtraDocumentacionSeis = fileOtraDocumentacionSeis;
    }

    public StreamedContent getFileConvenioDeHonorarios() {
        return fileConvenioDeHonorarios;
    }

    public void setFileConvenioDeHonorarios(StreamedContent fileConvenioDeHonorarios) {
        this.fileConvenioDeHonorarios = fileConvenioDeHonorarios;
    }

    public StreamedContent getFileConstanciaDeCbu() {
        return fileConstanciaDeCbu;
    }

    public void setFileConstanciaDeCbu(StreamedContent fileConstanciaDeCbu) {
        this.fileConstanciaDeCbu = fileConstanciaDeCbu;
    }

    public StreamedContent getFileLiquidacionBlueCorpDos() {
        return fileLiquidacionBlueCorpDos;
    }

    public void setFileLiquidacionBlueCorpDos(StreamedContent fileLiquidacionBlueCorpDos) {
        this.fileLiquidacionBlueCorpDos = fileLiquidacionBlueCorpDos;
    }

    public StreamedContent getFileLiquidacionBlueCorpTres() {
        return fileLiquidacionBlueCorpTres;
    }

    public void setFileLiquidacionBlueCorpTres(StreamedContent fileLiquidacionBlueCorpTres) {
        this.fileLiquidacionBlueCorpTres = fileLiquidacionBlueCorpTres;
    }

    public StreamedContent getFileHistorialLaboralAnses() {
        return fileHistorialLaboralAnses;
    }

    public void setFileHistorialLaboralAnses(StreamedContent fileHistorialLaboralAnses) {
        this.fileHistorialLaboralAnses = fileHistorialLaboralAnses;
    }

    public StreamedContent getFileHistorialLaboralOtrasCajas() {
        return fileHistorialLaboralOtrasCajas;
    }

    public void setFileHistorialLaboralOtrasCajas(StreamedContent fileHistorialLaboralOtrasCajas) {
        this.fileHistorialLaboralOtrasCajas = fileHistorialLaboralOtrasCajas;
    }

    public StreamedContent getFileHistorialLaboralOtrasCajasDos() {
        return fileHistorialLaboralOtrasCajasDos;
    }

    public void setFileHistorialLaboralOtrasCajasDos(StreamedContent fileHistorialLaboralOtrasCajasDos) {
        this.fileHistorialLaboralOtrasCajasDos = fileHistorialLaboralOtrasCajasDos;
    }

    public StreamedContent getFileBoletaDeAportes() {
        return fileBoletaDeAportes;
    }

    public void setFileBoletaDeAportes(StreamedContent fileBoletaDeAportes) {
        this.fileBoletaDeAportes = fileBoletaDeAportes;
    }

    public StreamedContent getFileBoletaDeAportesDos() {
        return fileBoletaDeAportesDos;
    }

    public void setFileBoletaDeAportesDos(StreamedContent fileBoletaDeAportesDos) {
        this.fileBoletaDeAportesDos = fileBoletaDeAportesDos;
    }

    public StreamedContent getFileAfipDatosPersonalesPagosOtros() {
        return fileAfipDatosPersonalesPagosOtros;
    }

    public void setFileAfipDatosPersonalesPagosOtros(StreamedContent fileAfipDatosPersonalesPagosOtros) {
        this.fileAfipDatosPersonalesPagosOtros = fileAfipDatosPersonalesPagosOtros;
    }

    public StreamedContent getFileAfipDatosPersonalesPagosOtrosDos() {
        return fileAfipDatosPersonalesPagosOtrosDos;
    }

    public void setFileAfipDatosPersonalesPagosOtrosDos(StreamedContent fileAfipDatosPersonalesPagosOtrosDos) {
        this.fileAfipDatosPersonalesPagosOtrosDos = fileAfipDatosPersonalesPagosOtrosDos;
    }

    public StreamedContent getFileAfipDatosPersonalesPagosOtrosTres() {
        return fileAfipDatosPersonalesPagosOtrosTres;
    }

    public StreamedContent getFileExpAdministrativoDos() {
        return fileExpAdministrativoDos;
    }

    public void setFileExpAdministrativoDos(StreamedContent fileExpAdministrativoDos) {
        this.fileExpAdministrativoDos = fileExpAdministrativoDos;
    }

    public void setFileAfipDatosPersonalesPagosOtrosTres(StreamedContent fileAfipDatosPersonalesPagosOtrosTres) {
        this.fileAfipDatosPersonalesPagosOtrosTres = fileAfipDatosPersonalesPagosOtrosTres;
    }

    public void downloadPDF(int orden) {        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentos WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {

                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {
                                        filePdf = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                    } else {
                                        filePdf = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                    }

                                }
                            }                if (filePdf != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo PDF 1 descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);

                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo PDF 1 para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }

                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro documento pdf 1 con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }

        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero JPG O PDF 1 no descargado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadPDFDos(int orden) {        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentos2 WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {
                                        filePdfDos = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                    } else {
                                        filePdfDos = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                    }

                                }
                            }                if (filePdfDos != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo PDF 2 descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo PDF 2 para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }
                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro documento pdf 2 con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }
        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero JPG O PDF 2 no descargado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadPDFTres(int orden) {        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentos3 WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {
                                        filePdfTres = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                    } else {
                                        filePdfTres = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                    }

                                }
                            }                if (filePdfTres != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo PDF 3 descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo PDF 3 para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }
                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro documento JPG O PDF 3 con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }
        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero JPG O PDF 3 no descargado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadPDFCuatro(int orden) {        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentos4 WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {
                                        filePdfCuatro = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                    } else {
                                        filePdfCuatro = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                    }

                                }
                            }                if (filePdfCuatro != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo JPG O PDF 4 descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo JPG O PDF 4 para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }
                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro documento JPG o PDF 4 con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }
        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero PDF/JPG 4 no descargado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadPDFCinco(int orden) {        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentos5 WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {
                                        filePdfCinco = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                    } else {
                                        filePdfCinco = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                    }
                                }
                            }                if (filePdfCinco != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo PDF 5 descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo PDF 5 para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }
                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro documento pdf 5 con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }
        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero PDF 5 no descargado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public String buscarNombreDeArchivoPDF(int orden) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoPDF", orden), () -> buscarNombreDeArchivoPDFUncached(orden));
    }

    private String buscarNombreDeArchivoPDFUncached(int orden) {        String nombre = "";
        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentos WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage("ERROR", "Nombre del archivo pdf no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo 1 para este expediente";
        } else {
            return nombre;

        }
    }

    public String buscarNombreDeArchivoPDFDos(int orden) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoPDFDos", orden), () -> buscarNombreDeArchivoPDFDosUncached(orden));
    }

    private String buscarNombreDeArchivoPDFDosUncached(int orden) {        String nombre = "";
        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentos2 WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage("ERROR", "Nombre del archivo pdf 2 no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo 2 para este expediente";
        } else {
            return nombre;

        }
    }

    public String buscarNombreDeArchivoPDFTres(int orden) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoPDFTres", orden), () -> buscarNombreDeArchivoPDFTresUncached(orden));
    }

    private String buscarNombreDeArchivoPDFTresUncached(int orden) {        String nombre = "";
        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentos3 WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage("ERROR", "Nombre del archivo pdf 3 no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo 3 para este expediente";
        } else {
            return nombre;

        }
    }

    public String buscarNombreDeArchivoPDFCuatro(int orden) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoPDFCuatro", orden), () -> buscarNombreDeArchivoPDFCuatroUncached(orden));
    }

    private String buscarNombreDeArchivoPDFCuatroUncached(int orden) {        String nombre = "";
        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentos4 WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo 4 no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo 4 para este expediente";
        } else {
            return nombre;
        }
    }

    public String buscarNombreDeArchivoPDFCinco(int orden) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoPDFCinco", orden), () -> buscarNombreDeArchivoPDFCincoUncached(orden));
    }

    private String buscarNombreDeArchivoPDFCincoUncached(int orden) {        String nombre = "";
        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentos5 WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo pdf cinco no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo 5 para este expediente";
        } else {
            return nombre;
        }
    }

    public void downloadCronoDeAportes(int orden) {        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentoscronodeaportes WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    String nombreDelDocumento = rs.getString("nombreDelDocumento");
                                    if (nombreDelDocumento.contains(".xls")) {
                                        fileCronoDeAportes = detachedContent(stream, "application/vnd.ms-excel", nombreDelDocumento);
                                    } else if (nombreDelDocumento.contains(".xlsm")) {
                                        fileCronoDeAportes = detachedContent(stream, "application/vnd.ms-excel.sheet.macroEnabled.12", nombreDelDocumento);
                                    } else {
                                        fileCronoDeAportes = detachedContent(stream, "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", nombreDelDocumento);
                                    }
                                }
                            }                if (fileCronoDeAportes != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo Crono. de aportes descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);

                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo Crono. de aportes para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }

                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro Crono. de aportes con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }

        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero Crono. de aportes no descargado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadCronoDeAportesDos(int orden) {        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentoscronodeaportesdos WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    String nombreDelDocumento = rs.getString("nombreDelDocumento");
                                    if (nombreDelDocumento.contains(".xls")) {
                                        fileCronoDeAportesDos = detachedContent(stream, "application/vnd.ms-excel", nombreDelDocumento);
                                    } else if (nombreDelDocumento.contains(".xlsm")) {
                                        fileCronoDeAportesDos = detachedContent(stream, "application/vnd.ms-excel.sheet.macroEnabled.12", nombreDelDocumento);
                                    } else {
                                        fileCronoDeAportesDos = detachedContent(stream, "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", nombreDelDocumento);
                                    }

                                }
                            }                if (fileCronoDeAportesDos != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo Crono. de aportes 2 descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);

                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo Crono. de aportes 2 para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }

                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro Crono. de aportes 2 con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }

        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero Crono. de aportes 2 no descargado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadFrenteDnideExpSinCarpeta(String cuit) {        try {
            long cuitLong = 0;

            if (!"0".equals(cuit) && cuit != null && !"".equals(cuit)) {
                cuitLong = Long.parseLong(cuit);
            }

            if (cuitLong != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM frenteDniExpSinCarpeta WHERE nroDeCuit = (?);")) {
                        ps.setLong(1, cuitLong);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {
                                        frenteDniExpSinCarpeta = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                    } else {
                                        frenteDniExpSinCarpeta = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                    }

                                }
                            }                if (frenteDniExpSinCarpeta != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo frente dni de exp sin carpeta descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);

                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo frente dni de exp. sin carpeta para este nro de cuit: " + cuitLong);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }

                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro imagen frente dni(de exp. sin carpeta) con ese nro de cuit.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }

        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero frente dni(de exp. sin carpeta) uno no descargado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadDorsoDnideExpSinCarpeta(String cuit) {        try {
            long cuitLong = 0;

            if (!"0".equals(cuit) && cuit != null && !"".equals(cuit)) {
                cuitLong = Long.parseLong(cuit);
            }

            if (cuitLong != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM dorsoDniExpSinCarpeta WHERE nroDeCuit = (?);")) {
                        ps.setLong(1, cuitLong);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {
                                        dorsoDniExpSinCarpeta = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                    } else {
                                        dorsoDniExpSinCarpeta = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                    }

                                }
                            }                if (dorsoDniExpSinCarpeta != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo dorso dni de exp sin carpeta descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);

                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo dorso dni de exp. sin carpeta para este nro de cuit: " + cuitLong);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }

                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro imagen dorso dni(de exp. sin carpeta) con ese nro de cuit.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }

        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero dorso dni(de exp. sin carpeta) uno no descargado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadJPG(int orden) {        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentosjpg WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {
                                        file = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                    } else {
                                        file = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                    }

                                }
                            }                if (file != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo JPG uno descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);

                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo JPG uno para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }

                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro imagen JPG(1) con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }

        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero JPG(1) uno no descargado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadJPGDos(int orden) {        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentosjpg2 WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {
                                        fileDos = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                    } else {
                                        fileDos = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                    }

                                }
                            }                if (fileDos != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo JPG dos descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);

                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo JPG dos para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }

                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro imagen JPG(2) con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }

        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero JPG(2) uno no descargado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadJPGTres(int orden) {        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentosjpg3 WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {
                                        fileTres = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                    } else {
                                        fileTres = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                    }

                                }
                            }                if (fileTres != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo JPG tres descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);

                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo JPG tres para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }

                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro imagen JPG(3) con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }

        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero JPG(3) uno no descargado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadJPGCuatro(int orden) {        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentosjpg4 WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {
                                        fileCuatro = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                    } else {
                                        fileCuatro = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                    }
                                }
                            }                if (fileCuatro != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo cuatro descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);

                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe Archivo cuatro para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }

                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro Archivo JPG O PDF 4 con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }

        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero JPG O PDF 4 no descargado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadJPGCinco(int orden) {        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentosjpg5 WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {
                                        fileCinco = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                    } else {
                                        fileCinco = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                    }
                                }
                            }                if (fileCinco != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo JPG cinco descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);

                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo JPG cinco para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }

                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro imagen JPG(5) con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }

        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero JPG cinco no descargado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadFrenteDni(int orden) {        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentosFrenteDni WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {
                                        fileFrenteDni = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                    } else {
                                        fileFrenteDni = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                    }
                                }
                            }                if (fileFrenteDni != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo JPG uno descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);

                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo JPG uno para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }

                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro imagen JPG(1) con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }

        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero JPG(1) uno no descargado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadDorsoDni(int orden) {        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentosDorsoDni WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {
                                        fileDorsoDni = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                    } else {
                                        fileDorsoDni = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                    }

                                }
                            }                if (fileDorsoDni != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo Dorso DNI descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);

                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo Dorso DNI para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }

                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro Dorso DNI con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }

        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero Dorso DNI no descargado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadDemanda(int orden) {        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentosDemandas WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);


                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {
                                        fileDemanda = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                    } else {
                                        fileDemanda = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                    }
                                }
                            }                if (fileDemanda != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo demanda descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);

                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo demanda para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }

                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro archivo demanda con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }

        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero demanda no descargado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadDemandaDos(int orden) {        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentosDemandasDos WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {
                                        fileDemandaDos = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                    } else {
                                        fileDemandaDos = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                    }
                                }
                            }                if (fileDemandaDos != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo demanda dos descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);

                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo demanda dos para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }

                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro archivo demanda dos con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }

        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero demanda dos no descargado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadOtraDocumentacion(int orden, int numeroDocumento) {
        try {
            if (orden != 0 && numeroDocumento >= 1 && numeroDocumento <= 3) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentosOtraDocumentacion WHERE nroDeOrden = (?) AND numeroDocumento = (?);")) {
                        ps.setInt(1, orden);
                        ps.setInt(2, numeroDocumento);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {

                                        switch (numeroDocumento) {
                                            case 1:
                                            fileOtraDocumentacion = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            ;
                                            break;
                                            case 2:
                                            fileOtraDocumentacionDos = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            ;
                                            break;
                                            case 3:
                                            fileOtraDocumentacionTres = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            ;
                                            break;

                                        }

                                    } else {
                                        switch (numeroDocumento) {
                                            case 1:
                                            fileOtraDocumentacion = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            break;
                                            case 2:
                                            fileOtraDocumentacionDos = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            break;
                                            case 3:
                                            fileOtraDocumentacionTres = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            break;

                                        }
                                    }
                                }
                            }

                            StreamedContent currentFile = null;

                            switch (numeroDocumento) {
                                case 1:
                                currentFile = fileOtraDocumentacion;
                                break;
                                case 2:
                                currentFile = fileOtraDocumentacionDos;
                                break;
                                case 3:
                                currentFile = fileOtraDocumentacionTres;
                                break;
                                default:
                                // Manejar el caso en el que el número de documento no sea válido
                                FacesMessage msg = new FacesMessage(ERROR, "Número de documento no válido: " + numeroDocumento);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                                return;
                            }

                            if (currentFile != null) {
                                FacesMessage msg = new FacesMessage("Éxito", "Archivo Otra Documentación " + numeroDocumento + " descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo Otra Documentación " + numeroDocumento + " para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }
                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "No se encontró Otra Documentación " + numeroDocumento + " con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }
        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero Otra Documentación " + numeroDocumento + " no descargado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadBlueCorp(int orden) {        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentosLiquidacionBlueCorp WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {
                                        fileLiquidacionBlueCorp = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                    } else {
                                        fileLiquidacionBlueCorp = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                    }

                                }
                            }                if (fileLiquidacionBlueCorp != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo BlueCorp 1 descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);

                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo BlueCorp 1 para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }

                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro BlueCorp con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }

        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero BlueCorp no descargado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadBlueCorpDos(int orden) {        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentosLiquidacionBlueCorpDos WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {
                                        fileLiquidacionBlueCorpDos = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                    } else {
                                        fileLiquidacionBlueCorpDos = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                    }

                                }
                            }                if (fileLiquidacionBlueCorpDos != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo BlueCorp 2 descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);

                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo BlueCorp 2 para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }

                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro BlueCorp 2 con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }

        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero BlueCorp 2 no descargado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadBlueCorpTres(int orden) {        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentosLiquidacionBlueCorpTres WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {
                                        fileLiquidacionBlueCorpTres = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                    } else {
                                        fileLiquidacionBlueCorpTres = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                    }

                                }
                            }                if (fileLiquidacionBlueCorpTres != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo BlueCorp 3 descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);

                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo BlueCorp 3 para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }

                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro BlueCorp 3 con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }

        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero BlueCorp 3 no descargado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadOtraDocumentacion(int orden) {        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentosOtraDocumentacion WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {
                                        fileOtraDocumentacion = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                    } else {
                                        fileOtraDocumentacion = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                    }

                                }
                            }                if (fileOtraDocumentacion != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo Otra Documentación descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);

                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo Otra Documentación para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }

                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro Otra Documentación con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }

        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero Otra Documentación no descargada");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadOtraDocumentacionDos(int orden) {        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentosOtraDocumentacionDos WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {
                                        fileOtraDocumentacionDos = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                    } else {
                                        fileOtraDocumentacionDos = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                    }

                                }
                            }                if (fileOtraDocumentacionDos != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo Otra Documentación 2 descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);

                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo Otra Documentación 2 para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }

                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro Otra Documentación 2 con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }

        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero Otra Documentación 2 no descargada");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadOtraDocumentacionTres(int orden) {        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentosOtraDocumentacionTres WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {
                                        fileOtraDocumentacionTres = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                    } else {
                                        fileOtraDocumentacionTres = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                    }

                                }
                            }                if (fileOtraDocumentacionTres != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo Otra Documentación 3 descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);

                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo Otra Documentación 3 para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }

                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro Otra Documentación 3 con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }

        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero Otra Documentación 3 no descargada");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadOtraDocumentacionCuatro(int orden) {        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentosOtraDocumentacionCuatro WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {
                                        fileOtraDocumentacionCuatro = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                    } else {
                                        fileOtraDocumentacionCuatro = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                    }

                                }
                            }                if (fileOtraDocumentacionCuatro != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo Otra Documentación 4 descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);

                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo Otra Documentación 4 para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }

                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro Otra Documentación 4 con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }

        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero Otra Documentación 4 no descargada");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadOtraDocumentacionCinco(int orden) {        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentosOtraDocumentacionCinco WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {
                                        fileOtraDocumentacionCinco = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                    } else {
                                        fileOtraDocumentacionCinco = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                    }

                                }
                            }                if (fileOtraDocumentacionCinco != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo Otra Documentación 5 descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);

                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo Otra Documentación 5 para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }

                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro Otra Documentación 5 con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }

        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero Otra Documentación 5 no descargada");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadOtraDocumentacionSeis(int orden) {        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentosOtraDocumentacionSeis WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {
                                        fileOtraDocumentacionSeis = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                    } else {
                                        fileOtraDocumentacionSeis = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                    }

                                }
                            }                if (fileOtraDocumentacionSeis != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo Otra Documentación 6 descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);

                            } else {
                                FacesMessage msg = new FacesMessage(ERROR, "No existe archivo Otra Documentación 6 para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }

                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage(ERROR, "no se encontro Otra Documentación 6 con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }

        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero Otra Documentación 6 no descargada");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void downloadDocumentoPorNombre(int orden, String nombre) {        StreamedContent fileAlmacenado = null;

        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT documento, nombreDelDocumento FROM documentos" + nombre + " WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) {
                                try (InputStream stream = rs.getBinaryStream("documento")) {
                                    if (String.valueOf(rs.getString("nombreDelDocumento")).contains(".jpg")) {

                                        switch (nombre) {
                                            case "Documental":
                                            fileDocumental = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileDocumental;
                                            break;
                                            case "DocumentalDos":
                                            fileDocumentalDos = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileDocumentalDos;
                                            break;

                                            case "CartaPoder":
                                            fileCartaPoder = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileCartaPoder;
                                            break;
                                            case "CartaPoderDos":
                                            fileCartaPoderDos = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileCartaPoderDos;
                                            break;
                                            case "ExpAdministrativo":
                                            fileExpAdministrativo = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileExpAdministrativo;
                                            break;
                                            case "ExpAdministrativoDos":
                                            fileExpAdministrativoDos = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileExpAdministrativoDos;
                                            break;

                                            case "Recibos":
                                            fileRecibos = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileRecibos;
                                            break;

                                            case "RecibosDos":
                                            fileRecibosDos = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileRecibosDos;
                                            break;

                                            case "RecibosTres":
                                            fileRecibosTres = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileRecibosTres;
                                            break;

                                            case "RecibosCuatro":
                                            fileRecibosCuatro = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileRecibosCuatro;
                                            break;
                                            case "Sentencias":
                                            fileSentencias = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileSentencias;
                                            break;
                                            case "SentenciasDos":
                                            fileSentenciasDos = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileSentenciasDos;
                                            break;
                                            case "SentenciasTres":
                                            fileSentenciasTres = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileSentenciasTres;
                                            break;
                                            case "SentenciasCuatro":
                                            fileSentenciasCuatro = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileSentenciasCuatro;
                                            break;
                                            case "SentenciasCinco":
                                            fileSentenciasCinco = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileSentenciasCinco;
                                            break;

                                            case "LiquidacionBlueCorp":
                                            fileLiquidacionBlueCorp = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileLiquidacionBlueCorp;
                                            break;
                                            case "ResolucionDenegatoria":
                                            fileResolucionDenegatoria = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileResolucionDenegatoria;
                                            break;
                                            case "ConvenioDeHonorarios":
                                            fileConvenioDeHonorarios = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileConvenioDeHonorarios;
                                            break;
                                            case "ConstanciaDeCbu":
                                            fileConstanciaDeCbu = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileConstanciaDeCbu;
                                            break;
                                            case "HistorialLaboralAnses":
                                            fileHistorialLaboralAnses = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileHistorialLaboralAnses;
                                            break;
                                            case "HistorialLaboralOtrasCajas":
                                            fileHistorialLaboralOtrasCajas = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileHistorialLaboralOtrasCajas;
                                            break;
                                            case "HistorialLaboralOtrasCajasDos":
                                            fileHistorialLaboralOtrasCajasDos = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileHistorialLaboralOtrasCajasDos;
                                            break;
                                            case "BoletaDeAportes":
                                            fileBoletaDeAportes = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileBoletaDeAportes;
                                            break;
                                            case "BoletaDeAportesDos":
                                            fileBoletaDeAportesDos = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileBoletaDeAportesDos;
                                            break;
                                            case "AfipDatosPersonalesPagosOtros":
                                            fileAfipDatosPersonalesPagosOtros = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileAfipDatosPersonalesPagosOtros;
                                            break;
                                            case "AfipDatosPersonalesPagosOtrosDos":
                                            fileAfipDatosPersonalesPagosOtrosDos = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileAfipDatosPersonalesPagosOtrosDos;
                                            break;
                                            case "AfipDatosPersonalesPagosOtrosTres":
                                            fileAfipDatosPersonalesPagosOtrosTres = detachedContent(stream, IMAGE_JPEG, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileAfipDatosPersonalesPagosOtrosTres;
                                            break;

                                        }

                                    } else {

                                        switch (nombre) {
                                            case "Documental":
                                            fileDocumental = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileDocumental;
                                            break;
                                            case "DocumentalDos":
                                            fileDocumentalDos = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileDocumentalDos;
                                            break;
                                            case "CartaPoder":
                                            fileCartaPoder = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileCartaPoder;
                                            break;
                                            case "CartaPoderDos":
                                            fileCartaPoderDos = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileCartaPoderDos;
                                            break;
                                            case "ExpAdministrativo":
                                            fileExpAdministrativo = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileExpAdministrativo;
                                            break;
                                            case "ExpAdministrativoDos":
                                            fileExpAdministrativoDos = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileExpAdministrativoDos;
                                            break;
                                            case "Recibos":
                                            fileRecibos = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileRecibos;
                                            break;
                                            case "RecibosDos":
                                            fileRecibosDos = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileRecibosDos;
                                            break;
                                            case "RecibosTres":
                                            fileRecibosTres = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileRecibosTres;
                                            break;
                                            case "RecibosCuatro":
                                            fileRecibosCuatro = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileRecibosCuatro;
                                            break;
                                            case "Sentencias":
                                            fileSentencias = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileSentencias;
                                            break;
                                            case "SentenciasDos":
                                            fileSentenciasDos = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileSentenciasDos;
                                            break;
                                            case "SentenciasTres":
                                            fileSentenciasTres = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileSentenciasTres;
                                            break;
                                            case "SentenciasCuatro":
                                            fileSentenciasCuatro = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileSentenciasCuatro;
                                            break;
                                            case "SentenciasCinco":
                                            fileSentenciasCinco = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileSentenciasCinco;
                                            break;
                                            case "LiquidacionBlueCorp":
                                            fileLiquidacionBlueCorp = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileLiquidacionBlueCorp;
                                            break;
                                            case "ResolucionDenegatoria":
                                            fileResolucionDenegatoria = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileResolucionDenegatoria;
                                            break;

                                            case "ConvenioDeHonorarios":
                                            fileConvenioDeHonorarios = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileConvenioDeHonorarios;
                                            break;

                                            case "ConstanciaDeCbu":
                                            fileConstanciaDeCbu = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileConstanciaDeCbu;
                                            break;
                                            case "HistorialLaboralAnses":
                                            fileHistorialLaboralAnses = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileHistorialLaboralAnses;
                                            break;
                                            case "HistorialLaboralOtrasCajas":
                                            fileHistorialLaboralOtrasCajas = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileHistorialLaboralOtrasCajas;
                                            break;
                                            case "HistorialLaboralOtrasCajasDos":
                                            fileHistorialLaboralOtrasCajasDos = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileHistorialLaboralOtrasCajasDos;
                                            break;
                                            case "BoletaDeAportes":
                                            fileBoletaDeAportes = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileBoletaDeAportes;
                                            break;
                                            case "BoletaDeAportesDos":
                                            fileBoletaDeAportesDos = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileBoletaDeAportesDos;
                                            break;
                                            case "AfipDatosPersonalesPagosOtros":
                                            fileAfipDatosPersonalesPagosOtros = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileAfipDatosPersonalesPagosOtros;
                                            break;
                                            case "AfipDatosPersonalesPagosOtrosDos":
                                            fileAfipDatosPersonalesPagosOtrosDos = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileAfipDatosPersonalesPagosOtrosDos;
                                            break;
                                            case "AfipDatosPersonalesPagosOtrosTres":
                                            fileAfipDatosPersonalesPagosOtrosTres = detachedContent(stream, APPLICATION_PDF, rs.getString("nombreDelDocumento"));
                                            fileAlmacenado = fileAfipDatosPersonalesPagosOtrosTres;
                                            break;

                                        }

                                    }

                                }
                            }                if (fileAlmacenado != null) {
                                FacesMessage msg = new FacesMessage("Exito", "archivo " + nombre + " descargado exitosamente.");
                                FacesContext.getCurrentInstance().addMessage(null, msg);

                            } else {
                                FacesMessage msg = new FacesMessage("ERROR", "No existe archivo " + nombre + " para este nro de orden: " + orden);
                                FacesContext.getCurrentInstance().addMessage(null, msg);
                            }

                        }
                    }
                }
            } else {
                FacesMessage msg = new FacesMessage("ERROR", "no se encontro " + nombre + " con ese nro de orden.");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }

        } catch (IOException | SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Fichero " + nombre + " no descargada");
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public String buscarNombreDeArchivoCronoDeAportes(int orden) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoCronoDeAportes", orden), () -> buscarNombreDeArchivoCronoDeAportesUncached(orden));
    }

    private String buscarNombreDeArchivoCronoDeAportesUncached(int orden) {        String nombre = "";
        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentoscronodeaportes WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo Crono. de aportes no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo Crono. de aportes para este expediente";
        } else {
            return nombre;
        }
    }

    public String buscarNombreDeArchivoCronoDeAportesDos(int orden) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoCronoDeAportesDos", orden), () -> buscarNombreDeArchivoCronoDeAportesDosUncached(orden));
    }

    private String buscarNombreDeArchivoCronoDeAportesDosUncached(int orden) {        String nombre = "";
        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentoscronodeaportesdos WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo Crono. de aportes dos no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo Crono. de aportes dos para este expediente";
        } else {
            return nombre;
        }
    }

    public String buscarNombreDeArchivoJPG(int orden) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoJPG", orden), () -> buscarNombreDeArchivoJPGUncached(orden));
    }

    private String buscarNombreDeArchivoJPGUncached(int orden) {        String nombre = "";
        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentosjpg WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage("ERROR", "Nombre del archivo JPG uno no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo 1 para este expediente";
        } else {
            return nombre;

        }
    }

    public String buscarFrenteDniParaExpSinCarpeta(String cuit) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarFrenteDniParaExpSinCarpeta", cuit), () -> buscarFrenteDniParaExpSinCarpetaUncached(cuit));
    }

    private String buscarFrenteDniParaExpSinCarpetaUncached(String cuit) {        String nombre = "";

        long cuitLong = 0;

        if (!"0".equals(cuit) && cuit != null && !"".equals(cuit)) {
            cuitLong = Long.parseLong(cuit);
        }

        try {
            if (cuitLong != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM frenteDniExpSinCarpeta WHERE nroDeCuit = (?);")) {
                        ps.setLong(1, cuitLong);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre frente dni para exp. sin carpeta no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe frente dni para este expediente sin carpeta";
        } else {
            return nombre;

        }
    }

    public String buscarDorsoDniParaExpSinCarpeta(String cuit) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarDorsoDniParaExpSinCarpeta", cuit), () -> buscarDorsoDniParaExpSinCarpetaUncached(cuit));
    }

    private String buscarDorsoDniParaExpSinCarpetaUncached(String cuit) {        String nombre = "";

        long cuitLong = 0;

        if (!"0".equals(cuit) && cuit != null && !"".equals(cuit)) {
            cuitLong = Long.parseLong(cuit);
        }

        try {
            if (cuitLong != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM dorsoDniExpSinCarpeta WHERE nroDeCuit = (?);")) {
                        ps.setLong(1, cuitLong);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo dorso dni para exp. sin carpeta no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe dorso dni para este expediente sin carpeta";
        } else {
            return nombre;

        }
    }

    public String buscarNombreDeArchivoJPGDos(int orden) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoJPGDos", orden), () -> buscarNombreDeArchivoJPGDosUncached(orden));
    }

    private String buscarNombreDeArchivoJPGDosUncached(int orden) {        String nombre = "";
        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentosjpg2 WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo JPG Dos no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo 2 para este expediente";
        } else {
            return nombre;

        }
    }

    public String buscarNombreDeArchivoJPGTres(int orden) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoJPGTres", orden), () -> buscarNombreDeArchivoJPGTresUncached(orden));
    }

    private String buscarNombreDeArchivoJPGTresUncached(int orden) {        String nombre = "";
        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentosjpg3 WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo JPG Tres no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo 3 para este expediente";
        } else {
            return nombre;

        }
    }

    public String buscarNombreDeArchivoJPGCuatro(int orden) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoJPGCuatro", orden), () -> buscarNombreDeArchivoJPGCuatroUncached(orden));
    }

    private String buscarNombreDeArchivoJPGCuatroUncached(int orden) {        String nombre = "";
        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentosjpg4 WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo JPG Cuatro no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo 4 para este expediente";
        } else {
            return nombre;

        }
    }

    public String buscarNombreDeArchivoJPGCinco(int orden) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoJPGCinco", orden), () -> buscarNombreDeArchivoJPGCincoUncached(orden));
    }

    private String buscarNombreDeArchivoJPGCincoUncached(int orden) {        String nombre = "";
        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentosjpg5 WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo JPG Cinco no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo 5 para este expediente";
        } else {
            return nombre;

        }
    }

    public String buscarNombreDeArchivoFrenteDni(int orden) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoFrenteDni", orden), () -> buscarNombreDeArchivoFrenteDniUncached(orden));
    }

    private String buscarNombreDeArchivoFrenteDniUncached(int orden) {        String nombre = "";
        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentosFrenteDni WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo JPG uno no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo frente de dni";
        } else {
            return nombre;

        }
    }

    public String buscarNombreDeArchivoDorsoDni(int orden) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoDorsoDni", orden), () -> buscarNombreDeArchivoDorsoDniUncached(orden));
    }

    private String buscarNombreDeArchivoDorsoDniUncached(int orden) {        String nombre = "";
        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentosDorsoDni WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo JPG uno no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo dorso de dni";
        } else {
            return nombre;

        }
    }

    public String buscarNombreDeArchivoDemanda(int orden) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoDemanda", orden), () -> buscarNombreDeArchivoDemandaUncached(orden));
    }

    private String buscarNombreDeArchivoDemandaUncached(int orden) {        String nombre = "";
        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentosDemandas WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo Demanda no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo demanda";
        } else {
            return nombre;

        }
    }

    public String buscarNombreDeArchivoDemandaDos(int orden) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoDemandaDos", orden), () -> buscarNombreDeArchivoDemandaDosUncached(orden));
    }

    private String buscarNombreDeArchivoDemandaDosUncached(int orden) {        String nombre = "";
        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentosDemandasDos WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo Demanda dos no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo demanda dos";
        } else {
            return nombre;

        }
    }

    public String buscarNombreDeArchivoOtraDocumentacion(int orden, int numeroDocumento) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoOtraDocumentacion", orden, numeroDocumento), () -> buscarNombreDeArchivoOtraDocumentacionUncached(orden, numeroDocumento));
    }

    private String buscarNombreDeArchivoOtraDocumentacionUncached(int orden, int numeroDocumento) {        String nombre = "";

        try {
            if (orden != 0 && numeroDocumento >= 1 && numeroDocumento <= 3) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentosOtraDocumentacion WHERE nroDeOrden = (?) AND numeroDocumento = (?);")) {
                        ps.setInt(1, orden);
                        ps.setInt(2, numeroDocumento);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }
                        }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo otra documentación " + numeroDocumento + " no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }

        if ("".equals(nombre)) {
            return "No existe archivo para Otra Documentación " + numeroDocumento;
        } else {
            return nombre;
        }
    }

    public String buscarNombreDeArchivoBluecorp(int orden, int numeroDocumento) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoBluecorp", orden, numeroDocumento), () -> buscarNombreDeArchivoBluecorpUncached(orden, numeroDocumento));
    }

    private String buscarNombreDeArchivoBluecorpUncached(int orden, int numeroDocumento) {        String nombre = "";

        try {
            if (orden != 0 && numeroDocumento >= 1 && numeroDocumento <= 3) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentosliquidacionbluecorp WHERE nroDeOrden = (?) AND numeroDocumento = (?);")) {
                        ps.setInt(1, orden);
                        ps.setInt(2, numeroDocumento);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }
                        }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo otra documentación " + numeroDocumento + " no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }

        if ("".equals(nombre)) {
            return "No existe archivo para BlueCorp " + numeroDocumento;
        } else {
            return nombre;
        }
    }

    public String buscarNombreDeArchivoBlueCorp(int orden) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoBlueCorp", orden), () -> buscarNombreDeArchivoBlueCorpUncached(orden));
    }

    private String buscarNombreDeArchivoBlueCorpUncached(int orden) {        String nombre = "";
        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentosLiquidacionBlueCorp WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo liquidacionbluecorp uno no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo para liquidacionbluecorp 1";
        } else {
            return nombre;

        }
    }

    public String buscarNombreDeArchivoBlueCorpDos(int orden) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoBlueCorpDos", orden), () -> buscarNombreDeArchivoBlueCorpDosUncached(orden));
    }

    private String buscarNombreDeArchivoBlueCorpDosUncached(int orden) {        String nombre = "";
        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentosLiquidacionBlueCorpDos WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo liquidacionbluecorp 2 no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo para liquidacionbluecorp 2";
        } else {
            return nombre;

        }
    }

    public String buscarNombreDeArchivoBlueCorpTres(int orden) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoBlueCorpTres", orden), () -> buscarNombreDeArchivoBlueCorpTresUncached(orden));
    }

    private String buscarNombreDeArchivoBlueCorpTresUncached(int orden) {        String nombre = "";
        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentosLiquidacionBlueCorpTres WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo liquidacionbluecorp 3 no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo para liquidacionbluecorp 3";
        } else {
            return nombre;

        }
    }

    public String buscarNombreDeArchivoOtraDocumentacion(int orden) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoOtraDocumentacion", orden), () -> buscarNombreDeArchivoOtraDocumentacionUncached(orden));
    }

    private String buscarNombreDeArchivoOtraDocumentacionUncached(int orden) {        String nombre = "";
        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentosOtraDocumentacion WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo otra documentación no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo para Otra Documentación";
        } else {
            return nombre;

        }
    }

    public String buscarNombreDeArchivoOtraDocumentacionDos(int orden) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoOtraDocumentacionDos", orden), () -> buscarNombreDeArchivoOtraDocumentacionDosUncached(orden));
    }

    private String buscarNombreDeArchivoOtraDocumentacionDosUncached(int orden) {        String nombre = "";
        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentosOtraDocumentacionDos WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo otra documentación Dos no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo para Otra Documentación dos";
        } else {
            return nombre;

        }
    }

    public String buscarNombreDeArchivoOtraDocumentacionTres(int orden) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoOtraDocumentacionTres", orden), () -> buscarNombreDeArchivoOtraDocumentacionTresUncached(orden));
    }

    private String buscarNombreDeArchivoOtraDocumentacionTresUncached(int orden) {        String nombre = "";
        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentosOtraDocumentacionTres WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo otra documentación Tres no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo para Otra Documentación Tres";
        } else {
            return nombre;

        }
    }

    public String buscarNombreDeArchivoOtraDocumentacionCuatro(int orden) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoOtraDocumentacionCuatro", orden), () -> buscarNombreDeArchivoOtraDocumentacionCuatroUncached(orden));
    }

    private String buscarNombreDeArchivoOtraDocumentacionCuatroUncached(int orden) {        String nombre = "";
        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentosOtraDocumentacionCuatro WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo otra documentación 4 no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo para Otra Documentación 4";
        } else {
            return nombre;

        }
    }

    public String buscarNombreDeArchivoOtraDocumentacionCinco(int orden) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoOtraDocumentacionCinco", orden), () -> buscarNombreDeArchivoOtraDocumentacionCincoUncached(orden));
    }

    private String buscarNombreDeArchivoOtraDocumentacionCincoUncached(int orden) {        String nombre = "";
        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentosOtraDocumentacionCinco WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo otra documentación 5 no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo para Otra Documentación 5";
        } else {
            return nombre;

        }
    }

    public String buscarNombreDeArchivoOtraDocumentacionSeis(int orden) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivoOtraDocumentacionSeis", orden), () -> buscarNombreDeArchivoOtraDocumentacionSeisUncached(orden));
    }

    private String buscarNombreDeArchivoOtraDocumentacionSeisUncached(int orden) {        String nombre = "";
        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentosOtraDocumentacionSeis WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo otra documentación 6 no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo para Otra Documentación 6";
        } else {
            return nombre;

        }
    }

    public String buscarNombreFrenteDniParaExpSinCarpeta(String cuit) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreFrenteDniParaExpSinCarpeta", cuit), () -> buscarNombreFrenteDniParaExpSinCarpetaUncached(cuit));
    }

    private String buscarNombreFrenteDniParaExpSinCarpetaUncached(String cuit) {        String nombre = "";
        long cuitLong = 0;

        if (!"0".equals(cuit) && cuit != null && !"".equals(cuit)) {
            cuitLong = Long.parseLong(cuit);
        }

        try {
            if (!"0".equals(cuit)) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM frenteDniExpSinCarpeta WHERE nroDeCuit = (?);")) {
                        ps.setLong(1, cuitLong);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo frente dni exp. sin Carpeta no enontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo para exp. sin carpeta frente dni";
        } else {
            return nombre;

        }

    }

    public String buscarNombreDorsoDniParaExpSinCarpeta(String cuit) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDorsoDniParaExpSinCarpeta", cuit), () -> buscarNombreDorsoDniParaExpSinCarpetaUncached(cuit));
    }

    private String buscarNombreDorsoDniParaExpSinCarpetaUncached(String cuit) {        String nombre = "";
        long cuitLong = 0;

        if (!"0".equals(cuit) && cuit != null && !"".equals(cuit)) {
            cuitLong = Long.parseLong(cuit);
        }

        try {
            if (!"0".equals(cuit)) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM dorsoDniExpSinCarpeta WHERE nroDeCuit = (?);")) {
                        ps.setLong(1, cuitLong);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo dorso dni exp. sin Carpeta no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo para dorso dni de exp. sin carpeta";
        } else {
            return nombre;

        }

    }

    public String buscarNombreDeArchivo(int orden, String nombreDeArchivo) {
        return RequestCache.get(Arrays.asList("FileDownloadBean.buscarNombreDeArchivo", orden, nombreDeArchivo), () -> buscarNombreDeArchivoUncached(orden, nombreDeArchivo));
    }

    private String buscarNombreDeArchivoUncached(int orden, String nombreDeArchivo) {        String nombre = "";

        try {
            if (orden != 0) {
                try (Connection con = DAO.getConnection()) {
                    try (PreparedStatement ps = con.prepareStatement("SELECT nombreDelDocumento FROM documentos" + nombreDeArchivo + " WHERE nroDeOrden = (?);")) {
                        ps.setInt(1, orden);

                        try (ResultSet rs = ps.executeQuery()) {

                            while (rs.next()) {
                                nombre = rs.getString(1);
                            }            }
                    }
                }
            }
        } catch (SQLException e) {
            DatabaseErrors.log("document.download", e);
            FacesContext.getCurrentInstance().validationFailed();
            FacesMessage msg = new FacesMessage(ERROR, "Nombre del archivo " + nombreDeArchivo + " no encontrado");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            return "Error al consultar el documento";
        }
        if ("".equals(nombre)) {
            return "no existe archivo para " + nombreDeArchivo;
        } else {
            return nombre;

        }

    }

    public int cantidadArchivosOtrasCajas(int orden, String nombrearchivo, String nombrearchivo2) {
        int cantidad = 0; // Valor inicial

        if (orden != 0) {
            boolean nombre = buscarNombreDeArchivo(orden, nombrearchivo).contains("no existe archivo");
            boolean nombre2 = buscarNombreDeArchivo(orden, nombrearchivo2).contains("no existe archivo");

            if (nombre == false) {
                cantidad += 1;
            }
            if (nombre2 == false) {
                cantidad += 1;
            } else {

                return cantidad;
            }
        }

        return cantidad;
    }

    public int cantidadArchivosBoletasDeAportes(int orden, String nombrearchivo, String nombrearchivo2) {
        int cantidad = 0; // Valor inicial

        if (orden != 0) {
            boolean nombre = buscarNombreDeArchivo(orden, nombrearchivo).contains("no existe archivo");
            boolean nombre2 = buscarNombreDeArchivo(orden, nombrearchivo2).contains("no existe archivo");

            if (nombre == false) {
                cantidad += 1;
            }
            if (nombre2 == false) {
                cantidad += 1;
            } else {

                return cantidad;
            }
        }

        return cantidad;
    }

    public int cantidadArchivosDocumental(int orden, String nombrearchivo, String nombrearchivo2) {
        int cantidad = 0; // Valor inicial

        if (orden != 0) {
            boolean nombre = buscarNombreDeArchivo(orden, nombrearchivo).contains("no existe archivo");
            boolean nombre2 = buscarNombreDeArchivo(orden, nombrearchivo2).contains("no existe archivo");

            if (nombre == false) {
                cantidad += 1;
            }
            if (nombre2 == false) {
                cantidad += 1;
            } else {

                return cantidad;
            }
        }

        return cantidad;
    }

    public int otrosPagos(int orden, String nombrearchivo, String nombrearchivo2, String nombrearchivo3) {
        int cantidad = 0; // Valor inicial

        if (orden != 0) {
            boolean nombre = buscarNombreDeArchivo(orden, nombrearchivo).contains("no existe archivo");
            boolean nombre2 = buscarNombreDeArchivo(orden, nombrearchivo2).contains("no existe archivo");
            boolean nombre3 = buscarNombreDeArchivo(orden, nombrearchivo3).contains("no existe archivo");

            if (nombre == false) {
                cantidad += 1;
            }
            if (nombre2 == false) {
                cantidad += 1;
            }
            if (nombre3 == false) {
                cantidad += 1;
            } else {

                return cantidad;
            }
        }

        return cantidad;
    }

    public int CronoAportes(int orden) {
        int cantidad = 0; // Valor inicial

        if (orden != 0) {
            boolean nombre = buscarNombreDeArchivoCronoDeAportes(orden).contains("no existe archivo");
            boolean nombre2 = buscarNombreDeArchivoCronoDeAportesDos(orden).contains("no existe archivo");

            if (nombre == false) {
                cantidad += 1;
            }
            if (nombre2 == false) {
                cantidad += 1;
            } else {

                return cantidad;
            }
        }

        return cantidad;
    }

    public int cantidadDni(int orden) {
        int cantidad = 0; // Valor inicial

        if (orden != 0) {
            boolean nombre = buscarNombreDeArchivoFrenteDni(orden).contains("no existe archivo");
            boolean nombre2 = buscarNombreDeArchivoDorsoDni(orden).contains("no existe archivo");

            if (nombre == false) {
                cantidad += 1;
            }
            if (nombre2 == false) {
                cantidad += 1;
            } else {

                return cantidad;
            }
        }

        return cantidad;
    }

    public int cantidadDemandas(int orden) {
        int cantidad = 0; // Valor inicial

        if (orden != 0) {
            boolean nombre = buscarNombreDeArchivoDemanda(orden).contains("no existe archivo");
            boolean nombre2 = buscarNombreDeArchivoDemandaDos(orden).contains("no existe archivo");

            if (nombre == false) {
                cantidad += 1;
            }
            if (nombre2 == false) {
                cantidad += 1;
            } else {

                return cantidad;
            }
        }

        return cantidad;
    }

    public int cantidadOtraDoc(int orden) {
        int cantidad = 0; // Valor inicial

        if (orden != 0) {
            boolean nombre = buscarNombreDeArchivoOtraDocumentacion(orden).contains("no existe archivo");
            boolean nombre2 = buscarNombreDeArchivoOtraDocumentacionDos(orden).contains("no existe archivo");
            boolean nombre3 = buscarNombreDeArchivoOtraDocumentacionTres(orden).contains("no existe archivo");

            if (nombre == false) {
                cantidad += 1;
            }
            if (nombre2 == false) {
                cantidad += 1;
            }
            if (nombre3 == false) {
                cantidad += 1;
            } else {

                return cantidad;
            }
        }

        return cantidad;
    }

    public int cantidadBluecorp(int orden) {
        int cantidad = 0; // Valor inicial

        if (orden != 0) {
            boolean nombre = buscarNombreDeArchivoBlueCorp(orden).contains("no existe archivo");
            boolean nombre2 = buscarNombreDeArchivoBlueCorpDos(orden).contains("no existe archivo");
            boolean nombre3 = buscarNombreDeArchivoBlueCorpTres(orden).contains("no existe archivo");

            if (nombre == false) {
                cantidad += 1;
            }
            if (nombre2 == false) {
                cantidad += 1;
            }
            if (nombre3 == false) {
                cantidad += 1;
            } else {

                return cantidad;
            }
        }

        return cantidad;
    }


    public int cantidadArchivosCartaPoder(int orden) {
        int cantidad = 0;

        if (orden != 0) {
            if (!buscarNombreDeArchivo(orden, "CartaPoder").contains("no existe archivo")) {
                cantidad += 1;
            }
            if (!buscarNombreDeArchivo(orden, "CartaPoderDos").contains("no existe archivo")) {
                cantidad += 1;
            }
        }

        return cantidad;
    }

    public int cantidadArchivos(int orden, String nombrearchivo) {
        int cantidad = 0; // Valor inicial

        if (orden != 0) {
            boolean nombre = buscarNombreDeArchivo(orden, nombrearchivo).contains("no existe archivo");

            if (nombre == false) {
                cantidad += 1;
            } else {

                return cantidad;
            }
        }

        return cantidad;
    }

    public int cantidadSentencias(int orden) {
        int cantidad = 0;

        if (orden != 0) {
            String[] nombres = {"Sentencias", "SentenciasDos", "SentenciasTres", "SentenciasCuatro", "SentenciasCinco"};
            for (String nombreArchivo : nombres) {
                if (!buscarNombreDeArchivo(orden, nombreArchivo).contains("no existe archivo")) {
                    cantidad += 1;
                }
            }
        }

        return cantidad;
    }

    public int cantidadPartidas(int orden) {
        int cantidadPartidas = 0; // Valor inicial

        if (orden != 0) {
            boolean nombre = buscarNombreDeArchivoJPG(orden).contains("no existe archivo");
            boolean nombre2 = buscarNombreDeArchivoJPGDos(orden).contains("no existe archivo");
            boolean nombre3 = buscarNombreDeArchivoJPGTres(orden).contains("no existe archivo");
            boolean nombre4 = buscarNombreDeArchivoJPGCuatro(orden).contains("no existe archivo");
            boolean nombre5 = buscarNombreDeArchivoJPGCinco(orden).contains("no existe archivo");
            boolean nombre6 = buscarNombreDeArchivoPDF(orden).contains("no existe archivo");
            boolean nombre7 = buscarNombreDeArchivoPDFDos(orden).contains("no existe archivo");
            boolean nombre8 = buscarNombreDeArchivoPDFTres(orden).contains("no existe archivo");
            boolean nombre9 = buscarNombreDeArchivoPDFCuatro(orden).contains("no existe archivo");
            boolean nombre10 = buscarNombreDeArchivoPDFCinco(orden).contains("no existe archivo");

            if (nombre == false) {
                cantidadPartidas += 1;
            }
            if (nombre2 == false) {
                cantidadPartidas += 1;
            }
            if (nombre3 == false) {
                cantidadPartidas += 1;
            }
            if (nombre4 == false) {
                cantidadPartidas += 1;
            }
            if (nombre5 == false) {
                cantidadPartidas += 1;
            }
            if (nombre6 == false) {
                cantidadPartidas += 1;
            }
            if (nombre7 == false) {
                cantidadPartidas += 1;
            }
            if (nombre8 == false) {
                cantidadPartidas += 1;
            }
            if (nombre9 == false) {
                cantidadPartidas += 1;
            }
            if (nombre10 == false) {
                cantidadPartidas += 1;
            } else {
                return cantidadPartidas;
            }
        }

        return cantidadPartidas;
    }

}
