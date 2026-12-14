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
    public void editDamage(int damageId, String title) {

        damageRepo.updateDamageType(damageId, title);

    }

    // Delete
    public void deleteDamage(int damageId) {
        damageRepo.deleteDamage(damageId);
    }
}
