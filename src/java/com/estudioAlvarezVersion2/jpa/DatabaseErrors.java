package com.estudioAlvarezVersion2.jpa;

import java.sql.SQLException;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.faces.context.FacesContext;

/** Logs correlation and SQL diagnostics without SQL text, parameters or credentials. */
public final class DatabaseErrors {
    private static final Logger LOG = Logger.getLogger(DatabaseErrors.class.getName());
    private DatabaseErrors() { }

    public static void log(String operation, Exception error) {
        FacesContext faces = FacesContext.getCurrentInstance();
        String requestId = UUID.randomUUID().toString();
        if (faces != null) {
            Object existing = faces.getExternalContext().getRequestMap().get("db.requestId");
            if (existing != null) requestId = existing.toString();
            else faces.getExternalContext().getRequestMap().put("db.requestId", requestId);
        }
        Throwable current = error;
        SQLException sql = null;
        while (current != null) {
            if (current instanceof SQLException) { sql = (SQLException) current; break; }
            current = current.getCause();
        }
        LOG.log(Level.SEVERE, "db_failure request={0} operation={1} type={2} sqlState={3} vendorCode={4} suppressed={5}",
                new Object[]{requestId, operation, error.getClass().getName(),
                    sql == null ? "" : sql.getSQLState(), sql == null ? 0 : sql.getErrorCode(),
                    error.getSuppressed().length});
    }

    public static DataAccessException failure(String operation, Exception error) {
        log(operation, error);
        return new DataAccessException(operation, error);
    }
}
