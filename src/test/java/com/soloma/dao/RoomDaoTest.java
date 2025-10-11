package com.soloma.dao;


import com.soloma.db.DatabaseConnection;
import com.soloma.model.Room;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.Connection;
import java.util.List;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

public class RoomDaoTest {
    private static RoomDao roomDao;
    private static Connection conn;

    @BeforeAll
    static void setup() throws SQLException, IOException{
        conn = DatabaseConnection.getConnection();
        conn.setAutoCommit(false);
        roomDao = RoomDao.getInstance();
    }

    @Test
    void testAddAndGetRoomById() throws SQLException, IOException {
        Room room = new Room(1000, "Test address", 24, 630.40);

        roomDao.addRoom(conn, room);
        Room fetched = roomDao.getRoomById(conn, 1000);

        assertNotNull(fetched);
        assertEquals(fetched.getRoomNo(), 1000);
    }

    @Test
    void testGetAllRooms() throws SQLException, IOException {
        List<Room> rooms = roomDao.getAllRooms(conn);

        assertNotNull(rooms);
        assertTrue(rooms.size() > 0);
    }

    @Test
    void testUpdateRoom() throws SQLException, IOException {
        Room room = new Room(1001, "Initial test address", 30, 675.50);
        roomDao.addRoom(conn, room);

        room.setAddress("Updated test address");
        roomDao.updateRoom(conn, room);

        Room fetched = roomDao.getRoomById(conn, 1001);

        assertEquals(fetched.getAddress(), room.getAddress());
    }

    @Test
    void testDeleteRoom() throws SQLException, IOException {
        Room room = new Room(1002, "Test address", 30, 675.50);
        roomDao.addRoom(conn, room);

        roomDao.deleteRoom(conn, 1002);
        Room fetched = roomDao.getRoomById(conn, 1002);

        assertNull(fetched);
    }
    
    @AfterAll
    static void cleanup() throws SQLException, IOException{
        conn.rollback();
    }
}
