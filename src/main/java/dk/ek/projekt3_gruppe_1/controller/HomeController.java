package dk.ek.projekt3_gruppe_1.controller;

import dk.ek.projekt3_gruppe_1.model.Car;
import dk.ek.projekt3_gruppe_1.model.Invoice;
import dk.ek.projekt3_gruppe_1.repo.CarRepo;
import dk.ek.projekt3_gruppe_1.repo.ClientRepo;
import dk.ek.projekt3_gruppe_1.repo.DamageRepo;
import dk.ek.projekt3_gruppe_1.repo.InvoiceRepo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.support.SessionStatus;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;

@Controller
public class HomeController {

    private final ClientRepo clientRepo;
    private final CarRepo carRepo;
    private final InvoiceRepo invoiceRepo;
    private final DamageRepo damageRepo;

    public HomeController(ClientRepo clientRepo, CarRepo carRepo, InvoiceRepo invoiceRepo, DamageRepo damageRepo) {
        this.clientRepo = clientRepo;
        this.carRepo = carRepo;
        this.invoiceRepo = invoiceRepo;
        this.damageRepo = damageRepo;
    }

    @GetMapping("/index")
    public String homepage() {
        return "index";
    }

    @GetMapping("/createAgreement")
    public String aftale(Model model,
                         @RequestParam(name = "agreementError", defaultValue = "false") boolean agreementError,
                         @RequestParam(name = "agreementSuccess", defaultValue = "false") boolean agreementSuccess) {
        model.addAttribute("clients", clientRepo.getAllClients());
        model.addAttribute("cars", carRepo.getAllCars());
        model.addAttribute("agreementError", agreementError);
        model.addAttribute("agreementSuccess", agreementSuccess);
        return "createAgreement";
    }

    @PostMapping("/createAgreement")
    public String agreement(Model model, @RequestParam int clientId, @RequestParam int vehicleNo, LocalDate loanPeriodEnd, @RequestParam(name = "agreementError", defaultValue = "false") boolean agreementError, @RequestParam(name = "agreementSuccess", defaultValue = "false") boolean agreementSuccess, SessionStatus sessionStatus){
        LocalDate loanPeriodStart = LocalDate.now();
        loanPeriodStart.format(DateTimeFormatter.ofPattern("dd MMM yyyy"));

        model.addAttribute("agreementError", agreementError);
        model.addAttribute("agreementSuccess", agreementSuccess);

        if (!clientRepo.doesClientIdExist(clientId)){
            return "redirect:/createAgreement?agreementError=true";
        } else {
            //TODO: Dette kan være i service
            Car car = carRepo.getCarByID(vehicleNo);

            Invoice invoice = new Invoice();
            invoice.setClientId(clientId);
            invoice.setVehicleNo(vehicleNo);
            invoice.setVin(car.getVin());
            invoice.setLoanPeriodStart(loanPeriodStart);
            invoice.setLoanPeriodEnd(loanPeriodEnd);
            invoiceRepo.saveInvoice(invoice);
            return "redirect:/createAgreement?agreementSuccess=true";
        }

    }

    @GetMapping("/showDamageTypes")
    public String showDamageTypes (Model model){
        model.addAttribute("listOfDamages", damageRepo.getAllDamages());

        return "showDamageTypes";
    }

}
