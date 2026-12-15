package dk.ek.projekt3_gruppe_1.controller;

import dk.ek.projekt3_gruppe_1.model.Damage;
import dk.ek.projekt3_gruppe_1.service.CarDamageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class CarDamageController {

    @Autowired
    private CarDamageService carDamageService;

    // Create
    @PostMapping("/addDamages")
    public String addDamagesToCar(@RequestParam int vin,
                                  @RequestParam int conditionReportId,
                                  @RequestParam List<Integer> listOfAddedDamagesById,
                                  @RequestParam String comment) {
                                // TODO "String comment should be a "List<String> listOfComments" for future development


        carDamageService.addDamagesToConditionReport(vin, conditionReportId, listOfAddedDamagesById, comment, true);
        return "redirect:/conditionReport";
    }


    // Read

    // Update

    // Delete
}
