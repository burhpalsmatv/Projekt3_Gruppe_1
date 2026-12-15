package dk.ek.projekt3_gruppe_1.controller;

import dk.ek.projekt3_gruppe_1.model.*;
import dk.ek.projekt3_gruppe_1.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;


@Controller
public class ConditionReportController {

    @Autowired
    private ConditionReportService conditionReportService;

    @Autowired
    private CarService carService;

    @Autowired
    private ClientService clientService;

    @Autowired
    private CarDamageService carDamageService;

    @Autowired
    private DamageService damageService;

    // Create
    @PostMapping("/postCreateConditionReport")
    public String postCreateConditionReport(@ModelAttribute ConditionReport conditionReport,

                                            @RequestParam(value = "listOfAddedDamagesById", required = false) List<Integer> listOfAddedDamagesById,
                                            @RequestParam(value = "comment", required = false) String comment) {
                                            // TODO "String comment should be a "List<String> listOfComments" for future development

        conditionReport.setInspectionDate(LocalDate.now());

        if (listOfAddedDamagesById == null || listOfAddedDamagesById.isEmpty()) {
            conditionReport.setCompletionDate(LocalDate.now());
        }

        int generatedConditionReportId = conditionReportService.createConditionReport(conditionReport);

        if (listOfAddedDamagesById != null && !listOfAddedDamagesById.isEmpty()) {
            carDamageService.addDamagesToConditionReport(conditionReport.getVin(), generatedConditionReportId, listOfAddedDamagesById, comment, true);
        }

        return "redirect:/showAllConditionReports";
    }

    @PostMapping("/postCreateConditionReportFDM")
    public String postCreateConditionReportFDM(@ModelAttribute ConditionReport conditionReport,

                                               @RequestParam(value = "listOfAddedDamagesById", required = false) List<Integer> listOfAddedDamagesById,
                                               @RequestParam(value = "comment", required = false) String comment) {
                                                // TODO "String comment should be a "List<String> listOfComments" for future development

        if (listOfAddedDamagesById == null || listOfAddedDamagesById.isEmpty()) {
            conditionReport.setCompletionDate(LocalDate.now());
        }

        int generatedConditionReportId = conditionReportService.createConditionReport(conditionReport);

        if (listOfAddedDamagesById != null && !listOfAddedDamagesById.isEmpty()) {
            carDamageService.addDamagesToConditionReport(conditionReport.getVin(), generatedConditionReportId, listOfAddedDamagesById, comment, true);
        }

        return "redirect:/showAllConditionReports";
    }



    // Read
    @GetMapping("/getCreateConditionReport")
    public String getCreateConditionReport(
            @RequestParam("vin") int vin,
            Model model) {

        model.addAttribute("vin", vin);
        model.addAttribute("clientList", clientService.getClients("all"));
        model.addAttribute("damageList", damageService.getDamages());

        return "conditionReport/createConditionReport";
    }

    @GetMapping("/getCreateConditionReportFDM")
    public String getCreateConditionReportFDM(Model model) {

        model.addAttribute("clientList", clientService.getClients("all"));
        model.addAttribute("damageList", damageService.getDamages());

        return "conditionReport/createConditionReportFDM";
    }

    @GetMapping("/showAllConditionReports")
    public String showAllConditionReports(Model model) {

        model.addAttribute("reports", conditionReportService.getAllConditionReports());
        model.addAttribute("carList", carService.getCars("all"));
        model.addAttribute("module", "showAllConditionReports");
        return "conditionReport/showAllConditionReports";
    }


    @GetMapping("/showConditionReport")
    public String showConditionReport(
            @RequestParam int conditionReportId,
            Model model
    ) {

        ConditionReport conditionReport =
                conditionReportService.getConditionReportById(conditionReportId);

        Car connectedCar =
                conditionReportService.getConnectedCarOnConditionReport(conditionReport);

        Client connectedClient =
                conditionReportService.getConnectedClientOnConditionReport(conditionReport);

        User connectedUser =
                conditionReportService.getConnectedUserOnConditionReport(conditionReport);

        List<Damage> damagesOnConditionReport =
                carDamageService.getDamagesOnConditionReport(conditionReport);

        String customDamageComment =
                carDamageService.getCommentOnCarDamage(connectedCar, conditionReport, 1);

        model.addAttribute("conditionReport", conditionReport);
        model.addAttribute("conditionReportConnectedVehicle", connectedCar);
        model.addAttribute("conditionReportConnectedClient", connectedClient);
        model.addAttribute("conditionReportConnectedUser", connectedUser);
        model.addAttribute("damagesOnConditionReport", damagesOnConditionReport);
        model.addAttribute("customDamageComment", customDamageComment);

        return "conditionReport/showConditionReport";
    }



    // Update
    @PostMapping("/showConditionReport")
    public String postShowConditionReport(
            @RequestParam int conditionReportId,
            @RequestParam LocalDate completionDate) {

        ConditionReport conditionReport =
                conditionReportService.getConditionReportById(conditionReportId);

        carDamageService.deactiveAllDamagesOnConditionReport(conditionReport);
        conditionReportService.updateCompletionDate(conditionReportId, completionDate);

        return "redirect:/showConditionReport?conditionReportId=" + conditionReportId;
    }

    @GetMapping("/editConditionReport")
    public String editConditionReport(
            @RequestParam int conditionReportId,
            Model model) {

        ConditionReport conditionReport =
                conditionReportService.getConditionReportById(conditionReportId);

        model.addAttribute("conditionReport", conditionReport);

        return "conditionReport/editConditionReport";
    }

    @PostMapping("/postUpdateConditionReport")
    public String postUpdateConditionReport(
            @RequestParam int conditionReportId,
            @RequestParam LocalDate inspectionDate,
            @RequestParam(required = false) LocalDate completionDate) {

        ConditionReport conditionReport =
                conditionReportService.getConditionReportById(conditionReportId);

        conditionReport.setInspectionDate(inspectionDate);
        conditionReport.setCompletionDate(completionDate);

        conditionReportService.updateConditionReport(conditionReport);

        return "redirect:/showConditionReport?conditionReportId=" + conditionReportId;
    }

    // Delete

}
