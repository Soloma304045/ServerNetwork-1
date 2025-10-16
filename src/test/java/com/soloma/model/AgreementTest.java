package com.soloma.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.time.LocalDate;

public class AgreementTest {

    @Test
    void constructor_shouldCreateAgreement_whenValidData() {
        Agreement agreement = new Agreement(14, LocalDate.of(2025, 9, 14), LocalDate.of(2025, 10, 14), 12, 11);

        assertEquals(agreement.getAgreementNo(), 14);
        assertEquals(agreement.getDateStart(), LocalDate.of(2025, 9, 14));
        assertEquals(agreement.getDateEnd(), LocalDate.of(2025, 10, 14));
        assertEquals(agreement.getRoomId(), 12);
        assertEquals(agreement.getRenterId(), 11);
    }

    @Test
    void setAgreementNo_shouldThrow_whenNegative() {
        assertThrows(IllegalArgumentException.class, () -> new Agreement(
            -1, 
            LocalDate.of(2025, 9, 14), 
            LocalDate.of(2025, 10, 14), 
            12, 
            11));
    }

    @Test
    void setDateStart_shouldThrow_whenAfterDateEnd() {
        Agreement agreement = new Agreement(
            14, 
            LocalDate.of(2025, 9, 14), 
            LocalDate.of(2025, 10, 14), 
            12, 
            11);
        
        assertThrows(IllegalArgumentException.class, () -> agreement.setDateStart(LocalDate.of(2025, 11, 14)));
    }

    @Test
    void setDateEnd_shouldThrow_whenBeforeDateStart() {
        assertThrows(IllegalArgumentException.class, () -> new Agreement(
            14, 
            LocalDate.of(2025, 9, 14), 
            LocalDate.of(2025, 8, 14), 
            12, 
            11));
    }

    @Test
    void setRoomNo_shouldThrow_whenNegative() {
        assertThrows(IllegalArgumentException.class, () -> new Agreement(
            14, 
            LocalDate.of(2025, 9, 14), 
            LocalDate.of(2025, 10, 14), 
            -1, 
            11));
    }

    @Test
    void setRenterNo_shouldThrow_whenNegative() {
        assertThrows(IllegalArgumentException.class, () -> new Agreement(
            14, 
            LocalDate.of(2025, 9, 14), 
            LocalDate.of(2025, 10, 14), 
            12, 
            -1));
    }
}