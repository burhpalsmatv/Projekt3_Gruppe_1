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

    // Create
    public void createCarDamage(CarDamage carDamage) {
        carDamageRepo.saveCarDamage(carDamage);
    }

    // Read
    public List<Damage> getDamagesOnVehicle(int vehicleNo) {
        return carDamageRepo.getDamagesOnVehicle(vehicleNo);
    }

    public List<Damage> getDamagesOnConditionReport(int conditionReportId) {
        return carDamageRepo.getDamagesOnConditionReport(conditionReportId);
    }

    public List<String> getCommentsOnDamages(int damageId) {
        return carDamageRepo.getCommentsOnDamages(damageId);
    }

    // Update

    // Delete

}
