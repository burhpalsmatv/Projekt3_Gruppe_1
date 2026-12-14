package dk.ek.projekt3_gruppe_1.controller;

import dk.ek.projekt3_gruppe_1.model.Agreement;
import dk.ek.projekt3_gruppe_1.service.AgreementService;
import dk.ek.projekt3_gruppe_1.service.CarService;
import dk.ek.projekt3_gruppe_1.service.ClientService;
import dk.ek.projekt3_gruppe_1.service.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AgreementController {

    @Autowired
    private AgreementService agreementService;

    @Autowired
    private ClientService clientService;

    @Autowired
    private CarService carService;

    @Autowired
    private InvoiceService invoiceService;

    @GetMapping ("/agreements")
    public String showAgreements (Model model) {
        model.addAttribute("agreements", agreementService.getAllAgreements());
        model.addAttribute("clients", clientService.getClients("all"));
        model.addAttribute("cars", carService.getCars("all"));
        model.addAttribute("module", "showAllAgreements");

        return "agreement/showAllAgreements";
    }

    //update
    @GetMapping ("/editAgreement/{agreementId}")
    public String getEditAgreement (@PathVariable int agreementId, Model model) {
        Agreement agreement = agreementService.getAgreementById(agreementId);

        if (agreement == null){
            return "redirect:/agreements";
        }

        model.addAttribute("agreement", agreement);

        return "agreement/editAgreement";
    }

    @GetMapping ("/agreement")
    public String showAgreement (Model model, @RequestParam int agreementId) {
        model.addAttribute("agreement", agreementService.getAgreementById(agreementId));
        return "agreement/showAgreement";
    }

    @GetMapping("/createAgreement")
    public String createAgreement(Model model) {

        model.addAttribute("clients", clientService.getClients("all"));
        model.addAttribute("cars", carService.getCars("all"));

        return "agreement/createAgreement";
    }

    @PostMapping("/postCreateAgreement")
    public String postCreateAgreement(@ModelAttribute Agreement agreement) {
        agreementService.saveAgreement(agreement);
        return "redirect:/agreements";
    }

    @PostMapping ("/postUpdateAgreement")
    public String postUpdateAgreement (@ModelAttribute Agreement agreement) {
        agreementService.updateAgreement(agreement);
        return "redirect:/agreements";
    }

    @PostMapping ("/deleteAgreement/{agreementId}")
    public String deleteAgreement (@PathVariable int agreementId) {
        agreementService.deleteAgreement(agreementId);
        return "redirect:/agreements";
    }


}
