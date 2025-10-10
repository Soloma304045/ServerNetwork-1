package com.soloma.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class RenterTest {

    @Test
    void constructor_shouldCreateRenter_whenValidData() {
        Renter renter = new Renter(14, "Test address", "Test name");

        assertEquals(renter.getRenterNo(), 14);
        assertEquals(renter.getAddress(), "Test address");
        assertEquals(renter.getName(), "Test name");
    }

    @Test
    void setRenterNo_shouldThrow_whenNegative() {
        assertThrows(IllegalArgumentException.class, () -> new Renter(-1, "Test address", "Test name"));
    }
}