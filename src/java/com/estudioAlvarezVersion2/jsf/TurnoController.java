package com.estudioAlvarezVersion2.jsf;

import com.estudioAlvarezVersion2.Login.SessionUtils;
import com.estudioAlvarezVersion2.jpa.FechasRestringidas;
import com.estudioAlvarezVersion2.jpa.Turno;
import com.estudioAlvarezVersion2.jsf.util.JsfUtil;
import com.estudioAlvarezVersion2.jsf.util.JsfUtil.PersistAction;
import com.estudioAlvarezVersion2.jpacontroller.TurnoFacade;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.ejb.EJB;
import javax.ejb.EJBException;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import javax.faces.application.FacesMessage;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;
import javax.servlet.http.HttpSession;
import org.primefaces.context.RequestContext;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import org.primefaces.event.SelectEvent;

/**
 *
 * @author juanpablo618@hotmail.com
 */
@Named("turnoController")
@SessionScoped
public class TurnoController implements Serializable {

    @EJB
    private com.estudioAlvarezVersion2.jpacontroller.TurnoFacade ejbFacade;
    private List<Turno> items = null;
    private LazyDataModel<Turno> lazyModel;
    private List<Turno> currentPageData = new ArrayList<Turno>();
    private Turno selected;

    private Turno selectedTurnoPasado;
    private Turno selectedTurnoFuturo;
    
    private static final String DD_MM_YYYY = "dd/MM/yyyy";
    private static final String LA_FECHA_SELECCIONADA_NO_ES_VALIDA = "la fecha selecionada no es válida";
    private static final String POR_SER_FERIADO = " por ser feriado";
    private static final String POR_SER_DIA_INHABIL = " por ser día inhábil";
    private static final String SI = "Si";
    private static final String WARNING_TURNO_MISMO_RESPONSABLE_Y_HORARIO = "Ya existe otro turno para la misma persona en ese horario.";
    private static final String WARNING_TURNO_MISMA_OFICINA_Y_HORARIO = "Ya existe otro turno para la misma oficina en ese horario.";
    
    private String responsableSeleccionadoEnTurno;
    private String responsableSeleccionadoEnWithSessionOnlyAdmins;
    private String liderSeleccionadoEnWithSessionOnlyAdmins;
    
    private String realizadoSeleccionadoEnTurno;
    private String realizadoSeleccionadoEnTurnoWithSession;
    private String realizadoSeleccionadoEnTurnoWithSessionOnlyAdmins;
    
    private String apellidoYNombreSeleccionadoEnTurno;
    private String fechaSeleccionadaEnTurno;
    private String ordenSeleccionadoEnTurno;
    private String fechaParaFiltrar;

    private List<Turno> filteredturnos;
    private List<Turno> filteredTurnosConSesion;
    private List<Turno> filteredTurnosConSesionOnlyAdminUsers;
    
    private Date dateSelected;
    private String nombreResponsableSelected;
    
    private String expSeleccionado;
    private String asignarExpediente;
    private List<String> responsablesSeleccionadosReunion;

    public List<String> getResponsablesSeleccionadosReunion() {
        return responsablesSeleccionadosReunion;
    }

    public void setResponsablesSeleccionadosReunion(List<String> responsablesSeleccionadosReunion) {
        this.responsablesSeleccionadosReunion = responsablesSeleccionadosReunion;
    }

    public Turno getSelectedTurnoPasado() {
        return selectedTurnoPasado;
    }

    public void setSelectedTurnoPasado(Turno selectedTurnoPasado) {
        this.selectedTurnoPasado = selectedTurnoPasado;
    }

    public Turno getSelectedTurnoFuturo() {
        return selectedTurnoFuturo;
    }

    public void setSelectedTurnoFuturo(Turno selectedTurnoFuturo) {
        this.selectedTurnoFuturo = selectedTurnoFuturo;
    }

