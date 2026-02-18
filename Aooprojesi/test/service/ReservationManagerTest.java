package service;

import model.User;
import model.Voyage;
import model.BusVoyage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class ReservationManagerTest {

    private ReservationManager manager;
    private User user;
    private Voyage voyage;

    @BeforeEach
    public void setUp() {
        manager = new ReservationManager();
        user = new User("u001", "Test User", "test@example.com", "1234", false);
        voyage = new BusVoyage("İzmir", "Ankara", LocalDateTime.of(2025, 6, 25, 15, 0));
    }

    @Test
    public void testReserveSeat_valid() {
        boolean result = manager.reserveSeat(user, voyage, 3);
        assertTrue(result, "Geçerli koltuk için rezervasyon yapılabilmeli");
    }

    @Test
    public void testReserveSeat_duplicate() {
        manager.reserveSeat(user, voyage, 4);
        boolean result = manager.reserveSeat(user, voyage, 4);
        assertFalse(result, "Aynı koltuk ikinci kez rezerve edilememeli");
    }

    @Test
    public void testCancelReservation_existing() {
        manager.reserveSeat(user, voyage, 5);
        boolean result = manager.cancelReservation(user, voyage, 5);
        assertTrue(result, "Var olan rezervasyon iptal edilebilmeli");
    }

    @Test
    public void testCancelReservation_nonexistent() {
        boolean result = manager.cancelReservation(user, voyage, 6);
        assertFalse(result, "Olmayan rezervasyon iptal edilememeli");
    }

    @Test
    public void testReserveSeat_invalidSeat() {
        boolean result = manager.reserveSeat(user, voyage, -1);
        assertFalse(result, "Geçersiz koltuk numarası reddedilmeli");
    }
}
