package com.estudioAlvarezVersion2.jsf;

import com.estudioAlvarezVersion2.Login.SessionUtils;
import com.estudioAlvarezVersion2.jpa.Agenda;
import com.estudioAlvarezVersion2.jpa.Expediente;
import com.estudioAlvarezVersion2.jpa.ExpedienteDAO;
import com.estudioAlvarezVersion2.jpa.Comunicacion;
import com.estudioAlvarezVersion2.jpa.Consulta;
import com.estudioAlvarezVersion2.jpa.EventoDeCausasJudiciales;
import com.estudioAlvarezVersion2.jpa.FechasRestringidas;
import com.estudioAlvarezVersion2.jpa.Turno;
import com.estudioAlvarezVersion2.jsf.util.JsfUtil;
import com.estudioAlvarezVersion2.jsf.util.JsfUtil.PersistAction;
import com.estudioAlvarezVersion2.jpacontroller.ExpedienteFacade;
import com.estudioAlvarezVersion2.jpacontroller.util.ExpedienteUtils;
import java.io.IOException;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import javax.ejb.EJB;
import javax.ejb.EJBException;
import javax.el.ELException;
import javax.inject.Named;
import javax.faces.application.FacesMessage;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseId;
import javax.faces.convert.Converter;
import javax.faces.validator.ValidatorException;
import com.estudioAlvarezVersion2.jsf.util.PrevisionalFichaRules;
import javax.faces.convert.FacesConverter;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import javax.faces.view.ViewScoped;
import javax.persistence.EntityManager;
import javax.persistence.OptimisticLockException;
import javax.persistence.PersistenceContext;
import javax.servlet.http.HttpSession;
import org.primefaces.context.RequestContext;
import org.primefaces.event.SelectEvent;

@Named("expedienteController")
@ViewScoped
public class ExpedienteController implements Serializable {

    @EJB
    private com.estudioAlvarezVersion2.jpacontroller.ExpedienteFacade ejbFacade;

    @PersistenceContext(unitName = "EstudioAlvarezVersion2PU")
    private EntityManager em;

    private List<Expediente> items = null;
    private List<Expediente> activeItems = null;
    private boolean mostrarSoloActivos = true;  // Mostrar solo activos por defecto

    private Expediente selected;
    private Expediente selectedParaHonorarios;
    private Expediente selectedDesdeWithSession;

    private Expediente selectedParaVerExp;
    private String estadoDelTramiteSelected;
    private String fechaDeCumpleSelected;
    private String responsableSelected;
    private String equipoSelected;
    private String tipoDeExpedienteSelected;
    private String sexoSelected;
    private String tipoDeTramiteSelected;

    private List<Expediente> filteredExpedientes;
    private List<Agenda> filteredAgendasParaHoy;
    private List<Agenda> filteredAgendasAnteriores;
    private List<Agenda> filteredAgendasFuturas;

    private List<Agenda> filteredTurnosAnteriores;
    private List<Agenda> filteredTurnosFuturos;


    private List<Comunicacion> filteredComunicacionesPorNroDeOrden;

    private Date dateSelected;

    private static final String ADMINISTRATIVO = "administrativo";
    private static final String JUDICIAL = "judicial";
    private static final String SIN_CARPETA = "sin carpeta";
    private static final String DDHH = "DDHH";
    private static final String LABORAL = "LABORAL";
    private static final String JURISDICCION_VOLUNTARIA = "JURISDICCIÓN VOLUNTARIA";
    private static final String OTROS = "OTROS";
    private static final String CONTENCIOSO_ADMINISTRATIVO = "CONTENCIOSO ADMINISTRATIVO";
    private static final String JUSTICIA_PROVINCIAL = "JUSTICIA PROVINCIAL";


    public Date getDateSelected() {
        return dateSelected;
    }

    public List<Agenda> getFilteredTurnosAnteriores() {
        return filteredTurnosAnteriores;
    }

    public void setFilteredTurnosAnteriores(List<Agenda> filteredTurnosAnteriores) {
        this.filteredTurnosAnteriores = filteredTurnosAnteriores;
    }

    public List<Agenda> getFilteredTurnosFuturos() {
        return filteredTurnosFuturos;
    }

    public void setFilteredTurnosFuturos(List<Agenda> filteredTurnosFuturos) {
        this.filteredTurnosFuturos = filteredTurnosFuturos;
    }

    public void setDateSelected(Date dateSelected) {
        this.dateSelected = dateSelected;
    }

    public ExpedienteController() {
    }

    public Expediente getSelected() {
        return selected;
    }

    public Expediente getSelectedParaHonorarios() {
        return selectedParaHonorarios;
    }

    public Expediente getSelectedDesdeWithSession() {
        return selectedDesdeWithSession;
    }

    public void setSelectedDesdeWithSession(Expediente selectedDesdeWithSession) {
        this.selectedDesdeWithSession = selectedDesdeWithSession;
    }

    public void setSelectedParaHonorarios(Expediente selectedParaHonorarios) {
        this.selectedParaHonorarios = selectedParaHonorarios;
    }

    public List<Expediente> getFilteredExpedientes() {
        return filteredExpedientes;
    }

    public String getEstadoDelTramiteSelected() {
        return estadoDelTramiteSelected;
    }

    public void setEstadoDelTramiteSelected(String estadoDelTramiteSelected) {
        this.estadoDelTramiteSelected = estadoDelTramiteSelected;
    }

    public void setFilteredExpedientes(List<Expediente> filteredExpedientes) {
        this.filteredExpedientes = filteredExpedientes;
    }

    public List<Agenda> getFilteredAgendasParaHoy() {
        return filteredAgendasParaHoy;
    }

    public void setFilteredAgendasParaHoy(List<Agenda> filteredAgendasParaHoy) {
        this.filteredAgendasParaHoy = filteredAgendasParaHoy;
    }

    public List<Agenda> getFilteredAgendasAnteriores() {
            return filteredAgendasAnteriores;
    }

    public void setFilteredAgendasAnteriores(List<Agenda> filteredAgendasAnteriores) {
        this.filteredAgendasAnteriores = filteredAgendasAnteriores;
    }

    public List<Agenda> getFilteredAgendasFuturas() {
        return filteredAgendasFuturas;
    }

    public void setFilteredAgendasFuturas(List<Agenda> filteredAgendasFuturas) {
        this.filteredAgendasFuturas = filteredAgendasFuturas;
    }

    public List<Comunicacion> getFilteredComunicacionesPorNroDeOrden() {
        return filteredComunicacionesPorNroDeOrden;
    }

    public void setFilteredComunicacionesPorNroDeOrden(List<Comunicacion> filteredComunicacionesPorNroDeOrden) {
        this.filteredComunicacionesPorNroDeOrden = filteredComunicacionesPorNroDeOrden;
    }

    public void setSelected(Expediente selected) {
        this.selected = selected;

        // cada vez que se selecciona un expediente, vaciamos el reporte
        FacesContext context = FacesContext.getCurrentInstance();
        SituacionPrevisionalController situacionPrevisionalControllerBean = context.getApplication().evaluateExpressionGet(context, "#{situacionPrevisionalController}", SituacionPrevisionalController.class);
        situacionPrevisionalControllerBean.setTotalTiempoConAportes("");

    }

    public void handleDateSelect(Date selected) {
        this.dateSelected = selected;
    }

    protected void setEmbeddableKeys() {
    }

    protected void initializeEmbeddableKey() {
    }

    private ExpedienteFacade getFacade() {
        return ejbFacade;
    }

    public Expediente getSelectedParaVerExp() {
        return selectedParaVerExp;
    }

    public void setSelectedParaVerExp(Expediente selectedParaVerExp) {
        this.selectedParaVerExp = selectedParaVerExp;
    }

    public String getFechaDeCumpleSelected() {
        return fechaDeCumpleSelected;
    }

    public void setFechaDeCumpleSelected(String fechaDeCumpleSelected) {
        this.fechaDeCumpleSelected = fechaDeCumpleSelected;
    }

    public String getResponsableSelected() {
        return responsableSelected;
    }

    public void setResponsableSelected(String responsable) {
        this.responsableSelected = responsable;
    }

    public String getEquipoSelected() {
        return equipoSelected;
    }

    public void setEquipoSelected(String equipoSelected) {
        this.equipoSelected = equipoSelected;
    }

    public String getTipoDeExpedienteSelected() {
        return tipoDeExpedienteSelected;
    }

    public void setTipoDeExpedienteSelected(String tipoDeExpedienteSelected) {
        this.tipoDeExpedienteSelected = tipoDeExpedienteSelected;
    }

    public String getSexoSelected() {
        return sexoSelected;
    }

    public void setSexoSelected(String sexoSelected) {
        this.sexoSelected = sexoSelected;
    }

    public String getTipoDeTramiteSelected() {
        return tipoDeTramiteSelected;
    }

    public void setTipoDeTramiteSelected(String tipoDeTramiteSelected) {
        this.tipoDeTramiteSelected = tipoDeTramiteSelected;
    }

    public boolean isMostrarSoloActivos() {
        return mostrarSoloActivos;
    }

    public void setMostrarSoloActivos(boolean mostrarSoloActivos) {
        this.mostrarSoloActivos = mostrarSoloActivos;
    }

    public boolean isExpedienteSeleccionadoJudicialDdhhJusticiaProvincial() {
        return isExpedienteJudicialDdhhJusticiaProvincial(selected);
    }