    public String getExpSeleccionado() {
        return expSeleccionado;
    }

    public void setExpSeleccionado(String expSeleccionado) {
        this.expSeleccionado = expSeleccionado;
    }

    public String getAsignarExpediente() {
        return asignarExpediente;
    }

    public void setAsignarExpediente(String asignarExpediente) {
        this.asignarExpediente = asignarExpediente;
    }

    public String getRealizadoSeleccionadoEnTurnoWithSessionOnlyAdmins() {
        return realizadoSeleccionadoEnTurnoWithSessionOnlyAdmins;
    }

    public void setRealizadoSeleccionadoEnTurnoWithSessionOnlyAdmins(String realizadoSeleccionadoEnTurnoWithSessionOnlyAdmins) {
        this.realizadoSeleccionadoEnTurnoWithSessionOnlyAdmins = realizadoSeleccionadoEnTurnoWithSessionOnlyAdmins;
    }

    public String getNombreResponsableSelected() {
        return nombreResponsableSelected;
    }

    public void setNombreResponsableSelected(String nombreResponsableSelected) {
        this.nombreResponsableSelected = nombreResponsableSelected;
    }

    public String getRealizadoSeleccionadoEnTurno() {
        return realizadoSeleccionadoEnTurno;
    }

    public void setRealizadoSeleccionadoEnTurno(String realizadoSeleccionadoEnTurno) {
        this.realizadoSeleccionadoEnTurno = realizadoSeleccionadoEnTurno;
    }

    public Date getDateSelected() {
        return dateSelected;
    }

    public void setDateSelected(Date dateSelected) {
        this.dateSelected = dateSelected;
    }

    public TurnoController() {
    }

    public Turno getSelected() {
        return selected;
    }

    public void setSelected(Turno selected) {
        this.selected = selected;
    }

    public String getFechaParaFiltrar() {
        return fechaParaFiltrar;
    }

    public void setFechaParaFiltrar(String fechaParaFiltrarNueva) {
        this.fechaParaFiltrar = fechaParaFiltrarNueva;
    }

    public List<Turno> getFilteredTurnosConSesion() {
        return filteredTurnosConSesion;
    }

    public void setFilteredTurnosConSesion(List<Turno> filteredTurnosConSesion) {
        this.filteredTurnosConSesion = filteredTurnosConSesion;
    }

    public String getRealizadoSeleccionadoEnTurnoWithSession() {
        return realizadoSeleccionadoEnTurnoWithSession;
    }

    public void setRealizadoSeleccionadoEnTurnoWithSession(String realizadoSeleccionadoEnTurnoWithSession) {
        this.realizadoSeleccionadoEnTurnoWithSession = realizadoSeleccionadoEnTurnoWithSession;
    }

    public String getResponsableSeleccionadoEnWithSessionOnlyAdmins() {
        return responsableSeleccionadoEnWithSessionOnlyAdmins;
    }

    public void setResponsableSeleccionadoEnWithSessionOnlyAdmins(String responsableSeleccionadoEnWithSessionOnlyAdmins) {
        this.responsableSeleccionadoEnWithSessionOnlyAdmins = responsableSeleccionadoEnWithSessionOnlyAdmins;
    }

    public String getLiderSeleccionadoEnWithSessionOnlyAdmins() {
        return liderSeleccionadoEnWithSessionOnlyAdmins;
    }

    public void setLiderSeleccionadoEnWithSessionOnlyAdmins(String liderSeleccionadoEnWithSessionOnlyAdmins) {
        this.liderSeleccionadoEnWithSessionOnlyAdmins = liderSeleccionadoEnWithSessionOnlyAdmins;
    }

    public List<Turno> getFilteredTurnosConSesionOnlyAdminUsers() {
        return filteredTurnosConSesionOnlyAdminUsers;
    }

