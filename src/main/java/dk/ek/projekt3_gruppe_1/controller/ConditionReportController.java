package dk.ek.projekt3_gruppe_1.controller;

import com.sun.source.tree.BreakTree;
import dk.ek.projekt3_gruppe_1.service.CarService;
import dk.ek.projekt3_gruppe_1.service.ClientService;
import dk.ek.projekt3_gruppe_1.service.ConditionReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;



@Controller
public class ConditionReportController {

    @Autowired
    ConditionReportService conditionReportService;

    @Autowired
    CarService carService;

    @Autowired
    private ClientService clientService;

    // Hvis Emma ser dem her i Merge conflict, så bare fjern de her metoder og erstat med dine egne
    @GetMapping ("/conditionReport")
    public String showConditionReports(Model model) {

        model.addAttribute("reports", conditionReportService.getAllConditionReports());
        model.addAttribute("carList", carService.getCars("all"));
        return "conditionReport";
    }

    @GetMapping ("/showConditionReport")
    public String showConditionReport(
            @RequestParam int conditionReportId,
            Model model
    ) {
        model.addAttribute("conditionReport", conditionReportService.getConditionReportById(conditionReportId));
        return "showConditionReport";
    }
    // Hvis Emma ser dem her i Merge conflict, så bare fjern de her metoder og erstat med dine egne


    @GetMapping("/getCreateConditionReport")
    public String getCreateConditionReport(@RequestParam("vehicleNo") int vehicleNo, Model model) {

        model.addAttribute("vehicleNo", vehicleNo);
        model.addAttribute("clientList", clientService.getAllClients());

        return "createConditionReport";
    }

    @PostMapping("/postCreateConditionReport")
    public String postCreateConditionReport(@RequestParam("clientId") int clientId ,@RequestParam("userId") int userId, @RequestParam("vehicleNo") int vehicleNo,@RequestParam("vin") int vin) {

        conditionReportService.createConditionReport(clientId, userId, vehicleNo, vin);

        return "redirect:/conditionReport";
    }

}
