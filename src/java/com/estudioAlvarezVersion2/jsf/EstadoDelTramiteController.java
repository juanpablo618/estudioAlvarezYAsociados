package com.estudioAlvarezVersion2.jsf;

import com.estudioAlvarezVersion2.jpa.EstadoDelTramite;
import com.estudioAlvarezVersion2.jsf.util.JsfUtil;
import com.estudioAlvarezVersion2.jsf.util.JsfUtil.PersistAction;
import com.estudioAlvarezVersion2.jpacontroller.EstadoDelTramiteFacade;

import java.io.Serializable;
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

@Named("estadoDelTramiteController")
@SessionScoped
public class EstadoDelTramiteController implements Serializable {

    @EJB
    private com.estudioAlvarezVersion2.jpacontroller.EstadoDelTramiteFacade ejbFacade;
    private List<EstadoDelTramite> items = null;
    private EstadoDelTramite selected;

    public EstadoDelTramiteController() {
    }

    public EstadoDelTramite getSelected() {
        return selected;
    }

    public void setSelected(EstadoDelTramite selected) {
        this.selected = selected;
    }

    protected void setEmbeddableKeys() {
    }

    protected void initializeEmbeddableKey() {
    }

    private EstadoDelTramiteFacade getFacade() {
        return ejbFacade;
    }

    public EstadoDelTramite prepareCreate() {
        selected = new EstadoDelTramite();
        initializeEmbeddableKey();
        return selected;
    }

    public void create() {
        persist(PersistAction.CREATE, ResourceBundle.getBundle("/Bundle").getString("EstadoDelTramiteCreated"));
        if (!JsfUtil.isValidationFailed()) {
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public void update() {
        persist(PersistAction.UPDATE, ResourceBundle.getBundle("/Bundle").getString("EstadoDelTramiteUpdated"));
    }

    public void destroy() {
        persist(PersistAction.DELETE, ResourceBundle.getBundle("/Bundle").getString("EstadoDelTramiteDeleted"));
        if (!JsfUtil.isValidationFailed()) {
            selected = null; // Remove selection
            items = null;    // Invalidate list of items to trigger re-query.
        }
    }

    public List<EstadoDelTramite> getItems() {
        if (items == null) {
            items = getFacade().findAll();
        }
        return items;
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

    public EstadoDelTramite getEstadoDelTramite(java.lang.Integer id) {
        return getFacade().find(id);
    }

    public List<EstadoDelTramite> getItemsAvailableSelectMany() {
        return com.estudioAlvarezVersion2.jsf.util.RequestCache.get(
                java.util.Arrays.asList("EstadoDelTramiteController.java.getItemsAvailableSelectMany"),
                () -> getItemsAvailableSelectManyUncached());
    }

    private List<EstadoDelTramite> getItemsAvailableSelectManyUncached() {
        return getFacade().findAll();
    }

    public List<EstadoDelTramite> getItemsAvailableSelectOne() {
        return com.estudioAlvarezVersion2.jsf.util.RequestCache.get(
                java.util.Arrays.asList("EstadoDelTramiteController.java.getItemsAvailableSelectOne"),
                () -> getItemsAvailableSelectOneUncached());
    }

    private List<EstadoDelTramite> getItemsAvailableSelectOneUncached() {
        return getFacade().findAll();
    }

    @FacesConverter(forClass = EstadoDelTramite.class)
    public static class EstadoDelTramiteControllerConverter implements Converter {

        @Override
        public Object getAsObject(FacesContext facesContext, UIComponent component, String value) {
            if (value == null || value.length() == 0) {
                return null;
            }
            EstadoDelTramiteController controller = (EstadoDelTramiteController) facesContext.getApplication().getELResolver().
                    getValue(facesContext.getELContext(), null, "estadoDelTramiteController");
            return controller.getEstadoDelTramite(getKey(value));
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
            if (object instanceof EstadoDelTramite) {
                EstadoDelTramite o = (EstadoDelTramite) object;
                return getStringKey(o.getIdEstadoDelTramite());
            } else {
                Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "object {0} is of type {1}; expected type: {2}", new Object[]{object, object.getClass().getName(), EstadoDelTramite.class.getName()});
                return null;
            }
        }

    }

}
