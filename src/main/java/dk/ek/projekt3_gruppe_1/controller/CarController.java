package dk.ek.projekt3_gruppe_1.controller;

import dk.ek.projekt3_gruppe_1.model.Car;
import dk.ek.projekt3_gruppe_1.service.AgreementService;
import dk.ek.projekt3_gruppe_1.service.CarDamageService;
import dk.ek.projekt3_gruppe_1.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CarController {

    @Autowired
    private CarService carService;

    @Autowired
    CarDamageService carDamageService;
    @Autowired
    private AgreementService agreementService;

    // Create
    @PostMapping ("/createCar")
    public String createCar(@ModelAttribute Car car){
        carService.createCar(car);
        return "redirect:/showAllCars";
    // @ModelAttribute Car car bruges fordi en bil indeholder flere oplysninger
    // som vi gerne vil modtage samlet i ét Car-objekt i stedet for at modtage hver oplysning separat.
    }

    // Read
    @GetMapping ("/showAllCars")
    public String showAllCars(Model model){
        model.addAttribute("carList", carService.getCars("all"));
        model.addAttribute("module", "showAllCars");
        return "showAllCars";
        // Model model bruges til at sende informationer fra controller til HTML siden

    }

    //Lav måske en business controller
    @GetMapping ("/business")
    public String showAllActiveAgreements(Model model){
        model.addAttribute("carListUnavailable", carService.getCars("unavailableAndNotDamaged"));
        model.addAttribute("carListAll", carService.getCars(""));
        model.addAttribute("carListAvailable", carService.getCars("available"));
        model.addAttribute("carListUnavailable", carService.getCars("unavailable"));
        model.addAttribute("carListDamaged", carService.getCars("damaged"));

        model.addAttribute("agreementListActive", agreementService.getAgreements("active"));
        model.addAttribute("agreementListNotActive", agreementService.getAgreements("notactive"));

        return "business";
        // Model model bruges til at sende informationer fra controller til HTML siden

    }

    @GetMapping("/showCar")
    public String showCar(
            @RequestParam(required = true) int vin,
            Model model) {

        model.addAttribute("car", carService.getCarByID(vin));
        model.addAttribute("carDamageList", carDamageService.getCarDamagesByVin(vin));
        return "showCar";
    }

    @PostMapping("/deactivateCarDamage")
    public String deactivateCarDamage(@RequestParam int vin,
                                      @RequestParam int conditionReportId,
                                      @RequestParam int damageId) {
        carDamageService.deactivateCarDamage(vin, conditionReportId, damageId);
        return "redirect:/showCar?vin=" + vin;
    }

    @GetMapping("/sortCars")
    public String sortCars(@RequestParam(required = false) String sorter, Model model) {
        if(sorter == null) {
            sorter = "default";
        }

        model.addAttribute("carList", carService.sortedCarsListByDate(sorter));
        model.addAttribute("sorter", sorter);
        return "showAllCars";
    }

    // Update
    @GetMapping("/getEditCar")
    public String editCar(@RequestParam("vin") int vin, @RequestParam("brand") String brand, @RequestParam("model") String model,
                          @RequestParam("color") String color, @RequestParam("steelPrice") float steelPrice,
                          @RequestParam("registryPrice") float registryPrice, @RequestParam("co2Emission") float co2Emission,
                          @RequestParam(value="available", required = false) boolean available, @RequestParam(value="damaged", required = false) boolean damaged, Model car) {

        car.addAttribute("vin", vin);
        car.addAttribute("brand", brand);
        car.addAttribute("model", model);
        car.addAttribute("color", color);
        car.addAttribute("steelPrice", steelPrice);
        car.addAttribute("registryPrice", registryPrice);
        car.addAttribute("co2Emission", co2Emission);
        car.addAttribute("available", available);
        car.addAttribute("damaged", damaged);
        return "editCar";
    }

    @PostMapping ("/editCar")
    public String editCar(@RequestParam("vin") int vin, @RequestParam("brand") String brand, @RequestParam("model") String model,
                          @RequestParam("color") String color, @RequestParam("steelPrice") float steelPrice,
                          @RequestParam("registryPrice") float registryPrice, @RequestParam("co2Emission") float co2Emission,
                          @RequestParam(value="available", required = false) boolean available, @RequestParam(value="damaged", required = false) boolean damaged){
        carService.editCar(vin, brand, model, color, steelPrice, registryPrice, co2Emission, available, damaged);
        return "redirect:/showCar?vin=" + vin;
    }

    // Delete
    @PostMapping ("/deleteCar")
    public String deleteCar(@RequestParam int vin) {
        carService.deleteCar(vin);
        return "redirect:/showAllCars";
    }

    // Sites
    @GetMapping("/damageAndRepair")
    public String showDamageAndRepairPage(
            @RequestParam(required = false) String filter,
            Model model) {

        if (filter == null) {
            filter = "all";
        }

        model.addAttribute("carList", carService.getCars(filter));
        model.addAttribute("filter", filter); // Så den husker hvilket filter den stod på i HTML siden.
        model.addAttribute("module", "damageAndRepair");
        return "damageAndRepair";
    }
}
