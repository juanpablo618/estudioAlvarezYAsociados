/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.estudioAlvarezVersion2.jpacontroller;

import com.estudioAlvarezVersion2.jpa.Empleado;
import javax.ejb.Stateless;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

/**
 *
 * @author developer
 */
@Stateless
public class EmpleadoFacade extends AbstractFacade<Empleado> {

    @PersistenceContext(unitName = "EstudioAlvarezVersion2PU")
    private EntityManager em;

    @Override
    public EntityManager getEntityManager() {
        return em;
    }

    public EmpleadoFacade() {
        super(Empleado.class);
    }
    

    public List<Empleado> findAllWithEquipos() {
        return em.createQuery("SELECT DISTINCT e FROM Empleado e LEFT JOIN FETCH e.equipos", Empleado.class).getResultList();
    }

    public Empleado findWithEquipos(Integer id) {
        List<Empleado> result = em.createQuery(
                "SELECT DISTINCT e FROM Empleado e LEFT JOIN FETCH e.equipos WHERE e.idEmpleado = :id", Empleado.class)
                .setParameter("id", id).getResultList();
        return result.isEmpty() ? null : result.get(0);
    }
}