    public void setFilteredTurnosConSesionOnlyAdminUsers(List<Turno> filteredTurnosConSesionOnlyAdminUsers) {
        this.filteredTurnosConSesionOnlyAdminUsers = filteredTurnosConSesionOnlyAdminUsers;
    }
    
    public List<Turno> getFilteredturnos() {
        List<Turno> cloned_list = null;

        if (this.filteredturnos != null) {
            cloned_list = new ArrayList<Turno>(this.filteredturnos);
            Collections.sort(cloned_list, new SortByDate());
            //Collections.sort(cloned_list, (Turno o1, Turno o2) -> o1.getHoraYDia().compareTo(o2.getHoraYDia()));

        }

        return cloned_list;
    }

    static class SortByDate implements Comparator<Turno> {

        @Override
        public int compare(Turno a, Turno b) {
            /*if(a.getHoraYDia() == null && b.getHoraYDia() == null){
                return 0;
            }else if(a.getHoraYDia() != null && b.getHoraYDia() != null){
                        if(a.getHoraYDia().compareTo(b.getHoraYDia()) >= 0){
                            return 1;
                        }
            }else{
                return -1;
            }
            return 0;*/

            if (a.getHoraYDia() == null) {
                return 1;
            }

            if (b.getHoraYDia() == null) {
                return -1;
            }

            if (a.getHoraYDia() == null && b.getHoraYDia() == null) {
                return 0;
            }

            if (a.getHoraYDia().equals(b.getHoraYDia())) {
                return a.getHoraYDia().compareTo(b.getHoraYDia());
            }

            return a.getHoraYDia().compareTo(b.getHoraYDia());

        }
    }

    public void setFilteredturnos(List<Turno> filteredturnos) {
        this.filteredturnos = filteredturnos;
    }

    public String getResponsableSeleccionadoEnTurno() {
        return responsableSeleccionadoEnTurno;
    }

    public void setResponsableSeleccionadoEnTurno(String responsableSeleccionadoEnTurno) {
        this.responsableSeleccionadoEnTurno = responsableSeleccionadoEnTurno;
    }

    public String getApellidoYNombreSeleccionadoEnTurno() {
        return apellidoYNombreSeleccionadoEnTurno;
    }

    public void setApellidoYNombreSeleccionadoEnTurno(String apellidoYNombreSeleccionadoEnTurno) {
        this.apellidoYNombreSeleccionadoEnTurno = apellidoYNombreSeleccionadoEnTurno;
    }

    public String getFechaSeleccionadaEnTurno() {
        return fechaSeleccionadaEnTurno;
    }

    public void setFechaSeleccionadaEnTurno(String fechaSeleccionadaEnTurno) {
        this.fechaSeleccionadaEnTurno = fechaSeleccionadaEnTurno;
    }

    public String getOrdenSeleccionadoEnTurno() {
        return ordenSeleccionadoEnTurno;
    }

    public void setOrdenSeleccionadoEnTurno(String ordenSeleccionadoEnTurno) {
        this.ordenSeleccionadoEnTurno = ordenSeleccionadoEnTurno;
    }

    protected void setEmbeddableKeys() {
    }

    protected void initializeEmbeddableKey() {
    }

    private TurnoFacade getFacade() {
        return ejbFacade;
    }
    
    public void marcarComoRealizadaSi(Turno turno) {
        if (turno == null || turno.getIdTurno() == null) {
            JsfUtil.addErrorMessage("No se encontró el turno. Actualice el listado e intente nuevamente.");
            return;
        }
        if (turno.getHoraYDia() == null) {
            JsfUtil.addErrorMessage("El turno no tiene día y hora.");
            return;
        }
        if (rejectNonWorkingDay(turno.getHoraYDia())) {
            return;
        }

        selected = turno;
        selected.setRealizado(SI);
        persist(PersistAction.UPDATE, ResourceBundle.getBundle("/Bundle").getString("TurnoUpdated"));
    }
    
