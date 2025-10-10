package com.soloma.dao;

import org.junit.jupiter.api.Test;
import java.sql.Connection;
import java.sql.SQLException;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class DatabaseConnectionTest {

    @Test
    void getConnection_shouldCreateConnection() throws IOException, SQLException {
        Connection conn = DatabaseConnection.getConnection();
        assertNotNull(conn, "Connection is null");
        conn.close();
    }
}