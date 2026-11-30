package dk.ek.projekt3_gruppe_1.controller;

import dk.ek.projekt3_gruppe_1.repo.CarRepo;
import dk.ek.projekt3_gruppe_1.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CarController {

    @Autowired
    private CarRepo carRepo;

    @Autowired
    private CarService carService;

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
