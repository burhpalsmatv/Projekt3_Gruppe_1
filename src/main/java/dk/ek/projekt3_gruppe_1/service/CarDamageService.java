package dk.ek.projekt3_gruppe_1.service;

import dk.ek.projekt3_gruppe_1.model.CarDamage;
import dk.ek.projekt3_gruppe_1.model.Damage;
import dk.ek.projekt3_gruppe_1.repo.CarDamageRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarDamageService {

    @Autowired
    CarDamageRepo carDamageRepo;

    @Autowired
    CarService carService;

    // Create
    public void createCarDamage(CarDamage carDamage) {
        carDamageRepo.saveCarDamage(carDamage);
    }

    public void addDamagesToConditionReport(int vin, int conditionReportId, List<Integer> addedDamagesById, String comments, boolean active) {

        for (Integer damageId : addedDamagesById) {

            String comment = "";

            if (damageId == 6) {
                comment = comments;
            }

            createCarDamage(new CarDamage(vin, conditionReportId, damageId, comment, active));
        }

        carService.setDamagedStatus(carDamageRepo.hasDamages(vin), vin);
    }

    // Read
    public List<Damage> getDamagesOnConditionReport(int conditionReportId) {
        return carDamageRepo.getDamagesOnConditionReport(conditionReportId);
    }

    public List<CarDamage> getCarDamagesByVin(int vin) {
        return carDamageRepo.getCarDamagesByVin(vin);
    }

    public void deactivateCarDamage(int vin, int conditionReportId, int damageId) {

        carDamageRepo.deactivateCarDamage(vin, conditionReportId, damageId);

        //Set damage status on car to false depending on if car has any active cardamages
        carService.setDamagedStatus(carDamageRepo.hasDamages(vin), vin);
    }

    public List<String> getCommentsOnDamages(int damageId) {
        return carDamageRepo.getCommentsOnDamages(damageId);
    }

    // Lav til en liste return senere istedet for enkelt String
    public String getCommentOnCarDamage(int vin, int conditionReportId, int damageId) {
        return carDamageRepo.getCommentOnCarDamage(vin, conditionReportId, damageId);
    }

    // Update

    // Delete

}
