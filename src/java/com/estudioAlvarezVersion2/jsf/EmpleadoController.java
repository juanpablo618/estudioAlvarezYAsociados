package com.estudioAlvarezVersion2.jsf;

import com.estudioAlvarezVersion2.jpa.Empleado;
import com.estudioAlvarezVersion2.jpa.Equipo;
import com.estudioAlvarezVersion2.jsf.util.JsfUtil;
import com.estudioAlvarezVersion2.jsf.util.JsfUtil.PersistAction;
import com.estudioAlvarezVersion2.jpacontroller.EmpleadoFacade;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.ejb.EJB;
import javax.ejb.EJBException;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

@Named("empleadoController")
@SessionScoped
public class EmpleadoController implements Serializable {

    @EJB
    private com.estudioAlvarezVersion2.jpacontroller.EmpleadoFacade ejbFacade;
    
    @EJB
    private com.estudioAlvarezVersion2.jpacontroller.EquipoFacade equipoFacade;
    
    private List<Empleado> items = null;
    private Empleado selected;
    private List<Equipo> selectedEquipos;
    
    private Empleado selectedDesdeOnlyAdminUsers;
    
    public EmpleadoController() {
    }

    public Empleado getSelected() {
        return selected;
    }

    public Empleado getSelectedDesdeOnlyAdminUsers() {
        return selectedDesdeOnlyAdminUsers;
    }

    public void setSelectedDesdeOnlyAdminUsers(Empleado selectedDesdeOnlyAdminUsers) {
        this.selectedDesdeOnlyAdminUsers = selectedDesdeOnlyAdminUsers;
    }
    
    

    
    
    public void prepareEdit() {
        selectedEquipos = new ArrayList<>();
        if (selected != null) {
            selected = getFacade().findWithEquipos(selected.getIdEmpleado());
            if (selected != null) selectedEquipos.addAll(selected.getEquipos());
        }
    }


    
    public void setSelected(Empleado selected) {
        this.selected = selected;
    }

    public List<Equipo> getSelectedEquipos() {
        return selectedEquipos;
    }

    public void setSelectedEquipos(List<Equipo> selectedEquipos) {
        this.selectedEquipos = selectedEquipos;
    }

   public List<Equipo> getAllEquipos() {
        return com.estudioAlvarezVersion2.jsf.util.RequestCache.get(
                java.util.Arrays.asList("EmpleadoController.java.getAllEquipos"),
                () -> getAllEquiposUncached());
    }

    private List<Equipo> getAllEquiposUncached() {
        return equipoFacade.findAll();
    }

    protected void setEmbeddableKeys() {
    }

    protected void initializeEmbeddableKey() {
    }

    private EmpleadoFacade getFacade() {
        return ejbFacade;
    }

    public Empleado prepareCreate() {
        selected = new Empleado();
        selectedEquipos = new ArrayList<>(); // Inicializar equipos seleccionados
        initializeEmbeddableKey();
        return selected;
    }

    public void create() {
        if (selected == null) return;
        selected.setEquipos(selectedEquipos == null ? new ArrayList<Equipo>() : new ArrayList<>(selectedEquipos));
        persist(PersistAction.CREATE, ResourceBundle.getBundle("/Bundle").getString("EmpleadoCreated"));
        if (!JsfUtil.isValidationFailed()) items = null;
    }




    
    
    //public void update() {
    //    if (selectedEquipos != null) {
    //        selected.setEquipos(selectedEquipos);
    //    }
    //    persist(PersistAction.UPDATE, ResourceBundle.getBundle("/Bundle").getString("EmpleadoUpdated"));
    //}
    
    
    
    

    

    public void update() {
        if (selected == null) {
            JsfUtil.addErrorMessage("Empleado no seleccionado.");
            return;
        }
        selected.setEquipos(selectedEquipos == null ? new ArrayList<Equipo>() : new ArrayList<>(selectedEquipos));
        persist(PersistAction.UPDATE, ResourceBundle.getBundle("/Bundle").getString("EmpleadoUpdated"));
        if (!JsfUtil.isValidationFailed()) items = null;
    }

    
    

