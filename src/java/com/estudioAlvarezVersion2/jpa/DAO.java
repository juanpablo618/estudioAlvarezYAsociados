package com.estudioAlvarezVersion2.jpa;

import java.sql.Connection;
import java.sql.SQLException;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

/** Acquires application-scoped Payara pool handles. The caller owns close(). */
public final class DAO {
    public static final String DATA_SOURCE = "java:app/AlvarezVersion2";

    private DAO() {
    }

    public static Connection getConnection() throws SQLException {
        InitialContext context = null;
        try {
            context = new InitialContext();
            Object resource = context.lookup(DATA_SOURCE);
            if (!(resource instanceof DataSource)) {
                throw new SQLException("El recurso JDBC de la aplicación no es un DataSource.", "08001");
            }
            Connection connection = ((DataSource) resource).getConnection();
            if (connection == null) {
                throw new SQLException("El DataSource no entregó una conexión.", "08001");
            }
            return connection;
        } catch (NamingException ex) {
            throw new SQLException("No se pudo resolver el recurso JDBC de la aplicación.", "08001", ex);
        } finally {
            if (context != null) {
                try {
                    context.close();
                } catch (NamingException ex) {
                    // Naming context cleanup must not hide an acquired JDBC handle.
                    java.util.logging.Logger.getLogger(DAO.class.getName())
                            .warning("No se pudo cerrar el contexto JNDI.");
                }
            }
        }
    }
}
