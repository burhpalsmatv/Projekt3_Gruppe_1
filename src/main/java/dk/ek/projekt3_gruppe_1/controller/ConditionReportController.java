package dk.ek.projekt3_gruppe_1.controller;

import dk.ek.projekt3_gruppe_1.model.Car;
import dk.ek.projekt3_gruppe_1.model.Client;
import dk.ek.projekt3_gruppe_1.model.ConditionReport;
import dk.ek.projekt3_gruppe_1.model.User;
import dk.ek.projekt3_gruppe_1.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;


@Controller
public class ConditionReportController {

    @Autowired
    ConditionReportService conditionReportService;

    @Autowired
    CarService carService;

    @Autowired
    private ClientService clientService; // Hvorfor er den her private?

    @Autowired
    InvoiceService invoiceService;

    @Autowired
    CarDamageService carDamageService;

    @Autowired
    DamageService damageService;

    // Create

    @PostMapping("/postCreateConditionReport")
    public String postCreateConditionReport(@ModelAttribute ConditionReport conditionReport,

                                            @RequestParam(value = "listOfAddedDamagesById") List<Integer> listOfAddedDamagesById,
                                            @RequestParam(value = "comment", required = false) String listOfComments) { // Gør til en List af String senere så man kan add flere custom skader.
        // Lige nu kan man kun oprette én custom skade

        /* if (isFDM) {
            int generatedConditionReportId = conditionReportService.createConditionReport(conditionReport, isFDM);
            carDamageService.addDamagesToConditionReport(conditionReport.getVehicleNo(), generatedConditionReportId, listOfAddedDamagesById, listOfComments);
        } else { */
        int generatedConditionReportId = conditionReportService.createConditionReport(conditionReport);
        carDamageService.addDamagesToConditionReport(conditionReport.getVehicleNo(), generatedConditionReportId, listOfAddedDamagesById, listOfComments, true);
        System.out.println("it worked");
        return "redirect:/showAllConditionReports";
    }

    @PostMapping("/postCreateConditionReportFDM")
    public String postCreateConditionReportFDM(@ModelAttribute ConditionReport conditionReport,

                                               @RequestParam(value = "listOfAddedDamagesById") List<Integer> listOfAddedDamagesById,
                                               @RequestParam(value = "comment", required = false) String listOfComments) { // Gør til en List af String senere så man kan add flere custom skader.
        // Lige nu kan man kun oprette én custom skade) {

        conditionReport.setFDM(true); // hardcoding is bad
        int generatedConditionReportId = conditionReportService.createConditionReportFDM(conditionReport);
        carDamageService.addDamagesToConditionReport(conditionReport.getVehicleNo(), generatedConditionReportId, listOfAddedDamagesById, listOfComments, true);
        System.out.println("it worked");

        return "redirect:/showAllConditionReports";
    }

    // Read
    @GetMapping ("/showAllConditionReports")
    public String showAllConditionReports(Model model) {

        model.addAttribute("reports", conditionReportService.getAllConditionReports());
        model.addAttribute("carList", carService.getCars("all"));
        model.addAttribute("invoices", invoiceService.getAllInvoices());
        model.addAttribute("module", "showAllConditionReports");
        return "showAllConditionReports";
    }


    @GetMapping ("/showConditionReport")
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

        model.addAttribute("conditionReport", conditionReportService.getConditionReportById(conditionReportId));
        model.addAttribute("conditionReportConnectedVehicle", connectedCar);
        model.addAttribute("conditionReportConnectedClient", connectedClient);
        model.addAttribute("conditionReportConnectedUser", connectedUser);
        model.addAttribute("damagesOnConditionReport", carDamageService.getDamagesOnConditionReport(conditionReportId));
        model.addAttribute("customDamageComment", carDamageService.getCommentOnCarDamage(
                conditionReportService.getConnectedCarOnConditionReport(conditionReportService.getConditionReportById(conditionReportId)).getVehicleNo(), // vehicleNo
                        conditionReportId, // ConditionReportId
                        6) // damageId

                // Good luck to whoever is cleaning ts up.

        );

        return "showConditionReport";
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

        return "conditionReportDetails";
    }


    @GetMapping("/getCreateConditionReport")
    public String getCreateConditionReport(
            @RequestParam("vehicleNo") int vehicleNo,
            Model model) {

        model.addAttribute("vehicleNo", vehicleNo);
        model.addAttribute("vin", carService.getCarByID(vehicleNo).getVin());
        model.addAttribute("clientList", clientService.getClients("all"));
        model.addAttribute("damageList", damageService.getDamages());

        return "createConditionReport";
    }

    @GetMapping("/getCreateConditionReportFDM")
    public String getCreateConditionReportFDM(@RequestParam("vehicleNo") int vehicleNo,
                                              Model model) {

        model.addAttribute("vehicleNo", vehicleNo);
        model.addAttribute("vin", carService.getCarByID(vehicleNo).getVin());
        model.addAttribute("clientList", clientService.getClients("all"));
        model.addAttribute("damageList", damageService.getDamages());

        return "createConditionReportFDM";
    }

    // Update

    // Delete

}
