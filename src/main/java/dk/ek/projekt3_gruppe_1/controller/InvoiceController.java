package dk.ek.projekt3_gruppe_1.controller;

import dk.ek.projekt3_gruppe_1.model.Car;
import dk.ek.projekt3_gruppe_1.model.Invoice;
import dk.ek.projekt3_gruppe_1.service.CarService;
import dk.ek.projekt3_gruppe_1.service.ClientService;
import dk.ek.projekt3_gruppe_1.service.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.support.SessionStatus;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Controller
    public class InvoiceController {

    @Autowired
    private InvoiceService invoiceService;

    @Autowired
    private CarService carService;

    @Autowired
    private ClientService clientService;


    // Create
    @GetMapping ("/createInvoice")
    public String showCreateInvoice (Model model) {
        model.addAttribute("invoice", new Invoice());
        model.addAttribute("cars", carService.getCars("all"));
        model.addAttribute("clients", clientService.getAllClients());

        return "createInvoice";
    }

    @PostMapping ("/createInvoice")
    public String createInvoice (@ModelAttribute Invoice invoice) {
        invoiceService.createInvoice(invoice);

        return "redirect:/showAllConditionReports";
    }

    @GetMapping("/createAgreement")
    public String aftale(Model model,
                         @RequestParam(name = "agreementError", defaultValue = "false") boolean agreementError,
                         @RequestParam(name = "agreementSuccess", defaultValue = "false") boolean agreementSuccess) {
        model.addAttribute("clients", clientService.getAllClients());
        model.addAttribute("cars", carService.getCars("all"));
        model.addAttribute("agreementError", agreementError);
        model.addAttribute("agreementSuccess", agreementSuccess);
        return "createAgreement";
    }

    @PostMapping("/createAgreement")
    public String agreement(@RequestParam int clientId,
                            @RequestParam int vehicleNo,
                            @RequestParam(name = "agreementError", defaultValue = "false") boolean agreementError,
                            @RequestParam(name = "agreementSuccess", defaultValue = "false") boolean agreementSuccess,
                            SessionStatus sessionStatus,
                            LocalDate loanPeriodEnd,
                            Model model) {

        LocalDate loanPeriodStart = LocalDate.now();
        loanPeriodStart.format(DateTimeFormatter.ofPattern("dd MMM yyyy"));

        model.addAttribute("agreementError", agreementError);
        model.addAttribute("agreementSuccess", agreementSuccess);

        if (! (invoiceService.createAgreement(clientId, vehicleNo, loanPeriodStart, loanPeriodEnd) ) ) {
            return "redirect:/createAgreement?agreementError=true";
        } else {
            return "redirect:/createAgreement?agreementSuccess=true";
        }
    }

    // Read
    @GetMapping ("/showInvoice")
    public String showInvoice(
            @RequestParam int invoiceId,
            Model model) {
        model.addAttribute("invoice", invoiceService.getInvoiceById(invoiceId));

        return "showinvoice";
    }


    // Update

    // Delete


}