    public void destroy() {
        persist(PersistAction.DELETE, ResourceBundle.getBundle("/Bundle").getString("EmpleadoDeleted"));
        if (!JsfUtil.isValidationFailed()) {
            selected = null; // Remove selection
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public List<Empleado> getItems() {
        if (items == null) {
            items = getFacade().findAllWithEquipos();
        }
        
        return items;
    }

    /** Empleados cuyo cargo está identificado como abogado/a. */
    public List<Empleado> getAbogados() {
        List<Empleado> abogados = new ArrayList<>();
        for (Empleado empleado : getItems()) {
            if (empleado.getCargo() != null
                    && empleado.getCargo().trim().toUpperCase().contains("ABOGAD")) {
                abogados.add(empleado);
            }
        }
        return abogados;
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
    
    public Empleado getEmpleado(java.lang.Integer id) {
        return getFacade().find(id);
    }

    public List<Empleado> getItemsAvailableSelectMany() {
        return com.estudioAlvarezVersion2.jsf.util.RequestCache.get(
                java.util.Arrays.asList("EmpleadoController.java.getItemsAvailableSelectMany"),
                () -> getItemsAvailableSelectManyUncached());
    }

    private List<Empleado> getItemsAvailableSelectManyUncached() {
        return getFacade().findAll();
    }

    public List<Empleado> getItemsAvailableSelectOne() {
        return com.estudioAlvarezVersion2.jsf.util.RequestCache.get(
                java.util.Arrays.asList("EmpleadoController.java.getItemsAvailableSelectOne"),
                () -> getItemsAvailableSelectOneUncached());
    }

    private List<Empleado> getItemsAvailableSelectOneUncached() {
        return getFacade().findAll();
    }

    @FacesConverter(forClass = Empleado.class)
    public static class EmpleadoControllerConverter implements Converter {

        @Override
        public Object getAsObject(FacesContext facesContext, UIComponent component, String value) {
            if (value == null || value.length() == 0) {
                return null;
            }
            EmpleadoController controller = (EmpleadoController) facesContext.getApplication().getELResolver().
                    getValue(facesContext.getELContext(), null, "empleadoController");
            return controller.getEmpleado(getKey(value));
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
            if (object instanceof Empleado) {
                Empleado o = (Empleado) object;
                return getStringKey(o.getIdEmpleado());
            } else {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "object {0} is of type {1}; expected type: {2}", new Object[]{object, object.getClass().getName(), Empleado.class.getName()});
                return null;
            }
        }

    }
    
    public boolean isLeader(String empleadoNombreCompleto){
        if(empleadoNombreCompleto.equalsIgnoreCase("Mateo Francisco Alvarez") ||
                empleadoNombreCompleto.equalsIgnoreCase("María Emilia Campos") ||
                empleadoNombreCompleto.equalsIgnoreCase("Paula Alvarez") ||
                empleadoNombreCompleto.equalsIgnoreCase("Paola Maldonado") ||
                empleadoNombreCompleto.equalsIgnoreCase("Ayelen Brizzio"))
            return true;
            
        return false;
    }
    
    public Equipo getEquipos(int id) {
    // Implementar la lógica para obtener el equipo por ID
    return equipoFacade.find(id);
}
    
     public Equipo findEquipoById(Integer id) {
        return equipoFacade.find(id);
    }

     public String buscarEquiposALosQuePertenece(int empleadoId) {
        for (Empleado empleado : getItems()) {
            if (empleado.getIdEmpleado() != null && empleado.getIdEmpleado() == empleadoId) {
                List<String> nombres = new ArrayList<>();
                for (Equipo equipo : empleado.getEquipos()) {
                    if (equipo.getNombre() != null) nombres.add(equipo.getNombre());
                }
                return nombres.isEmpty() ? "No posee equipos" : String.join(", ", nombres);
            }
        }
        return "No posee equipos";
    }

     
}
