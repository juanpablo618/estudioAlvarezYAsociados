package com.estudioAlvarezVersion2.jpa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ExpedienteDAO {
    public int devolverUltimoIdDeExpediente() {
        try (Connection con = DAO.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT MAX(idExpediente) FROM Expediente");
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getInt(1) : 0;
        } catch (SQLException ex) {
            throw DatabaseErrors.failure("expediente.lastId", ex);
        }
    }

    public int contarPorEstadoFisico(String fisico) {
        try (Connection con = DAO.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM Expediente WHERE fisico = ?")) {
            ps.setString(1, fisico);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (SQLException ex) {
            throw DatabaseErrors.failure("expediente.countByPhysicalState", ex);
        }
    }
}
