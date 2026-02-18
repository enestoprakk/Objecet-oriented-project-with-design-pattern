// VoyageList.java (auto-generated placeholder)
package service;

import model.Voyage;

import java.util.ArrayList;
import java.util.List;

public class VoyageList {
    private final List<Voyage> voyages = new ArrayList<>();

    public void addVoyage(Voyage voyage) {
        voyages.add(voyage);
        System.out.println("✅ Sefer eklendi: " + voyage.getSummary());
    }

    public void removeVoyage(int index) {
        if (index >= 0 && index < voyages.size()) {
            Voyage v = voyages.remove(index);
            System.out.println("❌ Sefer silindi: " + v.getSummary());
        } else {
            System.out.println("Geçersiz indeks.");
        }
    }

    public void listVoyages() {
        for (int i = 0; i < voyages.size(); i++) {
            System.out.println((i + 1) + ". " + voyages.get(i).getSummary());
        }
    }

    public List<Voyage> getVoyages() {
        return voyages;
    }
}
