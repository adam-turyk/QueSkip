package QueSkip;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;


public class CollectionSlotTest {

    @Test
    void bookingSucceedsWhenSlotHasSpace() {
        LocalDate date = LocalDate.of(2026, 10, 24);
        LocalTime time = LocalTime.of(18,0);
        CollectionSlot slot = new CollectionSlot(date, time, 1);

        assertTrue(slot.bookSpace());
    }

    @Test
    void bookingFailsIfSlotFull() {
        LocalDate date = LocalDate.of(2026, 10, 24);
        LocalTime time = LocalTime.of(18,0);
        CollectionSlot slot = new CollectionSlot(date, time, 1);

        slot.bookSpace();

        assertFalse(slot.bookSpace());
    }

    @Test
    void bookingIncreasesSpacesBooked() {
        LocalDate date = LocalDate.of(2026, 10, 24);
        LocalTime time = LocalTime.of(18,0);
        CollectionSlot slot = new CollectionSlot(date, time, 3);

        slot.bookSpace();
        slot.bookSpace();

        assertEquals(2, slot.getSpacesBooked());
    }
}
