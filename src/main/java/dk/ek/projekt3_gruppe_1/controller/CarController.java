package dk.ek.projekt3_gruppe_1.controller;

import dk.ek.projekt3_gruppe_1.model.Car;
import dk.ek.projekt3_gruppe_1.repo.CarRepo;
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
    private CarRepo carRepo;

    @GetMapping ("/cars")
    public String showAllCars(Model model){
            model.addAttribute("cars", carRepo.getAllCars());
            return "cars";
    // Model model bruges til at sende informationer fra controller til HTML siden

    }


    @PostMapping ("/createCar")
    public String createCar(@ModelAttribute Car car){
        carRepo.saveCar(car);
        return "redirect:/cars";
    // @ModelAttribute Car car bruges fordi en bil indeholder flere oplysninger
    // som vi gerne vil modtage samlet i ét Car-objekt i stedet for at modtage hver oplysning separat.
    }


    @PostMapping ("/editCar")
    public String editCar(@ModelAttribute Car car){
        carRepo.updateCar(car);
        return "redirect:/cars";
    }

    @PostMapping ("/deleteCar")
    public String deleteCar(@RequestParam int vehicleNo) {
        carRepo.deleteCar(vehicleNo);
        return "redirect:/cars";
    }


    @GetMapping("/skadeogudbedring")
    public String showCars(
            @RequestParam(required = false) String filter,
            Model model) {

        if (filter == null) {
            filter = "all";
        }

        model.addAttribute("carList", carRepo.getFilteredCars(filter));
        model.addAttribute("filter", filter); // Så den husker hvilket filter den stod på i HTML siden.

        return "skadeogudbedring";
    }

    @GetMapping("/showCar")
    public String showCar(
            @RequestParam(required = true) int vehicleNo,
            Model model) {

        model.addAttribute("car", carRepo.getCarByID(vehicleNo));

        return "showCar";
    }
}
