package com.soloma.dao;

import com.soloma.model.Room;
import com.soloma.db.DatabaseConnection;

import java.io.IOException;
import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class RoomDao {
    private static RoomDao instance;

    private RoomDao() {}

    public static synchronized RoomDao getInstance() {
        if (instance == null) {
            instance = new RoomDao();
        }
        return instance;
    }

    public static void addRoom(Room room) throws IOException {
        String sql = "INSERT INTO ROOMS(room_no, address, square, price) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, room.getRoomNo());
            stmt.setString(2, room.getAddress());
            stmt.setInt(3, room.getSquare());
            stmt.setDouble(4, room.getPrice());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static Room getRoomById(int roomNo) throws IOException {
        String sql = "SELECT * FROM ROOMS WHERE room_no = ?";
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, roomNo);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                return new Room(
                    rs.getInt("room_no"),
                    rs.getString("address"),
                    rs.getInt("square"),
                    rs.getDouble("price")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static List<Room> getAllRooms() throws IOException {
        String sql = "SELECT * FROM rooms";
        List<Room> rooms = new ArrayList<>();
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                rooms.add(
                    new Room(
                        rs.getInt("room_no"),
                        rs.getString("address"),
                        rs.getInt("square"),
                        rs.getDouble("price")
                    )
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void updateRoom(Room room) throws IOException {
        String sql = "UPDATE rooms(address, square, price) SET VALUES (?, ?, ?) WHERE room_no = ?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, room.getAddress());
            stmt.setInt(2, room.getSquare());
            stmt.setDouble(3, room.getPrice());
            stmt.setInt(4, room.getRoomNo());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deleteRoom(int roomNo) throws IOException {
        String sql = "DELETE FROM rooms WHERE room_no = ?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, roomNo);
            stmt.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}