package com.soloma.dao;


import com.soloma.db.DatabaseConnection;
import com.soloma.model.Agreement;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.sql.Connection;
import java.util.List;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

public class AgreementDaoTest {
    private static AgreementDao agreementDao;
    private static Connection conn;

    @BeforeAll
    static void setup() throws SQLException, IOException{
        conn = DatabaseConnection.getConnection();
        conn.setAutoCommit(false);
        agreementDao = AgreementDao.getInstance();
    }

    @Test
    void testAddAndGetAgreementById() throws SQLException, IOException {
        Agreement agreement = new Agreement(
            20000, 
            LocalDate.of(2000, 9, 14),
            LocalDate.of(2000, 10, 14),
            11,
            12);

        agreementDao.addAgreement(conn, agreement);
        Agreement fetched = agreementDao.getAgreementById(conn, 20000);

        assertNotNull(fetched);
        assertEquals(fetched.getAgreementNo(), 20000);
    }

    @Test
    void testGetAllAgreements() throws SQLException, IOException {
        List<Agreement> agreements = agreementDao.getAllAgreements(conn);

        assertNotNull(agreements);
        assertTrue(agreements.size() > 0);
    }

    @Test
    void testUpdateAgreement() throws SQLException, IOException {
        Agreement agreement = new Agreement(
            20001,
            LocalDate.of(2000, 9, 14),
            LocalDate.of(2000, 10, 14),
            12,
            12);
        agreementDao.addAgreement(conn, agreement);

        agreement.setDateEnd(LocalDate.of(2000, 10, 21));
        agreement.setDateStart(LocalDate.of(2000, 9, 21));
        agreementDao.updateAgreement(conn, agreement);

        Agreement fetched = agreementDao.getAgreementById(conn, 20001);

        assertEquals(fetched.getDateStart(), agreement.getDateStart());
        assertEquals(fetched.getDateEnd(), agreement.getDateEnd());
    }

    @Test
    void testDeleteRenter() throws SQLException, IOException {
        Agreement agreement = new Agreement(
            20002, 
            LocalDate.of(2000, 9, 14),
            LocalDate.of(2000, 10, 14),
            13,
            12);        
        agreementDao.addAgreement(conn, agreement);

        agreementDao.deleteAgreement(conn, 20002);
        Agreement fetched = agreementDao.getAgreementById(conn, 20002);

        assertNull(fetched);
    }
    
    @AfterAll
    static void cleanup() throws SQLException, IOException{
        conn.rollback();
    }
}
