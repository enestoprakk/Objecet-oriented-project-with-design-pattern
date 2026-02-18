package service;

import model.BusVoyage;
import model.Voyage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class VoyageListTest {

    private VoyageList voyageList;
    private Voyage voyage1;
    private Voyage voyage2;

    @BeforeEach
    public void setUp() {
        voyageList = new VoyageList();
        voyage1 = new BusVoyage("İstanbul", "İzmir", LocalDateTime.of(2025, 6, 25, 10, 0));
        voyage2 = new BusVoyage("Ankara", "Antalya", LocalDateTime.of(2025, 6, 26, 14, 30));
    }

    @Test
    public void testAddVoyage() {
        voyageList.addVoyage(voyage1);
        voyageList.addVoyage(voyage2);
        List<Voyage> voyages = voyageList.getVoyages();
        assertEquals(2, voyages.size());
        assertEquals(voyage1, voyages.get(0));
        assertEquals(voyage2, voyages.get(1));
    }

    @Test
    public void testRemoveVoyage_validIndex() {
        voyageList.addVoyage(voyage1);
        voyageList.addVoyage(voyage2);
        voyageList.removeVoyage(0);
        List<Voyage> voyages = voyageList.getVoyages();
        assertEquals(1, voyages.size());
        assertEquals(voyage2, voyages.get(0));
    }

    @Test
    public void testRemoveVoyage_invalidIndex() {
        voyageList.addVoyage(voyage1);
        voyageList.removeVoyage(5); // geçersiz index
        List<Voyage> voyages = voyageList.getVoyages();
        assertEquals(1, voyages.size(), "Geçersiz index silme işlemi yapmamalı");
    }
}