    public boolean isExpedienteSeleccionadoDdhhJusticiaProvincial() {
        return isExpedienteDdhhJusticiaProvincial(selected);
    }

    public boolean isExpedienteParaVerSeleccionadoJudicialDdhhJusticiaProvincial() {
        return isExpedienteJudicialDdhhJusticiaProvincial(selectedParaVerExp);
    }

    public boolean isExpedienteSeleccionadoJusticiaProvincial() {
        return selected != null && equalsIgnoreCaseTrim(selected.getEquipo(), JUSTICIA_PROVINCIAL);
    }

    public boolean isExpedienteSeleccionadoJudicialJusticiaProvincial() {
        return isExpedienteJudicialJusticiaProvincial(selected);
    }

    public boolean isExpedienteSeleccionadoLaboralJusticiaProvincial() {
        return isExpedienteLaboralJusticiaProvincial(selected);
    }

    public boolean isExpedienteSeleccionadoJudicialLaboralJusticiaProvincial() {
        return isExpedienteJudicialLaboralJusticiaProvincial(selected);
    }

    public boolean isExpedienteSeleccionadoJurisdiccionVoluntaria() {
        return isExpedienteJurisdiccionVoluntaria(selected);
    }

    public boolean isExpedienteParaVerSeleccionadoJurisdiccionVoluntaria() {
        return isExpedienteJurisdiccionVoluntaria(selectedParaVerExp);
    }

    public boolean isExpedienteSeleccionadoOtrosJusticiaProvincial() {
        return isExpedienteOtrosJusticiaProvincial(selected);
    }

    public boolean isExpedienteParaVerSeleccionadoOtrosJusticiaProvincial() {
        return isExpedienteOtrosJusticiaProvincial(selectedParaVerExp);
    }

    public boolean isExpedienteSeleccionadoUsuarioSacConAbogados() {
        return isExpedienteJurisdiccionVoluntaria(selected)
                || isExpedienteOtrosJusticiaProvincial(selected)
                || isExpedienteContenciosoAdministrativo(selected);
    }

    public List<String> getTiposBeneficioPrevisional() {
        return PrevisionalFichaRules.tiposBeneficio(selected == null ? null : selected.getTipoDeBeneficio());
    }

