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

    public void addDamagesToConditionReport(int vehicleNo, int conditionReportId, List<Integer> addedDamagesById, String comments, boolean active) {

        for (Integer damageId : addedDamagesById) {

            String comment = "";

            if (damageId == 6) {
                comment = comments;
            }

            createCarDamage(new CarDamage(vehicleNo, conditionReportId, damageId, comment, active));
        }

        carService.setDamagedStatus(carDamageRepo.hasDamages(vehicleNo), vehicleNo);
    }

    // Read
    public List<Damage> getDamagesOnConditionReport(int conditionReportId) {
        return carDamageRepo.getDamagesOnConditionReport(conditionReportId);
    }

    public List<CarDamage> getCarDamagesByVehicleNo(int vehicleNo) {
        return carDamageRepo.getCarDamagesByVehicleNo(vehicleNo);
    }

    public void deactivateCarDamage(int vehicleNo, int conditionReportId, int damageId) {

        carDamageRepo.deactivateCarDamage(vehicleNo, conditionReportId, damageId);

        //Set damage status on car to false depending on if car has any active cardamages
        carService.setDamagedStatus(carDamageRepo.hasDamages(vehicleNo), vehicleNo);
    }

    public List<String> getCommentsOnDamages(int damageId) {
        return carDamageRepo.getCommentsOnDamages(damageId);
    }

    // Lav til en liste return senere istedet for enkelt String
    public String getCommentOnCarDamage(int vehicleNo, int conditionReportId, int damageId) {
        return carDamageRepo.getCommentOnCarDamage(vehicleNo, conditionReportId, damageId);
    }

    // Update

    // Delete

}
