package com.soloma.dao;

import com.soloma.model.Agreement;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import java.util.ArrayList;

public class AgreementDao {
    private static AgreementDao instance;

    private AgreementDao() {}

    public static synchronized AgreementDao getInstance() {
        if (instance == null) {
            instance = new AgreementDao();
        }
        return instance;
    }

    public void addAgreement(Connection conn, Agreement agreement) throws IOException {
        String sql = "INSERT INTO agreements (agreement_no, date_start, date_end, room_id, renter_id) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, agreement.getAgreementNo());
            stmt.setDate(2, Date.valueOf(agreement.getDateStart()));
            stmt.setDate(3, Date.valueOf(agreement.getDateEnd()));
            stmt.setInt(4, agreement.getRoomId());
            stmt.setInt(5, agreement.getRenterId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Agreement getAgreementById(Connection conn, int agreementNo) throws IOException {
        String sql = "SELECT * FROM agreements WHERE agreement_no = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, agreementNo);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                return new Agreement(
                    rs.getInt("agreement_no"),
                    rs.getDate("date_start").toLocalDate(),
                    rs.getDate("date_end").toLocalDate(),
                    rs.getInt("room_id"),
                    rs.getInt("renter_id")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Agreement> getAllAgreements(Connection conn) throws IOException {
        String sql = "SELECT * FROM agreements";
        List<Agreement> agreements = new ArrayList<>();
        try(PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                agreements.add(
                    new Agreement(
                        rs.getInt("agreement_no"),
                        rs.getDate("date_start").toLocalDate(),
                        rs.getDate("date_end").toLocalDate(),
                        rs.getInt("room_id"),
                        rs.getInt("renter_id")
                    )
                );
            }
            return agreements;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void updateAgreement(Connection conn, Agreement agreement) throws IOException {
        String sql = "UPDATE agreements SET date_start = ?, date_end = ?, room_id = ?, renter_id = ? WHERE agreement_no = ?";
        try(PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDate(1, Date.valueOf(agreement.getDateStart()));
            stmt.setDate(2, Date.valueOf(agreement.getDateEnd()));
            stmt.setInt(3, agreement.getRoomId());
            stmt.setInt(4, agreement.getRenterId());
            stmt.setInt(5, agreement.getAgreementNo());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteAgreement(Connection conn, int agreementNo) throws IOException {
        String sql = "DELETE FROM agreements WHERE agreement_no = ?";
        try(PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, agreementNo);
            stmt.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}