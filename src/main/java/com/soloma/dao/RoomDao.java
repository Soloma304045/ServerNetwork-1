package com.soloma.dao;

import com.soloma.model.Room;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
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

    public void addRoom(Connection conn, Room room) throws IOException {
        String sql = "INSERT INTO rooms (room_no, address, square, price) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, room.getRoomNo());
            stmt.setString(2, room.getAddress());
            stmt.setInt(3, room.getSquare());
            stmt.setDouble(4, room.getPrice());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Room getRoomById(Connection conn, int roomNo) throws IOException {
        String sql = "SELECT * FROM rooms WHERE room_no = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            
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

    public List<Room> getAllRooms(Connection conn) throws IOException {
        String sql = "SELECT * FROM rooms";
        List<Room> rooms = new ArrayList<>();
        try(PreparedStatement stmt = conn.prepareStatement(sql)) {
            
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
            return rooms;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void updateRoom(Connection conn, Room room) throws IOException {
        String sql = "UPDATE rooms SET address = ?, square = ?, price = ? WHERE room_no = ?";
        try(PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, room.getAddress());
            stmt.setInt(2, room.getSquare());
            stmt.setDouble(3, room.getPrice());
            stmt.setInt(4, room.getRoomNo());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteRoom(Connection conn, int roomNo) throws IOException {
        String sql = "DELETE FROM rooms WHERE room_no = ?";
        try(PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, roomNo);
            stmt.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}