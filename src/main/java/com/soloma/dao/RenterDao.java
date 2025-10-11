package com.soloma.dao;

import com.soloma.model.Renter;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import java.util.ArrayList;

public class RenterDao {
    private static RenterDao instance;

    private RenterDao() {}

    public static synchronized RenterDao getInstance() {
        if (instance == null) {
            instance = new RenterDao();
        }
        return instance;
    }

    public void addRenter(Connection conn, Renter renter) throws IOException {
        String sql = "INSERT INTO renters (renter_no, address, name) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, renter.getRenterNo());
            stmt.setString(2, renter.getAddress());
            stmt.setString(3, renter.getName());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Renter getRenterById(Connection conn, int renterNo) throws IOException {
        String sql = "SELECT * FROM renters WHERE renter_no = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, renterNo);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                return new Renter(
                    rs.getInt("renter_no"),
                    rs.getString("address"),
                    rs.getString("name")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Renter> getAllRenters(Connection conn) throws IOException {
        String sql = "SELECT * FROM renters";
        List<Renter> renters = new ArrayList<>();
        try(PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                renters.add(
                    new Renter(
                        rs.getInt("renter_no"),
                        rs.getString("address"),
                        rs.getString("name")
                    )
                );
            }
            return renters;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void updateRenter(Connection conn, Renter renter) throws IOException {
        String sql = "UPDATE renters SET address = ?, name = ? WHERE renter_no = ?";
        try(PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, renter.getAddress());
            stmt.setString(2, renter.getName());
            stmt.setInt(3, renter.getRenterNo());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteRenter(Connection conn, int renterNo) throws IOException {
        String sql = "DELETE FROM renters WHERE renter_no = ?";
        try(PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, renterNo);
            stmt.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}