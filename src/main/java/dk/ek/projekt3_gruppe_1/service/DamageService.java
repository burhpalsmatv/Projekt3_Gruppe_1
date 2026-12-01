package dk.ek.projekt3_gruppe_1.service;

import dk.ek.projekt3_gruppe_1.repo.DamageRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DamageService {

    @Autowired
    DamageRepo damageRepo;

    public void editDamage(int damageId, String titel, double price){
        damageRepo.updateDamageType(damageId, titel, price);
    }

    public boolean isValidPrice(double price) {
        return !(price < 0 || price > 999999);
    }
}