    public void marcarComoRealizadoSiTurnoPasado() {
        selectedTurnoPasado.setRealizado(SI);
        this.updateTurnoPasado();
    }
    
    public void marcarComoRealizadoSiTurnoFuturo() {
        selectedTurnoFuturo.setRealizado(SI);
        this.updateTurnoFuturo();
    }
    
    public void destroyTurnoPasado() {
            persistTurnoPasado(PersistAction.DELETE, "Turno Anterior borrado exitosamente");
            if (!JsfUtil.isValidationFailed()) {
                selectedTurnoPasado = null; // Remove selection
                items = null;    // Invalidate list of items to trigger re-query.
            }
    }
    
    public void destroyTurnoFuturo() {
            persistTurnoFuturo(PersistAction.DELETE, "Turno futuro borrado exitosamente");
            if (!JsfUtil.isValidationFailed()) {
                selectedTurnoFuturo = null; // Remove selection
                items = null;    // Invalidate list of items to trigger re-query.
            }
    }

    public String getUserName() {
        HttpSession session = SessionUtils.getSession();
        return (String) session.getAttribute("username");
    }

    private Boolean validateHolidays(String date) {
        // Formato esperado de la fecha recibida (ejemplo: "dd/MM/yyyy")
        SimpleDateFormat sdf = new SimpleDateFormat(DD_MM_YYYY);

        FacesContext context = FacesContext.getCurrentInstance();
        FechasRestringidasController fechasRestringidasController = context.getApplication().evaluateExpressionGet(context, "#{fechasRestringidasController}", FechasRestringidasController.class);

        Boolean result = false;

        for (FechasRestringidas item : fechasRestringidasController.getItems()) {
            // Convertir la fecha del item a String en el mismo formato
            String itemDateString = sdf.format(item.getFecha());

            // Comparar las fechas ya formateadas
            if (itemDateString.equals(date)) {
                result = true;
                break; // Romper el bucle si se encuentra una coincidencia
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

    private boolean rejectNonWorkingDay(Date date) {
        SimpleDateFormat sdf = new SimpleDateFormat(DD_MM_YYYY);
        String formattedDate = sdf.format(date);
        String reason = null;

        if (isWeekend(date)) {
            reason = POR_SER_DIA_INHABIL;
        } else if (validateHolidays(formattedDate)) {
            reason = POR_SER_FERIADO;
        }

        if (reason == null) {
            return false;
        }

        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_ERROR, LA_FECHA_SELECCIONADA_NO_ES_VALIDA + reason, reason);
        FacesContext.getCurrentInstance().addMessage("successInfo", facesMsg);
        items = null;
        return true;
    }

    public Turno prepareCreate() {
        selected = new Turno();
        selected.setRealizado("No");
        responsablesSeleccionadosReunion = new ArrayList<>();
        initializeEmbeddableKey();
        return selected;
    }

    public Turno prepareCreateReunion() {
        return prepareCreate();
    }

    public void create() {
        if (rejectNonWorkingDay(selected.getHoraYDia())) {
            return;
        }

        addConflictWarningsOnCreate(selected);

        persist(PersistAction.CREATE, ResourceBundle.getBundle("/Bundle").getString("TurnoCreated"));
        if (!JsfUtil.isValidationFailed()) {
            items = null;    // Invalidate list of items to trigger re-query.
            filteredTurnosConSesion = null;
            filteredturnos = null;
        }
    }

    public void createReunion() {
        if (selected == null || selected.getHoraYDia() == null) {
            JsfUtil.addErrorMessage("Debe ingresar día y hora para la reunión.");
            return;
        }

        if (responsablesSeleccionadosReunion == null || responsablesSeleccionadosReunion.isEmpty()) {
            JsfUtil.addErrorMessage("Debe seleccionar al menos un asistente.");
            return;
        }

        if (rejectNonWorkingDay(selected.getHoraYDia())) {
            return;
        }

        int reunionesCreadas = 0;

        for (String responsable : responsablesSeleccionadosReunion) {
            if (!isNotBlank(responsable)) {
                continue;
            }

            Turno reunion = new Turno();
            reunion.setHoraYDia(selected.getHoraYDia());
            reunion.setNombre(selected.getNombre());
            reunion.setApellido(selected.getApellido());
            reunion.setNroDeTelefono(selected.getNroDeTelefono());
            reunion.setProcedencia(selected.getProcedencia());
            reunion.setObservacion(selected.getObservacion());
            reunion.setResponsable(responsable);
            reunion.setTipoDeTurno(selected.getTipoDeTurno());
            reunion.setOficina(selected.getOficina());
            reunion.setAsignarExpediente("no");
            reunion.setOrden(selected.getOrden());
            reunion.setRealizado("No");

            addConflictWarningsOnCreate(reunion);
            getFacade().create(reunion);
            reunionesCreadas++;
        }

        if (reunionesCreadas > 0) {
            JsfUtil.addSuccessMessage("Reunión creada para " + reunionesCreadas + " asistentes.");
            items = null;
            filteredTurnosConSesion = null;
            filteredturnos = null;
            prepareCreate();
        }
    }

    public void createConNombreYApellido(String nombre, String apellido, String telefono, Integer orden) {

        selected.setNombre(nombre);
        selected.setApellido(apellido);
        selected.setNroDeTelefono(telefono);
        selected.setOrden(orden);
        

        if (rejectNonWorkingDay(selected.getHoraYDia())) {
            return;
        }

        addConflictWarningsOnCreate(selected);

        persist(PersistAction.CREATE, ResourceBundle.getBundle("/Bundle").getString("TurnoCreated"));
        if (!JsfUtil.isValidationFailed()) {
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public void update() {
        if (rejectNonWorkingDay(selected.getHoraYDia())) {
            return;
        }

        persist(PersistAction.UPDATE, ResourceBundle.getBundle("/Bundle").getString("TurnoUpdated"));
    }
    
    public void updateTurnoPasado() {
        if (rejectNonWorkingDay(selectedTurnoPasado.getHoraYDia())) {
            return;
        }

        persistTurnoPasado(PersistAction.UPDATE, "Turno pasado actualizado exitosamente");
    }
    
    public void updateTurnoFuturo() {
        if (rejectNonWorkingDay(selectedTurnoFuturo.getHoraYDia())) {
            return;
        }

        persistTurnoFuturo(PersistAction.UPDATE, "Turno futuro actualizado exitosamente");
    }

    public void destroy() {
        persist(PersistAction.DELETE, ResourceBundle.getBundle("/Bundle").getString("TurnoDeleted"));
        if (!JsfUtil.isValidationFailed()) {
            selected = null; // Remove selection
            items = null;    // Invalidate list of items to trigger re-query.
             filteredTurnosConSesion = null;
             filteredturnos = null;
        }
    }


    public LazyDataModel<Turno> getLazyModel() {
        if (lazyModel == null) {
            initLazyModel();
        }
        return lazyModel;
    }

    private void initLazyModel() {
        lazyModel = new LazyDataModel<Turno>() {
            @Override
            public List<Turno> load(int first, int pageSize, String sortField, SortOrder sortOrder, Map<String, Object> filters) {
                if (filters == null) {
                    filters = new HashMap<String, Object>();
                }
                boolean ascending = sortOrder == null || SortOrder.ASCENDING.equals(sortOrder) || SortOrder.UNSORTED.equals(sortOrder);
                currentPageData = getFacade().findRangeLazy(first, pageSize, sortField, ascending, filters);
                setRowCount(getFacade().countLazy(filters));
                return currentPageData;
            }

            @Override
            public Object getRowKey(Turno item) {
                return item != null ? item.getIdTurno() : null;
            }

            @Override
            public Turno getRowData(String rowKey) {
                if (rowKey == null || rowKey.trim().isEmpty()) {
                    return null;
                }
                for (Turno item : currentPageData) {
                    if (item != null && item.getIdTurno() != null && rowKey.equals(String.valueOf(item.getIdTurno()))) {
                        return item;
                    }
                }
                try {
                    return getFacade().find(Integer.valueOf(rowKey));
                } catch (NumberFormatException e) {
                    return null;
                }
            }
        };
    }

    public List<Turno> getItems() {
        if (items == null) {
            items = getFacade().findAllSortedByDate();
        }
        return items; 
    }

    private void addConflictWarningsOnCreate(Turno turnoToCreate) {
        if (turnoToCreate == null || turnoToCreate.getHoraYDia() == null) {
            return;
        }

        boolean hasSameResponsableAndSchedule = false;
        boolean hasSameOfficeAndSchedule = false;

        for (Turno existingTurno : getFacade().findByHoraYDia(turnoToCreate.getHoraYDia())) {
            if (!Objects.equals(existingTurno.getHoraYDia(), turnoToCreate.getHoraYDia())) {
                continue;
            }

            if (!hasSameResponsableAndSchedule
                    && Objects.equals(existingTurno.getResponsable(), turnoToCreate.getResponsable())) {
                hasSameResponsableAndSchedule = true;
            }

            if (!hasSameOfficeAndSchedule
                    && isNotBlank(turnoToCreate.getOficina())
                    && Objects.equals(existingTurno.getOficina(), turnoToCreate.getOficina())) {
                hasSameOfficeAndSchedule = true;
            }

            if (hasSameResponsableAndSchedule && hasSameOfficeAndSchedule) {
                break;
            }
        }

        if (hasSameResponsableAndSchedule) {
            FacesContext.getCurrentInstance().addMessage("successInfo",
                    new FacesMessage(FacesMessage.SEVERITY_WARN,
                            WARNING_TURNO_MISMO_RESPONSABLE_Y_HORARIO,
                            WARNING_TURNO_MISMO_RESPONSABLE_Y_HORARIO));
        }

        if (hasSameOfficeAndSchedule) {
            FacesContext.getCurrentInstance().addMessage("successInfo",
                    new FacesMessage(FacesMessage.SEVERITY_WARN,
                            WARNING_TURNO_MISMA_OFICINA_Y_HORARIO,
                            WARNING_TURNO_MISMA_OFICINA_Y_HORARIO));
        }
    }

    private boolean isNotBlank(String value) {
        return value != null && !value.trim().isEmpty();
    }
    
    public List<Turno> getItemsBySessionUser(String userNombreCompleto, String date) {
        return com.estudioAlvarezVersion2.jsf.util.RequestCache.get(
                java.util.Arrays.asList("TurnoController.java.getItemsBySessionUser", userNombreCompleto, date),
                () -> getItemsBySessionUserUncached(userNombreCompleto, date));
    }

    private List<Turno> getItemsBySessionUserUncached(String userNombreCompleto, String date) {
        setFechaParaFiltrar(date);
        return getFacade().findByResponsablesAndFecha(java.util.Collections.singleton(userNombreCompleto), date);
    }
    
    public List<Turno> getItemsByLeader(String userNombreCompleto, String dateStr) {
        return com.estudioAlvarezVersion2.jsf.util.RequestCache.get(
                java.util.Arrays.asList("TurnoController.java.getItemsByLeader", userNombreCompleto, dateStr),
                () -> getItemsByLeaderUncached(userNombreCompleto, dateStr));
    }

    private List<Turno> getItemsByLeaderUncached(String userNombreCompleto, String dateStr) {
    
    Set<String> nombresEmpleados = new HashSet<>();
    // Mapa de líderes a sus respectivos empleados
    Map<String, String[]> lideresEmpleadosMap = new HashMap<>();
    lideresEmpleadosMap.put("Mateo Francisco Alvarez", new String[]{
        "María Emilia Campos", "Paula Alvarez", "Paola Maldonado", "Ayelen Brizzio",
        "Mateo Novau", "Carla Juez", "Natali D Agostino", "Maria Jose Alaye",
        "Liliana Romero", "Ezequiel Brener", "Camila A Ruiz Diaz", "Amparo Alanis Toledo",
        "Pilar Boglione", "juan cuello"});
    lideresEmpleadosMap.put("María Emilia Campos", new String[]{
        "Mateo Francisco Alvarez", "Paula Alvarez", "Paola Maldonado", "Ayelen Brizzio",
        "Mateo Novau", "Carla Juez", "Natali D Agostino", "Maria Jose Alaye",
        "Liliana Romero", "Ezequiel Brener", "Camila A Ruiz Diaz", "Amparo Alanis Toledo",
        "Pilar Boglione"});
    lideresEmpleadosMap.put("Paula Alvarez", new String[]{
        "Mateo Novau", "Catalina Povarchik",
        "Pilar Boglione", "Lucia Amarú Oroda Salgado", "Camila Paez"});
    lideresEmpleadosMap.put("Paola Maldonado", new String[]{
        "Ezequiel Brener", "Camila A Ruiz Diaz", "Amparo Alanis Toledo", "Maria Jose Alaye",
        "Catalina Povarchik", "María Paz Bolinaga", "Camila Paez"});
    lideresEmpleadosMap.put("Ayelen Brizzio", new String[]{
        "Emilse  Ferreyra", "Catalina Povarchik", "Pilar Boglione", "Natali D Agostino",});
    
    //hago esto para q naty pueda ver las agendas y turnos de otras personas
    lideresEmpleadosMap.put("Natali D Agostino", new String[]{
        "María Emilia Campos", "Mateo Francisco Alvarez", "Paula Alvarez", "Paola Maldonado", "Ayelen Brizzio",
        "Mateo Novau", "Natali D Agostino", "Maria Jose Alaye",
        "Liliana Romero", "Ezequiel Brener", "Camila A Ruiz Diaz", "Amparo Alanis Toledo",
        "Pilar Boglione", "juan cuello"});
    

    if(userNombreCompleto.equalsIgnoreCase("todos")) userNombreCompleto = "Mateo Francisco Alvarez";
    
    // Obtener la lista de empleados del líder
    if (lideresEmpleadosMap.containsKey(userNombreCompleto)) {
        nombresEmpleados.addAll(Arrays.asList(lideresEmpleadosMap.get(userNombreCompleto)));
    } else {
        System.out.println("Líder no encontrado en el mapa: " + userNombreCompleto);
    }

        // Consulta a la base de datos
    return getFacade().findByResponsablesAndFecha(nombresEmpleados, dateStr);
}

    private void persist(PersistAction persistAction, String successMessage) {
        if (selected != null) {
            setEmbeddableKeys();
            try {
                if (persistAction != PersistAction.DELETE) {
                    getFacade().edit(selected);
                } else {
                    getFacade().remove(selected);
                }
                JsfUtil.addSuccessMessage(successMessage);
            } catch (EJBException ex) {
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
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, null, ex);
                JsfUtil.addErrorMessage(ex, ResourceBundle.getBundle("/Bundle").getString("PersistenceErrorOccured"));
            }
        }
    }

    private void persistTurnoPasado(PersistAction persistAction, String successMessage) {
        if (selectedTurnoPasado != null) {
            setEmbeddableKeys();
            try {
                if (persistAction != PersistAction.DELETE) {
                    getFacade().edit(selectedTurnoPasado);
                } else {
                    getFacade().remove(selectedTurnoPasado);
                }
                JsfUtil.addSuccessMessage(successMessage);
            } catch (EJBException ex) {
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
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, null, ex);
                JsfUtil.addErrorMessage(ex, ResourceBundle.getBundle("/Bundle").getString("PersistenceErrorOccured"));
            }
        }
    }

    private void persistTurnoFuturo(PersistAction persistAction, String successMessage) {
        if (selectedTurnoFuturo != null) {
            setEmbeddableKeys();
            try {
                if (persistAction != PersistAction.DELETE) {
                    getFacade().edit(selectedTurnoFuturo);
                } else {
                    getFacade().remove(selectedTurnoFuturo);
                }
                JsfUtil.addSuccessMessage(successMessage);
            } catch (EJBException ex) {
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
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, null, ex);
                JsfUtil.addErrorMessage(ex, ResourceBundle.getBundle("/Bundle").getString("PersistenceErrorOccured"));
            }
        }
    }

    
    public Turno getTurno(java.lang.Integer id) {
        return getFacade().find(id);
    }

    public List<Turno> getItemsAvailableSelectMany() {
        return com.estudioAlvarezVersion2.jsf.util.RequestCache.get(
                java.util.Arrays.asList("TurnoController.java.getItemsAvailableSelectMany"),
                () -> getItemsAvailableSelectManyUncached());
    }

    private List<Turno> getItemsAvailableSelectManyUncached() {
        return getFacade().findAll();
    }

    public List<Turno> getItemsAvailableSelectOne() {
        return com.estudioAlvarezVersion2.jsf.util.RequestCache.get(
                java.util.Arrays.asList("TurnoController.java.getItemsAvailableSelectOne"),
                () -> getItemsAvailableSelectOneUncached());
    }

    private List<Turno> getItemsAvailableSelectOneUncached() {
        return getFacade().findAll();
    }

    @FacesConverter(forClass = Turno.class)
    public static class TurnoControllerConverter implements Converter {

        @Override
        public Object getAsObject(FacesContext facesContext, UIComponent component, String value) {
            if (value == null || value.length() == 0) {
                return null;
            }
            TurnoController controller = (TurnoController) facesContext.getApplication().getELResolver().
                    getValue(facesContext.getELContext(), null, "turnoController");
            return controller.getTurno(getKey(value));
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
            if (object instanceof Turno) {
                Turno o = (Turno) object;
                return getStringKey(o.getIdTurno());
            } else {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "object {0} is of type {1}; expected type: {2}", new Object[]{object, object.getClass().getName(), Turno.class.getName()});
                return null;
            }
        }

    }

