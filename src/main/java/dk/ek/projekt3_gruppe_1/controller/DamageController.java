package dk.ek.projekt3_gruppe_1.controller;
import dk.ek.projekt3_gruppe_1.model.Damage;
import dk.ek.projekt3_gruppe_1.repo.DamageRepo;
import dk.ek.projekt3_gruppe_1.service.DamageService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DamageController {

    private final DamageRepo damageRepo;
    private final DamageService damageService;

    public DamageController(DamageRepo damageRepo, DamageService damageService) {
        this.damageRepo = damageRepo;
        this.damageService = damageService;
    }

    @GetMapping("/showDamageTypes")
    public String showDamageTypes (Model model){
        model.addAttribute("listOfDamages", damageRepo.getAllDamages());

        return "showDamageTypes";
    }

    @GetMapping("/showDamageDetails")
    public String showDamageDetails (@RequestParam("damageId") int damageId, Model model){
        Damage damage = damageRepo.getDamageById(damageId);

        model.addAttribute("damage", damage);

        return "ShowDamageDetails";
    }

    @PostMapping("/postEditDamage")
    public String postEditWish(@RequestParam("damageId") int damageId,
                               @RequestParam("titel") String titel,
                               @RequestParam("price") double price) {

        //TODO: Tilføj validering af pris (skal ikke kunne være minus) her
        // ved at kalde en metode i service

        damageService.editDamage(damageId, titel, price);

        return "redirect:/showDamageTypes";
    }

}
