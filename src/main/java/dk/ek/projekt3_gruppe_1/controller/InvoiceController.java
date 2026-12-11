package dk.ek.projekt3_gruppe_1.controller;

import dk.ek.projekt3_gruppe_1.model.Client;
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
        model.addAttribute("clients", clientService.getClients("all"));

        return "invoice&clients/createInvoice";
    }

    @PostMapping ("/createInvoice")
    public String createInvoice (@ModelAttribute Invoice invoice) {
        invoiceService.createInvoice(invoice);

        return "redirect:/agreements";
    }

    // Read
    @GetMapping ("/showInvoice")
    public String showInvoice(
            @RequestParam int invoiceId,
            Model model) {
        model.addAttribute("invoice", invoiceService.getInvoiceById(invoiceId));
        model.addAttribute("connectedClient", invoiceService.getConnectedClientOnInvoice(invoiceService.getInvoiceById(invoiceId)));

        return "invoice&clients/showInvoice";
    }


    // Update

    @PostMapping ("/updateInvoicePaid")
    public String updateInvoice (@ModelAttribute Invoice invoice) {
        invoiceService.updateInvoicePaid(invoice);
        return "redirect:/agreements";
    }

    // Delete
    @PostMapping ("/deleteInvoice")
    public String deleteInvoice(@RequestParam int invoiceId) {
        invoiceService.deleteInvoice(invoiceId);
        return "redirect:/agreements";
    }

}
