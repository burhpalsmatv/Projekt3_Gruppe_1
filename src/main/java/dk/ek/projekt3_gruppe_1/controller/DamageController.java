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
    public String showDamageDetails (@RequestParam("damageId") int damageId,
                                     Model model,
                                     @RequestParam(name = "error", defaultValue = "false") boolean error){
        model.addAttribute("error", error);
        Damage damage = damageRepo.getDamageById(damageId);

        model.addAttribute("damage", damage);

        return "ShowDamageDetails";
    }

    @PostMapping("/postEditDamage")
    public String postEditWish(@RequestParam("damageId") int damageId,
                               @RequestParam("titel") String titel,
                               @RequestParam("price") double price) {

        // Valigering af pris. Kan ikke være minus eller et super højt tal (999999)
        if (!damageService.isValidPrice(price)){
            return "redirect:/showDamageDetails?error=true&damageId=" + damageId;
        }
        damageService.editDamage(damageId, titel, price);

        return "redirect:/showDamageTypes";
    }

}
