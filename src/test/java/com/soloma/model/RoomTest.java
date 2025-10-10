package com.soloma.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class RoomTest {

    @Test
    void constructor_shouldCreateRoom_whenValidData() {
        Room room = new Room(14, "Test address", 24, 244.50);

        assertEquals(room.getRoomNo(), 14);
        assertEquals(room.getAddress(), "Test address");
        assertEquals(room.getSquare(), 24);
        assertEquals(room.getPrice(), 244.50);
    }

    @Test
    void setRoomNo_shouldThrow_whenNegative() {
        assertThrows(IllegalArgumentException.class, () -> new Room(-1, "Test address", 24, 244.50));
    }

    @Test
    void setSquare_shouldThrow_whenNegative() {
        assertThrows(IllegalArgumentException.class, () -> new Room(14, "Test address", -1, 244.50));
    }

    @Test
    void setPrice_shouldThrow_whenNegative() {
        assertThrows(IllegalArgumentException.class, () -> new Room(14, "Test address", 24, -2.50));
    }
}