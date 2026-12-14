package dk.ek.projekt3_gruppe_1.service;

import dk.ek.projekt3_gruppe_1.model.Damage;
import dk.ek.projekt3_gruppe_1.repo.DamageRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DamageService {

    @Autowired
    private DamageRepo damageRepo;

    // Create
    public boolean createDamage(Damage damage) {
        if (0 < damage.getPrice() && damage.getPrice() < 999999) {
            damageRepo.saveDamage(damage);
            return true;

        } else {
            return false;
        }
    }
    
    // Read
    public List<Damage> getDamages() {
        return damageRepo.getDamages();
    }

    public Damage getDamageById(int damageId) {
        return damageRepo.getDamageById(damageId);
    }

    // Update
    public boolean editDamage(int damageId, String title, double price) {

        // Valigering af pris. Kan ikke være minus eller et super højt tal (999999)
        // Håndterer pris forskel før den laver edit. Returnerer boolean, så booleanen kan bruges som svar på om validering er rigtig.
        if (0 < price && price < 999999) {
            damageRepo.updateDamageType(damageId, title, price);
            return true;
        }

        return false;
    }

    // Delete
    public void deleteDamage(int damageId) {
        damageRepo.deleteDamage(damageId);
    }
}
