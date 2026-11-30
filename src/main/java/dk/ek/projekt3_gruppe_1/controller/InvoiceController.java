package dk.ek.projekt3_gruppe_1.controller;

import dk.ek.projekt3_gruppe_1.model.Invoice;
import dk.ek.projekt3_gruppe_1.repo.CarRepo;
import dk.ek.projekt3_gruppe_1.repo.ClientRepo;
import dk.ek.projekt3_gruppe_1.repo.InvoiceRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
    public class InvoiceController {

    @Autowired
    private InvoiceRepo invoiceRepo;

    @Autowired
    private CarRepo carRepo;

    @Autowired
    private ClientRepo clientRepo;


    @GetMapping ("/createInvoice")
    public String showCreateInvoice (Model model){
        model.addAttribute("invoice", new Invoice());
        model.addAttribute("cars", carRepo.getAllCars());
        model.addAttribute("clients", clientRepo.getAllClients());

        return "createInvoice";
    }

    @PostMapping ("/createInvoice")
    public String createInvoice (@ModelAttribute Invoice invoice) {
        invoiceRepo.saveInvoice(invoice);

        return "redirect:/createInvoice";
    }


}
