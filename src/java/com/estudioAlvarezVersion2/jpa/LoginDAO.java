package com.estudioAlvarezVersion2.jpa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public final class LoginDAO {
    private LoginDAO() { }

    public static boolean validate(String nombre, String password) {
        String sql = "SELECT 1 FROM Empleado WHERE Nombre = ? AND password = ?";
        try (Connection con = DAO.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException ex) {
            throw DatabaseErrors.failure("session.authenticate", ex);
        }
    }

    public static void registrarSesionEnBD(String usuario, String sessionId) {
        String sql = "INSERT INTO sesiones_activas (usuario, session_id, activo) VALUES (?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE session_id = VALUES(session_id), activo = VALUES(activo)";
        try (Connection con = DAO.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, usuario);
            ps.setString(2, sessionId);
            ps.setBoolean(3, true);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw DatabaseErrors.failure("session.register", ex);
        }
    }

    public static void marcarSesionComoInactiva(String sessionId) {
        try (Connection con = DAO.getConnection();
             PreparedStatement ps = con.prepareStatement("UPDATE sesiones_activas SET activo = false WHERE session_id = ?")) {
            ps.setString(1, sessionId);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw DatabaseErrors.failure("session.expire", ex);
        }
    }

    public static List<Integer> obtenerUsuariosLogueados() {
        List<Integer> usuarios = new ArrayList<>();
        try (Connection con = DAO.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT usuario FROM sesiones_activas WHERE activo = true");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) usuarios.add(rs.getInt(1));
            return usuarios;
        } catch (SQLException ex) {
            throw DatabaseErrors.failure("session.list", ex);
        }
    }

    public static List<String> obtenerNombresUsuariosLogueados() {
        List<String> usuarios = new ArrayList<>();
        String sql = "SELECT e.Nombre, e.Apellido FROM sesiones_activas s "
                + "JOIN Empleado e ON e.idEmpleado = s.usuario WHERE s.activo = true ORDER BY e.Nombre, e.Apellido";
        try (Connection con = DAO.getConnection(); PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String nombre = rs.getString(1);
                String apellido = rs.getString(2);
                usuarios.add(((nombre == null ? "" : nombre) + " " + (apellido == null ? "" : apellido)).trim());
            }
            return usuarios;
        } catch (SQLException ex) {
            throw DatabaseErrors.failure("session.listNames", ex);
        }
    }

    public static boolean tieneSesionActiva(String usuario) {
        try (Connection con = DAO.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT 1 FROM sesiones_activas WHERE usuario = ? AND activo = true")) {
            ps.setString(1, usuario);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException ex) {
            throw DatabaseErrors.failure("session.exists", ex);
        }
    }

    public static void cerrarOtrasSesiones(String usuario) {
        try (Connection con = DAO.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM sesiones_activas WHERE usuario = ?")) {
            ps.setString(1, usuario);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw DatabaseErrors.failure("session.closeOthers", ex);
        }
    }
}
