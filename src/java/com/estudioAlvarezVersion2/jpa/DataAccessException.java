package com.estudioAlvarezVersion2.jpa;

/** A database failure must never be interpreted as an empty/false result. */
public class DataAccessException extends RuntimeException {
    public DataAccessException(String operation, Throwable cause) {
        super("No se pudo completar la operación de base de datos: " + operation, cause);
    }
}
