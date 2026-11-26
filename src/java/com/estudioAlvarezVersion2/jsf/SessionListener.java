package com.estudioAlvarezVersion2.jsf;

import com.estudioAlvarezVersion2.jpa.DataAccessException;
import com.estudioAlvarezVersion2.jpa.LoginDAO;
import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

@WebListener
public class SessionListener implements HttpSessionListener {
    @Override
    public void sessionDestroyed(HttpSessionEvent event) {
        try {
            LoginDAO.marcarSesionComoInactiva(event.getSession().getId());
        } catch (DataAccessException ex) {
            // Already logged with correlation/SQLState. Never prevent session destruction.
        }
    }

    @Override
    public void sessionCreated(HttpSessionEvent event) { }
}
