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
                                            @RequestParam(value = "comment", required = false) String listOfComments) { // Gør til en List af String senere så man kan add flere custom skader.
        // Lige nu kan man kun oprette én custom skade

        /* if (isFDM) {
            int generatedConditionReportId = conditionReportService.createConditionReport(conditionReport, isFDM);
            carDamageService.addDamagesToConditionReport(conditionReport.getVehicleNo(), generatedConditionReportId, listOfAddedDamagesById, listOfComments);
        } else { */

        conditionReport.setInspectionDate(LocalDate.now());

        if (listOfAddedDamagesById == null || listOfAddedDamagesById.isEmpty()) {
            conditionReport.setCompletionDate(LocalDate.now());
        }

        int generatedConditionReportId = conditionReportService.createConditionReport(conditionReport);

        if (listOfAddedDamagesById != null && !listOfAddedDamagesById.isEmpty())
            carDamageService.addDamagesToConditionReport(conditionReport.getVin(), generatedConditionReportId, listOfAddedDamagesById, listOfComments, true);
        return "redirect:/showAllConditionReports";
    }

    @PostMapping("/postCreateConditionReportFDM")
    public String postCreateConditionReportFDM(@ModelAttribute ConditionReport conditionReport,

                                               @RequestParam(value = "listOfAddedDamagesById") List<Integer> listOfAddedDamagesById,
                                               @RequestParam(value = "comment", required = false) String listOfComments, // Gør til en List af String senere så man kan add flere custom skader.
                                               @RequestParam(value = "inspectionDate") LocalDate inspectionDate) { // Useless måske?
        // Lige nu kan man kun oprette én custom skade) {

        conditionReport.setFDM(true); // hardcoding is bad
        conditionReport.setInspectionDate(inspectionDate);

        int generatedConditionReportId = conditionReportService.createConditionReport(conditionReport);
        carDamageService.addDamagesToConditionReport(conditionReport.getVin(), generatedConditionReportId, listOfAddedDamagesById, listOfComments, true);
        System.out.println("it worked");

        return "redirect:/showAllConditionReports";
    }

    // Read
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

        Car connectedCar =
                conditionReportService.getConnectedCarOnConditionReport(conditionReportService.getConditionReportById(conditionReportId));

        Client connectedClient =
                conditionReportService.getConnectedClientOnConditionReport(conditionReportService.getConditionReportById(conditionReportId));

        User connectedUser =
                conditionReportService.getConnectedUserOnConditionReport(conditionReportService.getConditionReportById(conditionReportId));

        List<Damage> damagesOnConditionReport = carDamageService.getDamagesOnConditionReport(conditionReportId);

        model.addAttribute("conditionReport", conditionReportService.getConditionReportById(conditionReportId));
        model.addAttribute("conditionReportConnectedVehicle", connectedCar);
        model.addAttribute("conditionReportConnectedClient", connectedClient);
        model.addAttribute("conditionReportConnectedUser", connectedUser);
        model.addAttribute("damagesOnConditionReport", damagesOnConditionReport);
        model.addAttribute("customDamageComment", carDamageService.getCommentOnCarDamage(
                        conditionReportService.getConnectedCarOnConditionReport(conditionReportService.getConditionReportById(conditionReportId)).getVin(),
                        conditionReportId, // ConditionReportId
                        1) // damageId
                // Good luck to whoever is cleaning ts up.
        );

        return "conditionReport/showConditionReport";
    }


    @GetMapping("/conditionReport/{id}")
    public String getConditionReportById(
            @RequestParam int conditionReportId,
            Model model) {

        ConditionReport conditionReport = conditionReportService.getConditionReportById(conditionReportId);

        if (conditionReport == null) {
            return "redirect:/conditionReport";
        }
        model.addAttribute("conditionReport", conditionReport);

        return "conditionReport/showConditionReport";
    }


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

        model.addAttribute("vehicleList", carService.getCars("all"));
        model.addAttribute("clientList", clientService.getClients("all"));
        model.addAttribute("damageList", damageService.getDamages());

        return "conditionReport/createConditionReportFDM";
    }

    // Update
    @PostMapping("/showConditionReport")
    public String postShowConditionReport(
            @RequestParam int conditionReportId,
            @RequestParam LocalDate completionDate) {

        carDamageService.deactiveAllDamagesOnConditionReport(conditionReportId);
        conditionReportService.updateCompletionDate(conditionReportId, completionDate);

        return "redirect:/showConditionReport?conditionReportId=" + conditionReportId;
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

    @GetMapping("/editConditionReport")
    public String editConditionReport(
            @RequestParam int conditionReportId,
            Model model) {

        ConditionReport conditionReport =
                conditionReportService.getConditionReportById(conditionReportId);

        model.addAttribute("conditionReport", conditionReport);

        return "conditionReport/editConditionReport";
    }

    // Delete

}
