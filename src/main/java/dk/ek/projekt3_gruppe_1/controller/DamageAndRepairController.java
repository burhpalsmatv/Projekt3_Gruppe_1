package dk.ek.projekt3_gruppe_1.controller;

import dk.ek.projekt3_gruppe_1.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DamageAndRepairController {
@Autowired
private CarService carService;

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
        return "damage/damageAndRepair";
    }
}
