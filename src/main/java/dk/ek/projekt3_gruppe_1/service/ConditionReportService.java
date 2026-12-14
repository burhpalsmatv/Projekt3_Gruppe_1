package dk.ek.projekt3_gruppe_1.service;

import dk.ek.projekt3_gruppe_1.model.*;
import dk.ek.projekt3_gruppe_1.repo.ConditionReportRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ConditionReportService {

    @Autowired
    private ConditionReportRepo conditionReportRepo;

    @Autowired
    private CarService carService;

    @Autowired
    private ClientService clientService;

    @Autowired
    private UserService userService;

    // Create
    public int createConditionReport (ConditionReport conditionReport) {
        return conditionReportRepo.saveConditionReport(conditionReport);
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
        return carService.getCarByID(conditionReport.getVin());
    }

    public Car getConnectedCarByConditionReportId(int conditionReportId) {
        int connectedCarVin = getConnectedCarOnConditionReport(getConditionReportById(conditionReportId)).getVin();
        return carService.getCarByID(connectedCarVin);
    }

    public Client getConnectedClientOnConditionReport(ConditionReport conditionReport) {
        return clientService.getClientById(conditionReport.getClientId());
    }

    public User getConnectedUserOnConditionReport(ConditionReport conditionReport) {
        return userService.getUserByID(conditionReport.getUserId());
    }
    // Slå de her metoder sammen senere?

    // Update

    public void updateCompletionDate(int conditionReportId, LocalDate completionDate) {
        conditionReportRepo.updateCompletionDate(conditionReportId, completionDate);
    }

    public void updateConditionReport(ConditionReport conditionReport) {
        conditionReportRepo.updateConditionReport(conditionReport);
    }

    // Delete

}
