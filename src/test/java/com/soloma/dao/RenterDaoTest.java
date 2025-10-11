package com.soloma.dao;


import com.soloma.db.DatabaseConnection;
import com.soloma.model.Renter;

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

public class RenterDaoTest {
    private static RenterDao renterDao;
    private static Connection conn;

    @BeforeAll
    static void setup() throws SQLException, IOException{
        conn = DatabaseConnection.getConnection();
        conn.setAutoCommit(false);
        renterDao = RenterDao.getInstance();
    }

    @Test
    void testAddAndGetRenterById() throws SQLException, IOException {
        Renter renter = new Renter(1000, "Test address", "Test name");

        renterDao.addRenter(conn, renter);
        Renter fetched = renterDao.getRenterById(conn, 1000);

        assertNotNull(fetched);
        assertEquals(fetched.getRenterNo(), 1000);
    }

    @Test
    void testGetAllRenters() throws SQLException, IOException {
        List<Renter> renters = renterDao.getAllRenters(conn);

        assertNotNull(renters);
        assertTrue(renters.size() > 0);
    }

    @Test
    void testUpdateRenter() throws SQLException, IOException {
        Renter renter = new Renter(1001, "Initial test address", "Initial name");
        renterDao.addRenter(conn, renter);

        renter.setAddress("Updated test address");
        renter.setName("Updated test name");
        renterDao.updateRenter(conn, renter);

        Renter fetched = renterDao.getRenterById(conn, 1001);

        assertEquals(fetched.getAddress(), renter.getAddress());
        assertEquals(fetched.getName(), renter.getName());
    }

    @Test
    void testDeleteRenter() throws SQLException, IOException {
        Renter renter = new Renter(1002, "Test address", "Test name");
        renterDao.addRenter(conn, renter);

        renterDao.deleteRenter(conn, 1002);
        Renter fetched = renterDao.getRenterById(conn, 1002);

        assertNull(fetched);
    }
    
    @AfterAll
    static void cleanup() throws SQLException, IOException{
        conn.rollback();
    }
}
