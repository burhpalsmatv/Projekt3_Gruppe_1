package dk.ek.projekt3_gruppe_1.service;

import dk.ek.projekt3_gruppe_1.model.Car;
import dk.ek.projekt3_gruppe_1.model.CarDamage;
import dk.ek.projekt3_gruppe_1.model.ConditionReport;
import dk.ek.projekt3_gruppe_1.model.Damage;
import dk.ek.projekt3_gruppe_1.repo.CarDamageRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarDamageService {

    @Autowired
    private CarDamageRepo carDamageRepo;

    @Autowired
    private CarService carService;

    @Autowired
    private ConditionReportService conditionReportService;

    // Create
    public void createCarDamage(CarDamage carDamage) {
        carDamageRepo.saveCarDamage(carDamage);
    }

    public void addDamagesToConditionReport(int vin, int conditionReportId, List<Integer> addedDamagesById, String comments, boolean active) {
        // "String comments" should be a list "List<String>" for future development

        if (addedDamagesById == null || addedDamagesById.isEmpty()) {
            return;
        }

        for (Integer damageId : addedDamagesById) {

            String comment = "";

            if (damageId == 1) {
                comment = comments;
            }

            createCarDamage(new CarDamage(vin, conditionReportId, damageId, comment, active));
        }

        carService.setDamagedStatus(carDamageRepo.hasDamages(vin), vin);
    }

    // Read
    public List<Damage> getDamagesOnConditionReport(ConditionReport conditionReport) {
        return carDamageRepo.getDamagesOnConditionReport(conditionReport);
    }

    public List<CarDamage> getCarDamagesByVin(int vin) {
        return carDamageRepo.getCarDamagesByVin(vin);
    }

    public List<String> getCommentsOnDamages(int damageId) {
        return carDamageRepo.getCommentsOnDamages(damageId);
    }

    public String getCommentOnCarDamage(Car car, ConditionReport conditionReport, int damageId) {
        return carDamageRepo.getCommentOnCarDamage(car, conditionReport, damageId);
    }

    // Update
    public void deactivateCarDamage(int vin, int conditionReportId, int damageId) {

        carDamageRepo.deactivateCarDamage(vin, conditionReportId, damageId);

        //Set damage status on car to false depending on if car has any active cardamages
        carService.setDamagedStatus(carDamageRepo.hasDamages(vin), vin);
    }

    public void deactiveAllDamagesOnConditionReport(ConditionReport conditionReport) {

        carDamageRepo.deactiveAllDamagesOnConditionReport(conditionReport);

        int connectedCarVIN =
                conditionReportService.getConnectedCarOnConditionReport(conditionReport).getVin();

        //Set damage status on car to false depending on if car has any active cardamages
        carService.setDamagedStatus(carDamageRepo.hasDamages(connectedCarVIN), connectedCarVIN);


    }

    // Delete

}
