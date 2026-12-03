package dk.ek.projekt3_gruppe_1.service;

import dk.ek.projekt3_gruppe_1.model.ConditionReport;
import dk.ek.projekt3_gruppe_1.repo.ConditionReportRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConditionReportService {

    @Autowired
    ConditionReportRepo conditionReportRepo;


    // Create
    public void createConditionReport (ConditionReport conditionReport) {
        conditionReportRepo.saveConditionReport(conditionReport);
    }



    // Read
    public List<ConditionReport> getAllConditionReports() {
        return conditionReportRepo.getAllConditionReports();
    }

    public ConditionReport getConditionReportById(int conditionReportId) {
        return conditionReportRepo.getConditionReportById(conditionReportId);
    }

    // Update
    public void editConditionReport() {}

    // Delete
    public void deleteConditionReport() {}


}
