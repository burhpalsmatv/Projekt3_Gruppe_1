package dk.ek.projekt3_gruppe_1.service;

import dk.ek.projekt3_gruppe_1.model.Car;
import dk.ek.projekt3_gruppe_1.model.Client;
import dk.ek.projekt3_gruppe_1.model.ConditionReport;
import dk.ek.projekt3_gruppe_1.model.User;
import dk.ek.projekt3_gruppe_1.repo.ConditionReportRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConditionReportService {

    @Autowired
    ConditionReportRepo conditionReportRepo;

    @Autowired
    CarService carService;

    @Autowired
    ClientService clientService;

    @Autowired
    UserService userService;

    // Create
    public void createConditionReport (ConditionReport conditionReport) {
        conditionReportRepo.saveConditionReport(conditionReport);
    }

    public void createConditionReportFDM(int clientId, int userId, int vehicleNo, int vin) {
        ConditionReport conditionReport = new ConditionReport(clientId, userId, vehicleNo, vin, true);
        conditionReportRepo.saveConditionReport(conditionReport);
    }

    // Read
    public List<ConditionReport> getAllConditionReports() {
        return conditionReportRepo.getAllConditionReports();
    }

    public ConditionReport getConditionReportById(int conditionReportId) {
        return conditionReportRepo.getConditionReportById(conditionReportId);
    }

    // Slå de her metoder sammen senere?
    public Car getConnectedCarOnConditionReport(ConditionReport conditionReport) {
        return carService.getCarByID(conditionReport.getVehicleNo());
    }

    public Client getConnectedClientOnConditionReport(ConditionReport conditionReport) {
        return clientService.getClientById(conditionReport.getClientId());
    }

    public User getConnectedUserOnConditionReport(ConditionReport conditionReport) {
        return userService.getUserByID(conditionReport.getUserId());
    }
    // Slå de her metoder sammen senere?

    // Update
    public void editConditionReport() {}

    // Delete
    public void deleteConditionReport() {}

}