    public void validarNumeroExpedientePrevisional(FacesContext context, UIComponent component, Object value) {
        String numero = value == null ? null : value.toString();
        String anterior = selected == null ? null : selected.getPrevisionalNumeroExpediente();
        if (!PrevisionalFichaRules.numeroExpedienteValido(numero, anterior)) {
            throw new ValidatorException(new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "El número de expediente debe tener el formato 000-00-00000000-0-000-00000.", null));
        }
    }

    public boolean isEquipoSeleccionadoPrevisionalAdministrativo() {
        return selected != null && equalsIgnoreCaseTrim(selected.getEquipo(), "PREVISIONAL ADMINISTRATIVO");
    }

    public boolean isExpedienteSeleccionadoPrevisionalAdministrativo() {
        boolean esPrevisional = isEquipoSeleccionadoPrevisionalAdministrativo()
                && equalsIgnoreCaseTrim(selected.getTipoDeExpediente(), ADMINISTRATIVO);
        FacesContext context = FacesContext.getCurrentInstance();
        if (context == null || PhaseId.RENDER_RESPONSE.equals(context.getCurrentPhaseId())) {
            return esPrevisional;
        }

        // Procesar los campos visibles al enviar el formulario, incluso si cambia el tipo o el equipo.
        return (Boolean) context.getAttributes().computeIfAbsent(
                ExpedienteController.class.getName() + ".editorPrevisional", key -> esPrevisional);
    }

    public boolean isExpedienteSeleccionadoContenciosoAdministrativo() {
        return isExpedienteContenciosoAdministrativo(selected);
    }

    private boolean isExpedienteContenciosoAdministrativo(Expediente expediente) {
        return expediente != null
                && equalsIgnoreCaseTrim(expediente.getEquipo(), JUSTICIA_PROVINCIAL)
                && equalsIgnoreCaseTrim(expediente.getJpTipo(), CONTENCIOSO_ADMINISTRATIVO);
    }

    private boolean isExpedienteOtrosJusticiaProvincial(Expediente expediente) {
        return expediente != null
                && equalsIgnoreCaseTrim(expediente.getEquipo(), JUSTICIA_PROVINCIAL)
                && equalsIgnoreCaseTrim(expediente.getJpTipo(), OTROS);
    }

    private boolean isExpedienteJurisdiccionVoluntaria(Expediente expediente) {
        return expediente != null
                && equalsIgnoreCaseTrim(expediente.getEquipo(), JUSTICIA_PROVINCIAL)
                && equalsIgnoreCaseTrim(expediente.getJpTipo(), JURISDICCION_VOLUNTARIA);
    }

    public boolean isExpedienteParaVerSeleccionadoLaboralJusticiaProvincial() {
        return isExpedienteLaboralJusticiaProvincial(selectedParaVerExp);
    }

    public boolean isExpedienteParaVerSeleccionadoJudicialLaboralJusticiaProvincial() {
        return isExpedienteJudicialLaboralJusticiaProvincial(selectedParaVerExp);
    }

    private boolean isExpedienteJudicialJusticiaProvincial(Expediente expediente) {
        if (expediente == null) {
            return false;
        }

        return equalsIgnoreCaseTrim(expediente.getTipoDeExpediente(), JUDICIAL)
                && equalsIgnoreCaseTrim(expediente.getEquipo(), JUSTICIA_PROVINCIAL);
    }

    private boolean isExpedienteJudicialDdhhJusticiaProvincial(Expediente expediente) {
        return isExpedienteDdhhJusticiaProvincial(expediente)
                && equalsIgnoreCaseTrim(expediente.getTipoDeExpediente(), JUDICIAL);
    }

    private boolean isExpedienteDdhhJusticiaProvincial(Expediente expediente) {
        if (expediente == null) {
            return false;
        }

        return equalsIgnoreCaseTrim(expediente.getJpTipo(), DDHH)
                && (equalsIgnoreCaseTrim(expediente.getEquipo(), JUSTICIA_PROVINCIAL)
                || expediente.getEquipo() == null || expediente.getEquipo().trim().isEmpty());
    }

    private boolean isExpedienteLaboralJusticiaProvincial(Expediente expediente) {
        if (expediente == null) {
            return false;
        }

        return equalsIgnoreCaseTrim(expediente.getJpTipo(), LABORAL)
                && (equalsIgnoreCaseTrim(expediente.getEquipo(), JUSTICIA_PROVINCIAL)
                || expediente.getEquipo() == null || expediente.getEquipo().trim().isEmpty());
    }

    private boolean isExpedienteJudicialLaboralJusticiaProvincial(Expediente expediente) {
        return isExpedienteLaboralJusticiaProvincial(expediente)
                && equalsIgnoreCaseTrim(expediente.getTipoDeExpediente(), JUDICIAL);
    }

    private void limpiarUsuarioSacSiNoCorresponde() {
        if (selected != null && !isExpedienteJudicialJusticiaProvincial(selected)) {
            selected.setUsuarioSac(null);
        }
    }

    private void normalizarJurisdiccionVoluntaria() {
        if (selected != null && Boolean.FALSE.equals(selected.getJurisdiccionVoluntariaOtro())) {
            selected.setJurisdiccionVoluntariaOtroDetalle(null);
        }
    }

    private boolean equalsIgnoreCaseTrim(String value, String expected) {
        return value != null && expected != null && value.trim().equalsIgnoreCase(expected);
    }

    public Expediente prepareCreateExpAdministrativo() {
        selected = new Expediente();
        selected.setTipoDeExpediente(ADMINISTRATIVO);
        Date date = new Date();
        selected.setFechaDeAtencion(date);
        //ingresarOrdenAutoincremental();
        //ingresarOrdenAutoincrementalSaltandoExpedientesSinCarpeta();

        selected.setTablaDeHonorariosYGastos("fecha | concepto | debe | haber | saldo |");

        selected.setOrden(buscarMayorIdAdmOrJudicial());
        selected.setActivo("Si");
        selected.setFisico("NO");
        initializeEmbeddableKey();
        return selected;
    }

    public Expediente prepareCreateExpJudicial() {
        selected = new Expediente();
        selected.setTipoDeExpediente(JUDICIAL);
        Date date = new Date();
        selected.setFechaDeAtencion(date);
        selected.setOrden(buscarMayorIdAdmOrJudicial());

        selected.setTablaDeHonorariosYGastos("fecha | concepto | debe | haber | saldo |");

        selected.setActivo("Si");
        selected.setFisico("NO");
        initializeEmbeddableKey();
        return selected;
    }

    public Expediente prepareCreateExpSinCarpeta() {
        selected = new Expediente();
        selected.setTipoDeExpediente(SIN_CARPETA);
        Date date = new Date();
        selected.setFechaDeAtencion(date);
        selected.setOrden(null);
        selected.setTablaDeHonorariosYGastos("fecha | concepto | debe | haber | saldo |");
        selected.setFisico("NO");

        initializeEmbeddableKey();
        return selected;
    }

    public Expediente prepareCreate() {
        selected = new Expediente();
        initializeEmbeddableKey();
        return selected;
    }

    //no se usaría más fué el 1er approach
    public Expediente prepareViewParaExpedientePorNombreYApellido(Agenda agendaAnterior) {
        selectedParaVerExp = new Expediente();

        FacesContext context = FacesContext.getCurrentInstance();
        ExpedienteController expedienteControllerBean = context.getApplication().evaluateExpressionGet(context, "#{expedienteController}", ExpedienteController.class);

        for (Expediente expediente : expedienteControllerBean.getItems()) {

            if (expediente.getApellido() != null && expediente.getNombre() != null) {

                if (expediente.getApellido().equals(agendaAnterior.getApellido()) && expediente.getNombre().equals(agendaAnterior.getNombre())) {

                    selectedParaVerExp = expediente;
                    return selectedParaVerExp;

                }
            }
        }
        initializeEmbeddableKey();
        return selectedParaVerExp;
    }

    public Expediente prepareViewParaExpediente(Agenda agenda) {

        try {
            if (agenda == null) {
                return selectedParaVerExp;
            } else {
                FacesContext context = FacesContext.getCurrentInstance();
                ExpedienteController expedienteControllerBean = context.getApplication().evaluateExpressionGet(context, "#{expedienteController}", ExpedienteController.class);
                selectedParaVerExp = new Expediente();

                if (agenda.getOrden() != null && agenda.getOrden() != 0) {
                    for (Expediente expediente : expedienteControllerBean.getItems()) {

                        if (expediente.getOrden() != null) {
                            if (Integer.compare(expediente.getOrden(), agenda.getOrden()) == 0) {
                                selectedParaVerExp = expediente;
                            }
                        }
                    }
                } else {
                    if ((agenda.getApellido() != null && agenda.getNombre() != null)
                            && (agenda.getOrden() == null || agenda.getOrden() == 0)) {

                        expedienteControllerBean.getItems().stream().filter(expediente -> (expediente.getApellido() != null && expediente.getNombre() != null)).filter(expediente -> (expediente.getApellido().equals(agenda.getApellido()) && expediente.getNombre().equals(agenda.getNombre()))).forEachOrdered(expediente -> {
                            selectedParaVerExp = expediente;
                        });
                    }

                }
                initializeEmbeddableKey();
                return selectedParaVerExp;

            }
        } catch (ELException e) {
            System.out.println("error en el metodo prepareViewParaExpediente en expedienteController: " + e.getMessage());
        }
        return null;
    }

    /*
        este metodo va a devolver
        administrativo
        judicial
        sin carpeta
            para poder luego hacer un view dependiendo del tipo de Exp
     */
    public String buscarTipoDeExpediente(Agenda agenda) {

        if (agenda == null) {
            // esto lo hago por que la 1ra vez q se renderiza la pagina agendas y turnos , no hay un obj. "agenda" de agendas seleccionado
            return "AgendaSinExpAsociado";
        } else {
            FacesContext context = FacesContext.getCurrentInstance();
            ExpedienteController expedienteControllerBean = context.getApplication().evaluateExpressionGet(context, "#{expedienteController}", ExpedienteController.class);
            String tipoDeExp = "AgendaSinExpAsociado";

            if (agenda.getOrden() != null && agenda.getOrden() != 0) {

                for (Expediente expediente : expedienteControllerBean.getItems()) {

                    if (expediente.getOrden() != null) {
                        if (Integer.compare(expediente.getOrden(), agenda.getOrden()) == 0) {

                            tipoDeExp = expediente.getTipoDeExpediente();
                        }

                    }
                }

            } else {
                if ((agenda.getApellido() != null && agenda.getNombre() != null)
                        && (agenda.getOrden() == null || agenda.getOrden() == 0)) {

                    for (Expediente expediente : expedienteControllerBean.getItems()) {
                        if (expediente.getApellido() != null && expediente.getNombre() != null) {
                            if (expediente.getApellido().equals(agenda.getApellido()) && expediente.getNombre().equals(agenda.getNombre())) {

                                tipoDeExp = expediente.getTipoDeExpediente();
                            }

                        }
                    }
                }
                return tipoDeExp;
            }

            initializeEmbeddableKey();
            return tipoDeExp;
        }
    }

    public void create() {

        limpiarUsuarioSacSiNoCorresponde();
        normalizarJurisdiccionVoluntaria();
        ingresarEdad();

        ingresarDni();

        if(selected.getFechaDeNacimiento() != null){
            crearAgendaSaludoPorCumpleaños(selected.getFechaDeNacimiento(), selected.getOrden(), selected.getNombre(), selected.getApellido());
        }

        String successMessage = "Expediente del tipo: ".concat(selected.getTipoDeExpediente().toUpperCase()).concat(" creado exitosamente");

        if (selected.getTipoDeExpediente() == null ? SIN_CARPETA != null : !selected.getTipoDeExpediente().equals(SIN_CARPETA)) {
            successMessage = "Expediente del tipo: ".concat(selected.getTipoDeExpediente().toUpperCase()).concat(" creado exitosamente").concat(" con el nro de Orden: ") + selected.getOrden();
        }

        persist(PersistAction.CREATE, successMessage);
        if (!JsfUtil.isValidationFailed()) {
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public void ingresarEdad() {
        if (selected.getFechaDeNacimiento() != null) {
            Date fechaAntigua = selected.getFechaDeNacimiento();
            LocalDate fechaNueva = fechaAntigua.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDate start = fechaNueva;
            LocalDate end = LocalDate.now(); // use for age-calculation: LocalDate.now()
            long years = ChronoUnit.YEARS.between(start, end);
            selected.setEdad(Math.toIntExact(years));

        } else {
            //TODO: review this code to drop off a notificacion We need to give an avise that date is not been setted!
            selected.setEdad(0);
        }
    }

    public void ingresarDni() {

        String dni = extractDniFromCuit(selected.getCuit());
        selected.setDni(dni);
    }

    private String extractDniFromCuit(String cuit) {
        String cleanCuit = normalizeCuitDigits(cuit);

        if (cleanCuit == null) {
            return null;
        }

        if (cleanCuit.length() == 11) {
            return cleanCuit.substring(2, 10);
        }

        if (cleanCuit.length() == 8) {
            return cleanCuit;
        }

        return null;
    }

    private String normalizeCuitDigits(String cuit) {
        if (cuit == null || cuit.trim().isEmpty()) {
            return null;
        }

        String cleanCuit = cuit.replaceAll("\\D", "");

        if (cleanCuit.isEmpty() || "0".equals(cleanCuit)) {
            return null;
        }

        return cleanCuit;
    }
    public void ingresarOrdenAutoincremental() {

        selected.setOrden(autoIncrementarOrden());
    }

    public void update() {

        //Calendar fecha = new GregorianCalendar();
        //int añoActual = fecha.get(Calendar.YEAR);
        //  int añoDeNacimiento = selected.getFechaDeNacimiento().getYear();
        //    añoDeNacimiento = añoDeNacimiento + 1900;
        //      int edad = 0;
        //        edad = añoActual - añoDeNacimiento;
        //selected.setEdad(edad);
        Date fechaAntigua = new Date();

        if (selected.getFechaDeNacimiento() != null) {
            fechaAntigua = selected.getFechaDeNacimiento();
        }

        LocalDate fechaNueva = fechaAntigua.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate start = fechaNueva;
        LocalDate end = LocalDate.now(); // use for age-calculation: LocalDate.now()
        long years = ChronoUnit.YEARS.between(start, end);
        selected.setEdad(Math.toIntExact(years));

        selected.setDni(extractDniFromCuit(selected.getCuit()));

        limpiarUsuarioSacSiNoCorresponde();
        normalizarJurisdiccionVoluntaria();

        String successMessage = "Expediente actualizado exitosamente";

        if (selected.getTipoDeExpediente() != null) {
            successMessage = "Expediente ".concat(selected.getTipoDeExpediente().toUpperCase()).concat(" actualizado exitosamente.");
        }

        persist(PersistAction.UPDATE, successMessage);
        items = null;    // Invalidate list of items to trigger re-query.

    }

    public void updateConCambioParaAdministrativo() {
        Integer previousOrder = selected.getOrden();
        String previousType = selected.getTipoDeExpediente();

        Date fechaAntigua = new Date();

        if (selected.getFechaDeNacimiento() != null) {
            fechaAntigua = selected.getFechaDeNacimiento();
        }

        LocalDate fechaNueva = fechaAntigua.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate start = fechaNueva;
        LocalDate end = LocalDate.now(); // use for age-calculation: LocalDate.now()
        long years = ChronoUnit.YEARS.between(start, end);
        selected.setEdad(Math.toIntExact(years));

        selected.setDni(extractDniFromCuit(selected.getCuit()));

        int mayorOrden = buscarMayorIdAdmOrJudicial();

        selected.setOrden(mayorOrden);
        selected.setTipoDeExpediente(ADMINISTRATIVO);

        try {
            String cleanCuit = normalizeCuitDigits(selected.getCuit());
            long cuit = cleanCuit == null ? 0L : Long.parseLong(cleanCuit);
            selected = getFacade().convertirConDocumentos(selected, cuit);
            invalidateExpedienteCaches();
            JsfUtil.addSuccessMessage("Expediente transformado correctamente.");
        } catch (RuntimeException ex) {
            selected.setOrden(previousOrder);
            selected.setTipoDeExpediente(previousType);
            com.estudioAlvarezVersion2.jpa.DatabaseErrors.log("expediente.convert", ex);
            FacesContext.getCurrentInstance().validationFailed();
            JsfUtil.addErrorMessage("No se pudo transformar el expediente. No se confirmaron los cambios.");
        }
    }

    public void updateConCambioParaJudicial() {
        Integer previousOrder = selected.getOrden();
        String previousType = selected.getTipoDeExpediente();

        Date fechaAntigua = new Date();

        if (selected.getFechaDeNacimiento() != null) {
            fechaAntigua = selected.getFechaDeNacimiento();
        }

        LocalDate fechaNueva = fechaAntigua.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate start = fechaNueva;
        LocalDate end = LocalDate.now(); // use for age-calculation: LocalDate.now()
        long years = ChronoUnit.YEARS.between(start, end);
        selected.setEdad(Math.toIntExact(years));

        selected.setDni(extractDniFromCuit(selected.getCuit()));

        int mayorOrden = buscarMayorIdAdmOrJudicial();

        selected.setOrden(mayorOrden);
        selected.setTipoDeExpediente(JUDICIAL);

        try {
            String cleanCuit = normalizeCuitDigits(selected.getCuit());
            long cuit = cleanCuit == null ? 0L : Long.parseLong(cleanCuit);
            selected = getFacade().convertirConDocumentos(selected, cuit);
            invalidateExpedienteCaches();
            JsfUtil.addSuccessMessage("Expediente transformado correctamente.");
        } catch (RuntimeException ex) {
            selected.setOrden(previousOrder);
            selected.setTipoDeExpediente(previousType);
            com.estudioAlvarezVersion2.jpa.DatabaseErrors.log("expediente.convert", ex);
            FacesContext.getCurrentInstance().validationFailed();
            JsfUtil.addErrorMessage("No se pudo transformar el expediente. No se confirmaron los cambios.");
        }
    }

    public int buscarMayorIdAdmOrJudicial() {

         Integer maxOrden = em.createQuery("SELECT MAX(e.orden) FROM Expediente e", Integer.class)
            .getSingleResult();

        // Si no hay expedientes en la base de datos, el máximo valor será null
        // En ese caso, asignar el valor 1 para el primer expediente
        if (maxOrden == null) {
            return 0;
        }

        // Agregar 1 al máximo valor para generar un nuevo valor único
        return maxOrden + 1;

    }

    public void update2() {
        persist(PersistAction.UPDATE, ResourceBundle.getBundle("/Bundle").getString("ExpedienteUpdated"));
    }

    public void destroy() {

        HttpSession session = SessionUtils.getSession();

        if(selected.getOrden() != null) System.out.println("nro de orden: "+selected.getOrden()+"borrado por: "+ session.getAttribute("username"));

        persist(PersistAction.DELETE, ResourceBundle.getBundle("/Bundle").getString("ExpedienteDeleted"));
        if (!JsfUtil.isValidationFailed()) {
            selected = null; // Remove selection
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

   public List<Expediente> getItems() {
        if (mostrarSoloActivos) {
            if (activeItems == null) {
                activeItems = getFacade().findActiveExpedientes();
            }
            return activeItems;
        } else {
            if (items == null) {
                items = getFacade().findAll();
            }
            return items;
        }
    }

    private void persist(PersistAction persistAction, String successMessage) {
        if (selected != null) {
            setEmbeddableKeys();
            try {
                if (persistAction != PersistAction.DELETE) {
                    selected = getFacade().editAndRefresh(selected);
                } else {
                    getFacade().remove(selected);
                }
                invalidateExpedienteCaches();
                JsfUtil.addSuccessMessage(successMessage);
            } catch (EJBException ex) {
                if (isOptimisticLockException(ex)) {
                    handleConcurrentExpedienteUpdate();
                    return;
                }
                String msg = "";
                Throwable cause = ex.getCause();
                if (cause != null) {
                    msg = cause.getLocalizedMessage();
                }
                if (msg.length() > 0) {
                    JsfUtil.addErrorMessage(msg);
                } else {
                    JsfUtil.addErrorMessage(ex, ResourceBundle.getBundle("/Bundle").getString("PersistenceErrorOccured"));
                }
            } catch (Exception ex) {
                if (isOptimisticLockException(ex)) {
                    handleConcurrentExpedienteUpdate();
                    return;
                }
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, null, ex);
                JsfUtil.addErrorMessage(ex, ResourceBundle.getBundle("/Bundle").getString("PersistenceErrorOccured"));
            }
        }
    }

    private boolean isOptimisticLockException(Throwable ex) {
        Throwable cause = ex;

        while (cause != null) {
            if (cause instanceof OptimisticLockException) {
                return true;
            }
            cause = cause.getCause();
        }

        return false;
    }

    private void handleConcurrentExpedienteUpdate() {
        Integer idExpediente = selected != null ? selected.getIdExpediente() : null;

        if (idExpediente != null) {
            selected = getFacade().find(idExpediente);
        }

        invalidateExpedienteCaches();
        JsfUtil.addErrorMessage("No se guardaron los cambios porque este expediente fue modificado por otro usuario. Se volvió a cargar la última versión; revise los datos y vuelva a guardar si corresponde.");
    }

    private void invalidateExpedienteCaches() {
        items = null;
        activeItems = null;
        filteredExpedientes = null;
    }

    public Expediente getExpediente(java.lang.Integer id) {
        return getFacade().find(id);
    }

    public Expediente getExpedienteByNroDeOrden(Integer orden) {
        return com.estudioAlvarezVersion2.jsf.util.RequestCache.get(
                java.util.Arrays.asList("ExpedienteController.java.getExpedienteByNroDeOrden", orden),
                () -> getExpedienteByNroDeOrdenUncached(orden));
    }

    private Expediente getExpedienteByNroDeOrdenUncached(Integer orden) {
        return getFacade().findByOrden(orden);
    }

    public Expediente getExpedienteByOrden(java.lang.Integer orden) {
         List<Expediente> listExpedientes = getItemsAvailableSelectMany();

        for(int i = 0; i< listExpedientes.size(); i++){
            if(listExpedientes.get(i).getOrden() != null){
                if(listExpedientes.get(i).getOrden().equals(orden)) return listExpedientes.get(i);
            }
         }
         return null;
    }

    public List<Expediente> getItemsAvailableSelectMany() {
        return com.estudioAlvarezVersion2.jsf.util.RequestCache.get(
                java.util.Arrays.asList("ExpedienteController.java.getItemsAvailableSelectMany"),
                () -> getItemsAvailableSelectManyUncached());
    }

    private List<Expediente> getItemsAvailableSelectManyUncached() {
        return getFacade().findAll();
    }

    public List<Expediente> getItemsAvailableSelectOne() {
        return com.estudioAlvarezVersion2.jsf.util.RequestCache.get(
                java.util.Arrays.asList("ExpedienteController.java.getItemsAvailableSelectOne"),
                () -> getItemsAvailableSelectOneUncached());
    }

    private List<Expediente> getItemsAvailableSelectOneUncached() {
        return getFacade().findAll();
    }

    public List<Expediente> getItemsAvailableSelectOneOnlyJudiciales() {
        return com.estudioAlvarezVersion2.jsf.util.RequestCache.get(
                java.util.Arrays.asList("ExpedienteController.java.getItemsAvailableSelectOneOnlyJudiciales"),
                () -> getItemsAvailableSelectOneOnlyJudicialesUncached());
    }

    private List<Expediente> getItemsAvailableSelectOneOnlyJudicialesUncached() {
        List<Expediente> expedientes = getFacade().findAll();
        List<Expediente> expedientesJudiciales = new ArrayList<>();

        for (Expediente expediente : expedientes) {
            if ("judicial".equalsIgnoreCase(expediente.getTipoDeExpediente())) {
                expedientesJudiciales.add(expediente);
            }
        }

        return expedientesJudiciales;
    }

    private void crearNuevaComunicacion(String comunicacion, Integer orden, String responsable){

        // Obtén la fecha actual
        LocalDate fechaActual = LocalDate.now();

        // Convierte LocalDate a Date
        Date fechaActualDate = Date.from(fechaActual.atStartOfDay(ZoneId.systemDefault()).toInstant());


        FacesContext context = FacesContext.getCurrentInstance();
        ComunicacionController comunicacionControllerBean = context.getApplication().evaluateExpressionGet(context, "#{comunicacionController}", ComunicacionController.class);
        comunicacionControllerBean.prepareCreateComunicacion(orden);

        comunicacionControllerBean.createComunicacion(fechaActualDate, comunicacion, responsable, orden);


    }


 private void crearAgendaSaludoPorCumpleaños(Date fechaDeNacimientoDelExp, Integer orden, String nombre, String apellido) {
        // Convertir Date a LocalDate
        LocalDate fechaNacimiento = fechaDeNacimientoDelExp.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

        // Obtener la fecha actual
        LocalDate fechaActual = LocalDate.now();

        // Calcular el próximo cumpleaños
        LocalDate proximoCumpleaños = fechaNacimiento.withYear(fechaActual.getYear());
        if (proximoCumpleaños.isBefore(fechaActual) || proximoCumpleaños.isEqual(fechaActual)) {
            proximoCumpleaños = proximoCumpleaños.plusYears(1);
        }

        // Convertir el próximo cumpleaños a Date
        Date fechaProximoCumpleaños = Date.from(proximoCumpleaños.atStartOfDay(ZoneId.systemDefault()).toInstant());
        String porSerFeriado = " ";
        if (validateHolidays(fechaProximoCumpleaños)) {
            fechaProximoCumpleaños = getNextBusinessDay(fechaProximoCumpleaños);
            porSerFeriado = porSerFeriado.concat( "( fue feriado ) ");
        }
        // Crear la agenda
        FacesContext context = FacesContext.getCurrentInstance();
        AgendaController agendaControllerBean = context.getApplication().evaluateExpressionGet(context, "#{agendaController}", AgendaController.class);
        agendaControllerBean.prepareCreate();
        agendaControllerBean.getSelected().setFecha(fechaProximoCumpleaños);
        agendaControllerBean.getSelected().setDescripcion("Saludar por fecha de Cumpleaños".concat(porSerFeriado));
        agendaControllerBean.getSelected().setOrden(orden);
        agendaControllerBean.getSelected().setNombre(nombre);
        agendaControllerBean.getSelected().setApellido(apellido);

        agendaControllerBean.getSelected().setResponsable("Natali D Agostino");

        agendaControllerBean.create(nombre, apellido, orden);
    }

 private void crearAgendaVerConsulta(Integer orden, String nombre, String apellido, String responsable) {

                                HttpSession session = (HttpSession) FacesContext.getCurrentInstance()
                                .getExternalContext().getSession(false);

                        // Recuperar el valor de la sesión
                        String dateTodayStr = (String) session.getAttribute("dateToday");

                        Date dateToday = null;
                            if (dateTodayStr != null) {
                                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                                LocalDate localDate = LocalDate.parse(dateTodayStr, formatter); // Convierte el String a LocalDate

                                // Convertir LocalDate a Date
                                dateToday = Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
                            } else {
                                throw new RuntimeException("El atributo 'dateToday' no está disponible en la sesión.");
                            }

                        Date fechaDeCreacion = dateToday; // Fecha de creación obtenida de la sesión
                        Date fechaProximoDiaHabil = getNextBusinessDay(fechaDeCreacion);

        // Crear la agenda
        FacesContext context = FacesContext.getCurrentInstance();
        AgendaController agendaControllerBean = context.getApplication().evaluateExpressionGet(context, "#{agendaController}", AgendaController.class);
        agendaControllerBean.prepareCreate();
        agendaControllerBean.getSelected().setFecha(fechaProximoDiaHabil);
        agendaControllerBean.getSelected().setDescripcion("Ver Nueva Consulta");
        agendaControllerBean.getSelected().setOrden(orden);
        agendaControllerBean.getSelected().setNombre(nombre);
        agendaControllerBean.getSelected().setApellido(apellido);

        agendaControllerBean.getSelected().setResponsable(responsable);

        agendaControllerBean.create(nombre, apellido, orden);
    }

 private void crearAgendaControlarSiDimosResp(Integer orden, String nombre, String apellido, String equipo) {

                                HttpSession session = (HttpSession) FacesContext.getCurrentInstance()
                                .getExternalContext().getSession(false);

                        // Recuperar el valor de la sesión
                        String dateTodayStr = (String) session.getAttribute("dateToday");

                        Date dateToday = null;
                            if (dateTodayStr != null) {
                                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                                LocalDate localDate = LocalDate.parse(dateTodayStr, formatter); // Convierte el String a LocalDate

                                // Convertir LocalDate a Date
                                dateToday = Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
                            } else {
                                throw new RuntimeException("El atributo 'dateToday' no está disponible en la sesión.");
                            }

                        Date fechaDeCreacion = dateToday; // Fecha de creación obtenida de la sesión

                        Calendar cal = Calendar.getInstance();
                        cal.setTime(fechaDeCreacion);
                        cal.add(Calendar.DATE, +14);
                        Date fechaCatorseDiasMas = cal.getTime();

                        Date fechaProximoDiaHabil = getNextBusinessDay(fechaCatorseDiasMas);



                        String responsableParaAgendar = "";

                        if(equipo.equalsIgnoreCase("JUSTICIA FEDERAL")) responsableParaAgendar = "Paola Maldonado";

                        if(equipo.equalsIgnoreCase("PREVISIONAL ADMINISTRATIVO")) responsableParaAgendar = "Paula Alvarez";

                        if(equipo.equalsIgnoreCase("JUSTICIA PROVINCIAL")) responsableParaAgendar = "Ayelen Brizzio";

        // Crear la agenda
        FacesContext context = FacesContext.getCurrentInstance();
        AgendaController agendaControllerBean = context.getApplication().evaluateExpressionGet(context, "#{agendaController}", AgendaController.class);
        agendaControllerBean.prepareCreate();
        agendaControllerBean.getSelected().setFecha(fechaProximoDiaHabil);
        agendaControllerBean.getSelected().setDescripcion("Controlar si dimos respuesta a esta nueva consulta");
        agendaControllerBean.getSelected().setOrden(orden);
        agendaControllerBean.getSelected().setNombre(nombre);
        agendaControllerBean.getSelected().setApellido(apellido);
        agendaControllerBean.getSelected().setResponsable(responsableParaAgendar);

        agendaControllerBean.create(nombre, apellido, orden);
    }


 private Date getNextBusinessDay(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);

        do {
            calendar.add(Calendar.DAY_OF_MONTH, 1); // Avanzar un día
        } while (validateHolidays(calendar.getTime()) || isWeekend(calendar.getTime())); // Verificar si es fin de semana o feriado

        return calendar.getTime();
    }

 private Boolean validateHolidays(Date date) {
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy"); // Formato correcto
    String dateString = sdf.format(date); // Convertir la fecha a String en el formato deseado

    // Obtener el controlador de FechasRestringidas
    FacesContext context = FacesContext.getCurrentInstance();
    FechasRestringidasController fechasRestringidasController = context.getApplication()
        .evaluateExpressionGet(context, "#{fechasRestringidasController}", FechasRestringidasController.class);

    Boolean result = false;

    for (FechasRestringidas item : fechasRestringidasController.getItems()) {
        // Formatear cada fecha de item a String en el mismo formato y compararlas
        String itemDateString = sdf.format(item.getFecha()); // Convertir la fecha del item a String
        if (itemDateString.equals(dateString)) {
            result = true;
            break; // No es necesario seguir buscando si ya encontramos una coincidencia
        }
    }

    return result;
}

 private boolean isWeekend(Date date) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
            return dayOfWeek == Calendar.SATURDAY || dayOfWeek == Calendar.SUNDAY;
        }

    @FacesConverter(forClass = Expediente.class)
    public static class ExpedienteControllerConverter implements Converter {

        @Override
        public Object getAsObject(FacesContext facesContext, UIComponent component, String value) {
            if (value == null || value.length() == 0) {
                return null;
            }
            ExpedienteController controller = (ExpedienteController) facesContext.getApplication().getELResolver().
                    getValue(facesContext.getELContext(), null, "expedienteController");
            return controller.getExpediente(getKey(value));
        }

        java.lang.Integer getKey(String value) {
            java.lang.Integer key;
            key = Integer.valueOf(value);
            return key;
        }

        String getStringKey(java.lang.Integer value) {
            StringBuilder sb = new StringBuilder();
            sb.append(value);
            return sb.toString();
        }

        @Override
        public String getAsString(FacesContext facesContext, UIComponent component, Object object) {
            if (object == null) {
                return null;
            }
            if (object instanceof Expediente) {
                Expediente o = (Expediente) object;
                return getStringKey(o.getIdExpediente());
            } else {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "object {0} is of type {1}; expected type: {2}", new Object[]{object, object.getClass().getName(), Expediente.class.getName()});
                return null;
            }
        }
    }

    public String getNombreYApellidoPorOrden(int orden) {

        String nombreYApellidoBuscado = null;

        for (Expediente i : items) {
            if (i.getOrden() == orden) {
                nombreYApellidoBuscado = i.getNombre() + i.getApellido();
            }
        }
        return nombreYApellidoBuscado;
    }

    public void handleDateSelect(SelectEvent event) {
        RequestContext.getCurrentInstance().execute("PF('expedientesTable').filter()");
    }

    public String getClaveCidi(int orden) {

        FacesContext context = FacesContext.getCurrentInstance();
        ExpedienteController expedientetrollerBean = context.getApplication().evaluateExpressionGet(context, "#{expedienteController}", ExpedienteController.class);

        String claveCidi = null;

        for (Expediente i : expedientetrollerBean.getItems()) {

            if (i.getOrden() == orden) {
                claveCidi = i.getClaveCidi();
                return claveCidi;
            } else {
                claveCidi = "no se encontro";
            }
        }
        return claveCidi;
    }

    public String getClaveFiscal(int orden) {
        String claveFiscal = null;

        for (Expediente buscado : items) {
            if (buscado.getOrden() == orden) {
                claveFiscal = buscado.getClaveFiscal();
            }
        }
        return claveFiscal;
    }

    public String getClaveDeSeguridadSocial(int orden) {
        String claveDeSeguridadSocial = null;

        for (Expediente buscado : items) {
            if (buscado.getOrden() == orden) {
                claveDeSeguridadSocial = buscado.getClaveSeguridadSocial();
            }
        }
        return claveDeSeguridadSocial;
    }

    public String verProximaAgenda(Integer orden) {

        FacesContext context = FacesContext.getCurrentInstance();
        AgendaController agendaControllerBean = context.getApplication().evaluateExpressionGet(context, "#{agendaController}", AgendaController.class);

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        String date = sdf.format(new Date());

        for (Agenda agenda : agendaControllerBean.getItems()) {
            if (orden != null) {
                if (agenda.getOrden() != null) {
                    if (Objects.equals(agenda.getOrden(), orden)) {
                        if (agenda.getFecha() != null) {
                            String date2 = sdf.format(agenda.getFecha());
                            if (date.equals(date2)) {
                                return agenda.toString();
                            }
                        }
                    }
                }
            }
        }

        return "no existen agendas para hoy";
    }

     public List verAgendasParaHoyPorNroDeOrden(Integer orden) {
      List<Agenda> agendasParaHoy = new ArrayList<Agenda>();

        FacesContext context = FacesContext.getCurrentInstance();
        AgendaController agendaControllerBean = context.getApplication().evaluateExpressionGet(context, "#{agendaController}", AgendaController.class);

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        String date = sdf.format(new Date());

        for (Agenda agenda : agendaControllerBean.getItems()) {
            if (orden != null) {
                if (agenda.getOrden() != null) {
                    if (Objects.equals(agenda.getOrden(), orden)) {
                        if (agenda.getFecha() != null) {
                            String date2 = sdf.format(agenda.getFecha());
                            if (date.equals(date2)) {
                                agendasParaHoy.add(agenda);
                            }
                        }
                    }
                }
            }
        }

        return agendasParaHoy;

     }

    public List verAgendasFuturasPorNroDeOrden(Integer orden) {

        List<Agenda> verAgendasFuturas = new ArrayList<Agenda>();

        FacesContext context = FacesContext.getCurrentInstance();
        AgendaController agendaControllerBean = context.getApplication().evaluateExpressionGet(context, "#{agendaController}", AgendaController.class);

        Date date = new Date();

        for (Agenda agenda : agendaControllerBean.getItemsByOrder(orden)) {
            if (orden != null) {
                if (agenda.getOrden() != null) {
                    if (Objects.equals(agenda.getOrden(), orden)) {
                        if (agenda.getFecha() != null) {
                            if (agenda.getFecha().after(date)) {
                                verAgendasFuturas.add(agenda);
                            }
                        }
                    }
                }
            }
        }

        //por que ahora lo hacemos por base de datos con order by
        //agendaControllerBean.ordenarListItems(verAgendasFuturas);

        return verAgendasFuturas;
    }

    public List verAgendasPasadasPorNroDeOrden(Integer orden) {

        List<Agenda> verAgendasPasadas = new ArrayList<Agenda>();

        FacesContext context = FacesContext.getCurrentInstance();
        AgendaController agendaControllerBean = context.getApplication().evaluateExpressionGet(context, "#{agendaController}", AgendaController.class);

        Date date = new Date();

        for (Agenda agenda : agendaControllerBean.getItemsByOrder(orden)) {
            if (orden != null) {
                if (agenda.getOrden() != null) {
                        if (agenda.getFecha() != null) {
                            if (agenda.getFecha().before(date)) {
                                verAgendasPasadas.add(agenda);
                            }
                        }
                }
            }
        }

        Collections.reverse(verAgendasPasadas);

        return verAgendasPasadas;
    }

    public List verTurnosPasadosPorNroDeOrden(Integer orden) {

        List<Turno> verTurnosPasados = new ArrayList<Turno>();

        FacesContext context = FacesContext.getCurrentInstance();
        TurnoController turnoControllerBean = context.getApplication().evaluateExpressionGet(context, "#{turnoController}", TurnoController.class);

        Date date = new Date();

        for (Turno turno : turnoControllerBean.getItemsByOrder(orden)) {
            if (orden != null) {
                if (turno.getOrden() != null) {
                        if (turno.getHoraYDia() != null) {
                            if (turno.getHoraYDia().before(date)) {
                                verTurnosPasados.add(turno);
                            }
                        }
                }
            }
        }

        Collections.reverse(verTurnosPasados);

        return verTurnosPasados;
    }

    public List verTurnosFuturosPorNroDeOrden(Integer orden) {

        List<Turno> verTurnosFuturos = new ArrayList<Turno>();

        FacesContext context = FacesContext.getCurrentInstance();
        TurnoController turnoControllerBean = context.getApplication().evaluateExpressionGet(context, "#{turnoController}", TurnoController.class);

        Date date = new Date();

        for (Turno turno : turnoControllerBean.getItemsByOrder(orden)) {
            if (orden != null) {
                if (turno.getOrden() != null) {
                    if (Objects.equals(turno.getOrden(), orden)) {
                        if (turno.getHoraYDia()!= null) {
                            if (turno.getHoraYDia().after(date)) {
                                verTurnosFuturos.add(turno);
                            }
                        }
                    }
                }
            }
        }

        return verTurnosFuturos;
    }

    public List verComunicacionesPorNroDeOrden(Integer orden) {

        List<Comunicacion> comunicaciones;
        comunicaciones = new ArrayList<>();

        FacesContext context = FacesContext.getCurrentInstance();
        ComunicacionController comunicacionControllerBean = context.getApplication().evaluateExpressionGet(context, "#{comunicacionController}", ComunicacionController.class);

        comunicacionControllerBean.getItems().stream().filter(Comunicacion ->
                (orden != null)).filter(Comunicacion ->
                        (Comunicacion.getOrden() != null)).filter(Comunicacion ->
                                (Objects.equals(Comunicacion.getOrden(), orden))).forEachOrdered(Comunicacion ->
                                {
            comunicaciones.add(Comunicacion);
        });

        //Collections.sort(comunicaciones, (Comunicacion o1, Comunicacion o2) -> o1.getFecha().compareTo(o2.getFecha()));

         // Ordenar de la más reciente a la más antigua
        Collections.sort(comunicaciones, (Comunicacion o1, Comunicacion o2) -> o2.getFecha().compareTo(o1.getFecha()));


        return comunicaciones;
    }

    public List<EventoDeCausasJudiciales> verFechasJudicialesPorNroDeOrden(Integer orden) {
    List<EventoDeCausasJudiciales> eventos = new ArrayList<>();

    FacesContext context = FacesContext.getCurrentInstance();
    EventoDeCausasJudicialesController controller =
        context.getApplication()
               .evaluateExpressionGet(context,
                                      "#{eventoDeCausasJudicialesController}",
                                      EventoDeCausasJudicialesController.class);

    // Obtenemos sólo los que coinciden y dejamos pasar fechas nulas
    controller.getItems().stream()
        .filter(e -> orden != null)
        .filter(e -> e.getOrden() != null && Objects.equals(e.getOrden(), orden))
        .forEach(eventos::add);

    // Ordenamos de más reciente a más antiguo, con nulos al final
    eventos.sort(
        Comparator.comparing(EventoDeCausasJudiciales::getFecha,
                             Comparator.nullsLast(Date::compareTo))
                  .reversed()
    );

    // Calculamos días hasta la siguiente fecha (solo entre fechas no nulas)
    for (int i = 0; i < eventos.size() - 1; i++) {
        Date actual  = eventos.get(i).getFecha();
        Date siguiente = eventos.get(i + 1).getFecha();
        if (actual != null && siguiente != null) {
            long diffMs  = siguiente.getTime() - actual.getTime();
            long dias    = Math.abs(TimeUnit.MILLISECONDS.toDays(diffMs));
            eventos.get(i).setDiasHastaProximaFecha(dias);
        } else {
            eventos.get(i).setDiasHastaProximaFecha(null);
        }
    }

    // Último elemento no tiene siguiente fecha
    if (!eventos.isEmpty()) {
        eventos.get(eventos.size() - 1).setDiasHastaProximaFecha(null);
    }

    return eventos;
}


    public String verClaveFiscal(int orden) {
        String claveFiscal = getFacade().findClaveFiscalByOrden(orden);
        return claveFiscal != null ? claveFiscal : "No posee clave Fiscal";
    }

    public String verClaveDeSeguridadSocial(int orden) {
        String claveSeguridadSocial = getFacade().findClaveSeguridadSocialByOrden(orden);
        return claveSeguridadSocial != null ? claveSeguridadSocial : "No posee clave de Seguridad Social";
    }

    public int autoIncrementarOrdenSaltandoExpedientesSinCarpeta() {
        FacesContext context = FacesContext.getCurrentInstance();
        ExpedienteController expedienteControllerBean = context.getApplication().evaluateExpressionGet(context, "#{expedienteController}", ExpedienteController.class);

        int orden = 0;

        for (int i = 1; i <= expedienteControllerBean.getItemsAvailableSelectOne().size(); i++) {
            if (expedienteControllerBean.getItemsAvailableSelectOne().get(expedienteControllerBean.getItemsAvailableSelectOne().size() - i).getTipoDeExpediente().equalsIgnoreCase(ADMINISTRATIVO) || expedienteControllerBean.getItemsAvailableSelectOne().get(expedienteControllerBean.getItemsAvailableSelectOne().size() - i).getTipoDeExpediente().equalsIgnoreCase(JUDICIAL)) {
                orden = expedienteControllerBean.getItemsAvailableSelectOne().get(expedienteControllerBean.getItemsAvailableSelectOne().size() - i).getOrden() + 1;
                break;
            }
        }
        return orden;
    }

    public int autoIncrementarOrden() {
        ExpedienteDAO expedienteDao = new ExpedienteDAO();

        FacesContext context = FacesContext.getCurrentInstance();
        ExpedienteController expedienteControllerBean = context.getApplication().evaluateExpressionGet(context, "#{expedienteController}", ExpedienteController.class);

        int orden = expedienteControllerBean.getItemsAvailableSelectOne().get(expedienteControllerBean.getItemsAvailableSelectOne().size() - 1).getOrden() + 1;

        return orden;
    }

    public void limpiarFiltros() {

        this.fechaDeCumpleSelected = null;
        this.estadoDelTramiteSelected = null;
        this.responsableSelected = null;
        this.equipoSelected = null;
        this.tipoDeTramiteSelected = null;
        this.tipoDeExpedienteSelected = null;
        this.sexoSelected = null;

        RequestContext requestContext = RequestContext.getCurrentInstance();
        requestContext.execute("PF('expedientesTable').clearFilters()");
    }

    public void filtrarPorTipoDeTramite(String tipoDeTramiteSelected) {

        this.filteredExpedientes = new ArrayList<Expediente>();

        if (tipoDeTramiteSelected != null) {
            for (Expediente expediente : getItems()) {
                if (expediente.getTipoDeTramite() != null) {

                    if (expediente.getTipoDeTramite().equals(tipoDeTramiteSelected)) {
                        filteredExpedientes.add(expediente);
                    }
                }
            }
        }
    }

    public void filtroCompuesto(String tipoDeTramiteSelected,
            String tipoDeExpedienteSelected,
            String responsableSelected,
            String equipoSelected,
            String estadoDelTramiteSelected,
            String fechaDeCumpleSelected,
            String sexoSelected) {

         this.filteredExpedientes = getItems().stream()
                 .filter(ExpedienteUtils.filtroTipoDeTramite(tipoDeTramiteSelected))
                 .filter(ExpedienteUtils.filtroTipoDeExpediente(tipoDeExpedienteSelected))
                 .filter(ExpedienteUtils.filtroResponsable(responsableSelected))
                 .filter(ExpedienteUtils.filtroEquipo(equipoSelected))
                 .filter(ExpedienteUtils.filtroEstadoDelTramite(estadoDelTramiteSelected))
                 .filter(ExpedienteUtils.filtroFechaDeCumple(fechaDeCumpleSelected))
                 .filter(ExpedienteUtils.filtroSexo(sexoSelected))
                 .collect(Collectors.toList());


        JsfUtil.addSuccessMessage("Cantidad de ocurrencias: "+this.filteredExpedientes.size());

    }

    public void filtrarPorSexo(String sexoSelected) {

        this.filteredExpedientes = new ArrayList<Expediente>();

        if (sexoSelected != null) {
            for (Expediente expediente : getItems()) {
                if (expediente.getSexo() != null) {

                    if (expediente.getSexo().equals(sexoSelected)) {
                        filteredExpedientes.add(expediente);
                    }
                }
            }
        }
    }

    public void filtrarPorTipoDeExpediente(String tipoDeExpedienteSelected) {

        this.filteredExpedientes = new ArrayList<Expediente>();

        if (tipoDeExpedienteSelected != null) {
            for (Expediente expediente : getItems()) {
                if (expediente.getTipoDeExpediente() != null) {

                    if (expediente.getTipoDeExpediente().equals(tipoDeExpedienteSelected)) {
                        filteredExpedientes.add(expediente);
                    }
                }
            }
        }
    }

    public void filtrarPorResponsable(String estadoDelTramiteSelected) {

        this.filteredExpedientes = new ArrayList<Expediente>();

        if (responsableSelected != null) {
            for (Expediente expediente : getItems()) {
                if (expediente.getResponsable()!= null) {

                    if (expediente.getResponsable().equals(responsableSelected)) {
                        filteredExpedientes.add(expediente);
                    }
                }
            }
        }
    }

    public void filtrarPorEstadoDelTramite(String estadoDelTramiteSelected) {
        this.filteredExpedientes = new ArrayList<Expediente>();
        if (estadoDelTramiteSelected != null) {
            for (Expediente expediente : getItems()) {
                if (expediente.getEstadoDelTramite() != null) {
                    if (expediente.getEstadoDelTramite().equals(estadoDelTramiteSelected)) {
                        filteredExpedientes.add(expediente);
                    }
                }
            }
        }
    }

    public void filtrarPorFechaDeCumple(String fechaDeCumpleSelected) {

        this.filteredExpedientes = new ArrayList<Expediente>();

        if (fechaDeCumpleSelected != null) {
            for (Expediente expediente : getItems()) {
                if (expediente.getFechaDeNacimiento() != null) {
                    Date date = expediente.getFechaDeNacimiento();
                    DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
                    String strDate = dateFormat.format(date);

                    String sSubCadena = strDate.substring(0, 5);

                    if (sSubCadena.equals(fechaDeCumpleSelected)) {
                        filteredExpedientes.add(expediente);
                    }
                }
            }
        }
    }

    public boolean filterByApellidoYNombre(Object value, Object filter, Locale locale) {
        String filterText = (filter == null) ? null : filter.toString().trim();
        if (filterText == null || filterText.equals("")) {
            return true;
        }

        if (value == null) {
            return false;
        }

        String apellidoYNombre = value.toString().toUpperCase();
        filterText = filterText.toUpperCase();

        return apellidoYNombre.contains(filterText);
    }


    public void cambiarConsultaAExpAdm(Consulta consultaSelected) {
        FacesContext context = FacesContext.getCurrentInstance();
        ConsultaController consultaControllerBean = context.getApplication().evaluateExpressionGet(context, "#{consultaController}", ConsultaController.class);

        Expediente expAInsertar = prepareCreateExpAdministrativo();
        Date fechaAntigua = new Date();

        if (consultaSelected.getFechaDeNacimiento() != null) {
            fechaAntigua = consultaSelected.getFechaDeNacimiento();
        }

        if (consultaSelected.getFechaDeNacimiento() != null) {
            LocalDate fechaNueva = fechaAntigua.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDate start = fechaNueva;
            LocalDate end = LocalDate.now();
            long years = ChronoUnit.YEARS.between(start, end);
            expAInsertar.setEdad(Math.toIntExact(years));
        } else {
            // Manejar el caso donde la fecha de nacimiento es nula
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_WARN, "Fecha de nacimiento es nula", "No se puede calcular la edad");
            FacesContext.getCurrentInstance().addMessage(null, facesMsg);
            expAInsertar.setEdad(0); // o algún valor predeterminado
        }

    if ("0".equals(consultaSelected.getCuit()) || consultaSelected.getCuit() == null || "".equals(consultaSelected.getCuit()) || consultaSelected.getCuit().isEmpty() ) {
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Esta consulta no tiene cuit", "No es posible pasarla a exp. administrativo");
        FacesContext.getCurrentInstance().addMessage(null, facesMsg);
    }

     if (consultaSelected.getResponsable() == null || consultaSelected.getResponsable().isEmpty() ||
        consultaSelected.getEquipo() == null || consultaSelected.getEquipo().isEmpty()) {
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_ERROR,
                                                 "Faltan datos",
                                                 "La consulta debe tener tanto 'responsable' como 'equipo' para convertirse en expediente administrativo.");

        FacesContext.getCurrentInstance().addMessage(null, facesMsg);

    }

    else {
        String dni = extractDniFromCuit(consultaSelected.getCuit());
        expAInsertar.setDni(dni);
        expAInsertar.setCuit(consultaSelected.getCuit());

        expAInsertar.setNombre(consultaSelected.getNombre());
        expAInsertar.setTipoDeDocumento(consultaSelected.getTipoDeDocumento());
        expAInsertar.setSexo(consultaSelected.getSexo());
        expAInsertar.setApellido(consultaSelected.getApellido());
        expAInsertar.setDireccion(consultaSelected.getDireccion());
        expAInsertar.setNroDeAltura(consultaSelected.getNroDeAltura());
        expAInsertar.setPiso(consultaSelected.getPiso());
        expAInsertar.setDepto(consultaSelected.getDepto());
        expAInsertar.setBarrio(consultaSelected.getBarrio());
        expAInsertar.setTelefono(consultaSelected.getTelefono());
        expAInsertar.setTelefonoAuxiliar(consultaSelected.getTelefonoAuxiliar());
        expAInsertar.setEmail(consultaSelected.getEmail());
        expAInsertar.setFechaDeNacimiento(consultaSelected.getFechaDeNacimiento());
        expAInsertar.setClaveSeguridadSocial(consultaSelected.getClaveSeguridadSocial());
        expAInsertar.setClaveFiscal(consultaSelected.getClaveFiscal());
        expAInsertar.setClaveCidi(consultaSelected.getClaveCidi());
        expAInsertar.setCobraBeneficio(consultaSelected.getCobraBeneficio());
        expAInsertar.setCodigoPostal(consultaSelected.getCodigoPostal());
        expAInsertar.setLocalidad(consultaSelected.getLocalidad());
        expAInsertar.setTipoDeTramite(consultaSelected.getTipoDeTramite());
        expAInsertar.setProcedencia(consultaSelected.getProcedencia());
        expAInsertar.setEstadoDelTramite(consultaSelected.getEstadoDelTramite());
        expAInsertar.setFechaDeCobro(consultaSelected.getFechaDeCobro());
        expAInsertar.setNacionalidad(consultaSelected.getNacionalidad());
        expAInsertar.setCaratula(consultaSelected.getCaratula());
        expAInsertar.setJuzgadoODependencia(consultaSelected.getJuzgadoODependencia());
        expAInsertar.setObservaciones(consultaSelected.getObservaciones());
        expAInsertar.setResponsable(consultaSelected.getResponsable());
        expAInsertar.setApoderado(consultaSelected.getApoderado());
        expAInsertar.setComunicaciones(consultaSelected.getComunicaciones());
        expAInsertar.setFechaDeAtencion(consultaSelected.getFechaDeAtencion());
        expAInsertar.setFechaDeAltaDeExpediente(fechaAntigua);
        expAInsertar.setConvenioDeHonorarios(consultaSelected.getConvenioDeHonorarios());
        expAInsertar.setPoderFirmado(consultaSelected.getPoderFirmado());
        expAInsertar.setTipo(consultaSelected.getTipo());
        expAInsertar.setJurisdiccion(consultaSelected.getJurisdiccion());
        expAInsertar.setEtapaProcesal(consultaSelected.getEtapaProcesal());
        expAInsertar.setDetalleDeEstadoDeTramite(consultaSelected.getDetalleDeEstadoDeTramite());
        expAInsertar.setTablaDeHonorariosYGastos(consultaSelected.getTablaDeHonorariosYGastos());
        expAInsertar.setSubCategoriasDeTipo(consultaSelected.getSubCategoriasDeTipo());
        expAInsertar.setCantidadDeHijos(consultaSelected.getCantidadDeHijos());
        expAInsertar.setCantidadDeHijosConDiscapacidad(consultaSelected.getCantidadDeHijosConDiscapacidad());
        expAInsertar.setCantidadDeHijosAdoptivos(consultaSelected.getCantidadDeHijosAdoptivos());
        expAInsertar.setCantidadDeHijosPercibioAuh(consultaSelected.getCantidadDeHijosPercibioAuh());
        expAInsertar.setEstadoCivil(consultaSelected.getEstadoCivil());
        expAInsertar.setDatosDelConyuge(consultaSelected.getDatosDelConyuge());
        expAInsertar.setTipoDeBeneficio(consultaSelected.getTipoDeBeneficio());
        expAInsertar.setAportes(consultaSelected.getAportes());
        expAInsertar.setDetalleDeAportes(consultaSelected.getDetalleDeAportes());
        expAInsertar.setTrabajando(consultaSelected.getTrabajando());
        expAInsertar.setObraSocial(consultaSelected.getObraSocial());
        expAInsertar.setInscripcionAut(consultaSelected.getInscripcionAut());
        expAInsertar.setReclamoArt(consultaSelected.getReclamoArt());
        expAInsertar.setEquipo(consultaSelected.getEquipo());
        expAInsertar.setFisico("NO");
        expAInsertar.setJpTipo(consultaSelected.getJpTipo());

        consultaControllerBean.getSelected().setEstadoConsulta("CONSULTA PASADA A EXP. ADMINISTRATIVO");
        consultaControllerBean.getSelected().setOrden(expAInsertar.getOrden());
        consultaControllerBean.update();
        persist(JsfUtil.PersistAction.CREATE, "Consulta transformada a ADMINISTRATIVO con el nro de orden: " + expAInsertar.getOrden());

        if(expAInsertar.getFechaDeNacimiento() != null){
            crearAgendaSaludoPorCumpleaños(expAInsertar.getFechaDeNacimiento(), expAInsertar.getOrden(), expAInsertar.getNombre(), expAInsertar.getApellido());
            crearAgendaVerConsulta( expAInsertar.getOrden(), expAInsertar.getNombre(), expAInsertar.getApellido(), expAInsertar.getResponsable());
            crearAgendaControlarSiDimosResp( expAInsertar.getOrden(), expAInsertar.getNombre(), expAInsertar.getApellido(), expAInsertar.getEquipo());

        }else{
            FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Exp a insertar no tiene fecha de Nacimiento", "No es posible crear agenda de saludo de cumpleaños");
            FacesContext.getCurrentInstance().addMessage(null, facesMsg);
        }

        if(consultaSelected.getComunicaciones() != null && !consultaSelected.getComunicaciones().trim().isEmpty()){
            crearNuevaComunicacion(consultaSelected.getComunicaciones(), expAInsertar.getOrden(), consultaSelected.getResponsable());
        }

        items = null;
        }
    }


    public String abrirWhatsApp(String telefono) throws IOException {
        if (telefono == null || telefono.isEmpty()) {
            // Manejar el caso de teléfono nulo o vacío
            return null;
        }

        // Eliminar espacios en blanco y caracteres no numéricos
        telefono = telefono.replaceAll("[^0-9]", "");

        // Construir la URL de WhatsApp
        String url = "https://wa.me/" + telefono+"?text=hola%20me%20comunico%20del%20Estudio%20Alvarez";
        return url;
    }

    public String verClaveCidi(int orden) {
        String claveCidi = getFacade().findClaveCidiByOrden(orden);
        return claveCidi != null ? claveCidi : "No posee clave CIDI";
    }

    public String verNroDeCuil(int orden) {
        String cuit = getFacade().findCuitByOrden(orden);
        return cuit != null ? cuit : "No posee CUIL/CUIT";
    }

    public void toggleMostrarTodos() {
        mostrarSoloActivos = !mostrarSoloActivos;
        activeItems = null;  // Refrescar lista de expedientes activos
        items = null;        // Refrescar lista de todos los expedientes
    }






   public String getEdadYComparacion() {
    if (selected == null || selected.getFechaDeNacimiento() == null || selected.getSexo() == null) {
        return "";
    }

    LocalDate nacimiento = selected.getFechaDeNacimiento()
        .toInstant()
        .atZone(ZoneId.systemDefault())
        .toLocalDate();

    LocalDate hoy = LocalDate.now();
    Period edad = Period.between(nacimiento, hoy);

    int años = edad.getYears();
    int meses = edad.getMonths();

    // Armar parte de la edad
    StringBuilder resultado = new StringBuilder();
    resultado.append("Edad: ")
             .append(años).append(" año").append(años != 1 ? "s" : "")
             .append(" ").append(meses).append(" mes").append(meses != 1 ? "es" : "");

    // Umbral según sexo
    String sexo = selected.getSexo().toUpperCase();
    int edadLimite = sexo.equals("masculino") ? 65 : 60;
    LocalDate fechaLimite = nacimiento.plusYears(edadLimite);

    Period diferencia;

    if (hoy.isBefore(fechaLimite)) {
        diferencia = Period.between(hoy, fechaLimite);
        resultado.append(", Le faltan ").append(formatPeriodo(diferencia));
    } else {
        diferencia = Period.between(fechaLimite, hoy);
        resultado.append(", Está pasado por ").append(formatPeriodo(diferencia));
    }

    return resultado.toString();
}

    private String formatPeriodo(Period periodo) {
    int años = periodo.getYears();
    int meses = periodo.getMonths();

    StringBuilder sb = new StringBuilder();
    if (años > 0) {
        sb.append(años).append(" año").append(años > 1 ? "s" : "");
    }
    if (meses > 0) {
        if (sb.length() > 0) sb.append(" y ");
        sb.append(meses).append(" mes").append(meses > 1 ? "es" : "");
    }
    if (años == 0 && meses == 0) {
        sb.append("menos de un mes");
    }
    return sb.toString();
}
//    para mostrar iniciales de responsable

    public String getIniciales(String nombreCompleto) {
    if (nombreCompleto == null || nombreCompleto.isEmpty()) {
        return "";
    }

    String[] partes = nombreCompleto.trim().split("\\s+"); // separa por espacios
    if (partes.length == 0) {
        return "";
    }

    // iniciales base: primera y última palabra
    StringBuilder sb = new StringBuilder();
    sb.append(partes[0].charAt(0));
    if (partes.length > 1) {
        sb.append(partes[partes.length - 1].charAt(0));
    }

    String iniciales = sb.toString().toUpperCase();

    // Reglas especiales según los nombres exactos del sistema
    String nombreNormalizado = nombreCompleto.trim().toLowerCase();

    if (nombreNormalizado.equals("amparo alanis toledo")) {
        iniciales = "AA";
    } else if (nombreNormalizado.equals("maria jose alaye") || nombreNormalizado.equals("maría jose alaye")) {
        iniciales = "JA";
    } else if (nombreNormalizado.equals("natali d agostino")) {
        iniciales = "ND";
    } else if (nombreNormalizado.equals("camila a ruiz diaz")) {
        iniciales = "CR";
    } else if (nombreNormalizado.equals("camila paez")) {
        iniciales = "CPP";
    }

    return iniciales;
}




//para generar un color al azar para cada responsable
public String getColor(String nombre) {
    if (nombre == null) {
        return "#999999"; // gris por defecto
    }

    String nombreNormalizado = nombre.trim().toLowerCase();

    if (nombreNormalizado.equals("camila paez")) {
        return "#b35def"; // color personalizado
    }

    int hash = Math.abs(nombre.hashCode());

    // Generar tono en el rango 0–360 (reparte bien los colores)
    int hue = hash % 360;

    // Fijamos saturación y luminosidad para que sean lindos colores
    int saturation = 60; // % saturación
    int lightness = 60;  // % luminosidad

    return String.format("hsl(%d, %d%%, %d%%)", hue, saturation, lightness);
}


}
