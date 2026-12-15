package dk.ek.projekt3_gruppe_1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DamageAndRepairController {

    @GetMapping("/damageAndRepair")
    public String showDamageAndRepairPage() {

        return "damage/damageAndRepair";
    }
}