    public void handleDateSelect(SelectEvent event) {
        RequestContext.getCurrentInstance().execute("PF('turnosTable').filter()");
    }

     public void transferir() {
                
        FacesContext context = FacesContext.getCurrentInstance();

        TurnoController turnoController = context.getApplication().evaluateExpressionGet(context, "#{turnoController}", TurnoController.class);
        ExpedienteController expedienteController = context.getApplication().evaluateExpressionGet(context, "#{expedienteController}", ExpedienteController.class);

        Integer idExpediente;
            
        if (turnoController.expSeleccionado != null) {
            System.out.println("turnoController.expSeleccionado: "+ turnoController.expSeleccionado);
            
            idExpediente = Integer.parseInt(turnoController.expSeleccionado);
            
            turnoController.getSelected().setNombre(expedienteController.getExpediente(idExpediente).getNombre());
            turnoController.getSelected().setOrden(expedienteController.getExpediente(idExpediente).getOrden());
            turnoController.getSelected().setApellido(expedienteController.getExpediente(idExpediente).getApellido());
        }

    }
     
     public List<Turno> getItemsByOrder(Integer orden) {
        return com.estudioAlvarezVersion2.jsf.util.RequestCache.get(
                java.util.Arrays.asList("TurnoController.java.getItemsByOrder", orden),
                () -> getItemsByOrderUncached(orden));
    }

    private List<Turno> getItemsByOrderUncached(Integer orden) {
        return getFacade().getItemsByOrder(orden);
    }
    
}
