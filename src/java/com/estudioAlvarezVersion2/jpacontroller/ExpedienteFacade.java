package com.estudioAlvarezVersion2.jpacontroller;

import com.estudioAlvarezVersion2.jpa.Expediente;
import java.util.List;
import java.util.Map;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import org.primefaces.model.SortOrder;

/**
 *
 * @author juanpablo618@hotmail.com
 */
@Stateless
public class ExpedienteFacade extends AbstractFacade<Expediente> {

    @PersistenceContext(unitName = "EstudioAlvarezVersion2PU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public ExpedienteFacade() {
        super(Expediente.class);
    }

    public Expediente editAndRefresh(Expediente expediente) {
        Expediente managedExpediente = em.merge(expediente);
        em.flush();
        em.refresh(managedExpediente);
        return managedExpediente;
    }
    
    public String findClaveCidiByOrden(int orden) {
        try {
            List<String> results =  em.createNamedQuery("Expediente.findClaveCidiByOrden", String.class)
                     .setParameter("orden", orden)
                     .getResultList();
            
            if (results.isEmpty()) {
                return null;
            } else {
                return results.get(0);
            }
            
            
        } catch (NoResultException e) {
            return null;
        }
    }
    
    public String findClaveSeguridadSocialByOrden(int orden) {
        try {
            List<String> results = em.createNamedQuery("Expediente.findClaveSeguridadSocialByOrden", String.class)
                                     .setParameter("orden", orden)
                                     .getResultList();
            if (results.isEmpty()) {
                return null;
            } else {
                return results.get(0);
            }
        } catch (NoResultException e) {
            return null;
        }
    }
    
    public String findClaveFiscalByOrden(int orden) {
        try {
              List<String> results =  em.createNamedQuery("Expediente.findClaveFiscalByOrden", String.class)
                     .setParameter("orden", orden)
                     .getResultList();
              
              if (results.isEmpty()) {
                return null;
            } else {
                return results.get(0);
            }
              
        } catch (NoResultException e) {
            return null;
        }
    }
    
    public String findCuitByOrden(int orden) {
        try {
            List<String> results = em.createNamedQuery("Expediente.findCuitByOrden", String.class)
                     .setParameter("orden", orden)
                     .getResultList();
            
            if (results.isEmpty()) {
                return null;
            } else {
                return results.get(0);
            }
            
        } catch (NoResultException e) {
            return null;
        }
    }

    public List<Expediente> findByFisico(String fisico) {
        return em.createNamedQuery("Expediente.findByFisico", Expediente.class)
                .setParameter("fisico", fisico)
                .getResultList();
    }
    
    
      // Método para obtener solo expedientes activos
    public List<Expediente> findActiveExpedientes() {
        return em.createQuery("SELECT e FROM Expediente e WHERE e.activo = 'Si'", Expediente.class)
                 .getResultList();
    }
    
    
        public List<Expediente> findWithPaginationAll(int first, int pageSize, String sortField, SortOrder sortOrder, Map<String, Object> filters) {
        String queryString = "SELECT e FROM Expediente e WHERE 1=1 ";

        for (Map.Entry<String, Object> filter : filters.entrySet()) {
            queryString += " AND LOWER(e." + filter.getKey() + ") LIKE LOWER(:filter_" + filter.getKey() + ")";
        }

        if (sortField != null) {
            queryString += " ORDER BY e." + sortField + (sortOrder == SortOrder.ASCENDING ? " ASC" : " DESC");
        }

        TypedQuery<Expediente> query = em.createQuery(queryString, Expediente.class);

        for (Map.Entry<String, Object> filter : filters.entrySet()) {
            query.setParameter("filter_" + filter.getKey(), "%" + filter.getValue() + "%");
        }

        query.setFirstResult(first);
        query.setMaxResults(pageSize);

        return query.getResultList();
    }

        public List<Expediente> findWithPaginationActivos(int first, int pageSize, String sortField, SortOrder sortOrder, Map<String, Object> filters) {
        String queryString = "SELECT e FROM Expediente e WHERE 1=1 AND e.activo = 'Si'";

        for (Map.Entry<String, Object> filter : filters.entrySet()) {
            queryString += " AND LOWER(e." + filter.getKey() + ") LIKE LOWER(:filter_" + filter.getKey() + ")";
        }

        if (sortField != null) {
            queryString += " ORDER BY e." + sortField + (sortOrder == SortOrder.ASCENDING ? " ASC" : " DESC");
        }

        TypedQuery<Expediente> query = em.createQuery(queryString, Expediente.class);

        for (Map.Entry<String, Object> filter : filters.entrySet()) {
            query.setParameter("filter_" + filter.getKey(), "%" + filter.getValue() + "%");
        }

        query.setFirstResult(first);
        query.setMaxResults(pageSize);

        return query.getResultList();
    }
        
    public int countFilteredAll(Map<String, Object> filters) {
        String queryString = "SELECT COUNT(e) FROM Expediente e WHERE 1=1 AND e.activo = 'Si'";

        for (Map.Entry<String, Object> filter : filters.entrySet()) {
            queryString += " AND LOWER(e." + filter.getKey() + ") LIKE LOWER(:filter_" + filter.getKey() + ")";
        }

        TypedQuery<Long> query = em.createQuery(queryString, Long.class);

        for (Map.Entry<String, Object> filter : filters.entrySet()) {
            query.setParameter("filter_" + filter.getKey(), "%" + filter.getValue() + "%");
        }

        return query.getSingleResult().intValue();
    }
    
    public int countFilteredActivos(Map<String, Object> filters) {
        String queryString = "SELECT COUNT(e) FROM Expediente e WHERE 1=1 AND e.activo = 'Si'";

        for (Map.Entry<String, Object> filter : filters.entrySet()) {
            queryString += " AND LOWER(e." + filter.getKey() + ") LIKE LOWER(:filter_" + filter.getKey() + ")";
        }

        TypedQuery<Long> query = em.createQuery(queryString, Long.class);

        for (Map.Entry<String, Object> filter : filters.entrySet()) {
            query.setParameter("filter_" + filter.getKey(), "%" + filter.getValue() + "%");
        }

        return query.getSingleResult().intValue();
    }
    

    /** One container transaction covers both document copies and the entity update. */
    @javax.ejb.TransactionAttribute(javax.ejb.TransactionAttributeType.REQUIRED)
    public Expediente convertirConDocumentos(Expediente expediente, long cuit) {
        em.createNativeQuery("INSERT INTO documentosFrenteDni (documento, nroDeOrden, nombreDelDocumento) "
                + "SELECT documento, ?, nombreDelDocumento FROM frenteDniExpSinCarpeta WHERE nroDeCuit = ?")
                .setParameter(1, expediente.getOrden()).setParameter(2, cuit).executeUpdate();
        em.createNativeQuery("INSERT INTO documentosDorsoDni (documento, nroDeOrden, nombreDelDocumento) "
                + "SELECT documento, ?, nombreDelDocumento FROM dorsoDniExpSinCarpeta WHERE nroDeCuit = ?")
                .setParameter(1, expediente.getOrden()).setParameter(2, cuit).executeUpdate();
        Expediente updated = em.merge(expediente);
        em.flush();
        return updated;
    }

    public Expediente findByOrden(Integer orden) {
        List<Expediente> result = em.createQuery("SELECT e FROM Expediente e WHERE e.orden = :orden", Expediente.class)
                .setParameter("orden", orden).setMaxResults(1).getResultList();
        return result.isEmpty() ? new Expediente() : result.get(0);
    }
}
