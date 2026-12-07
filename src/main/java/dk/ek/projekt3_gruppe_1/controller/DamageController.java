package dk.ek.projekt3_gruppe_1.controller;
import dk.ek.projekt3_gruppe_1.model.Car;
import dk.ek.projekt3_gruppe_1.model.Damage;
import dk.ek.projekt3_gruppe_1.repo.DamageRepo;
import dk.ek.projekt3_gruppe_1.service.DamageService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DamageController {

    private final DamageService damageService;

    public DamageController(DamageService damageService) {
        this.damageService = damageService;
    }

    // Create
    @PostMapping ("/postCreateDamageType")
    public String createDamageType(@ModelAttribute Damage damage){
        if (! (damageService.createDamage(damage)) ) { // Hvis en metode står i if-statement, så bliver den stadig udført ligegyldigt om den er true eller false.
            return "redirect:/showDamageDetails?error=true";
        } else {
            return "redirect:/showDamageTypes";
        }

    }

    // Read
    @GetMapping("/createDamageType")
    public String createDamageType(Model model) {
        return "createDamageType";
    }

    @GetMapping("/showDamageTypes")
    public String showDamageTypes (Model model){
        model.addAttribute("listOfDamages", damageService.getDamages());

        return "showDamageTypes";
    }

    @GetMapping("/showDamageDetails")
    public String showDamageDetails (@RequestParam("damageId") int damageId,
                                     Model model,
                                     @RequestParam(name = "error", defaultValue = "false") boolean error){
        model.addAttribute("error", error);

        model.addAttribute("damage", damageService.getDamageById(damageId));

        return "ShowDamageDetails";
    }

    // Update
    @PostMapping("/postEditDamage")
    public String postEditDamage(@RequestParam("damageId") int damageId,
                               @RequestParam("title") String title,
                               @RequestParam("price") double price) {

        if (! (damageService.editDamage(damageId, title, price) ) ) { // Hvis en metode står i if-statement, så bliver den stadig udført ligegyldigt om den er true eller false.
            return "redirect:/showDamageDetails?error=true&damageId=" + damageId;
        }

            return "redirect:/showDamageTypes";

    }

    // Delete
    @PostMapping("/deleteDamage")
    public String deleteDamage(
            @RequestParam("damageId") int damageId
    ) {
        damageService.deleteDamage(damageId);
        return "redirect:/showDamageTypes";
    }

}
