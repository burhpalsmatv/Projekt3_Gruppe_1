package dk.ek.projekt3_gruppe_1.controller;

import dk.ek.projekt3_gruppe_1.service.AgreementService;
import dk.ek.projekt3_gruppe_1.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ClientController {

    @Autowired
    private ClientService clientService;

    @Autowired
    private AgreementService agreementService;

    // Create
    @GetMapping("/createClient")
    public String createClient(Model model) {

        model.addAttribute("module", "createClient");
        return "invoice&clients/createClient";
    }

    @PostMapping("/createClient")
    public String createClient(@RequestParam String mail,
                               @RequestParam String firstName,
                               @RequestParam String lastName,
                               @RequestParam String address,
                               @RequestParam String phoneNo,
                               @RequestParam String cprNo) {
        clientService.createClient(mail, firstName, lastName, address, phoneNo, cprNo);
        return "redirect:/showAllClients";
    }


    // Read
    @GetMapping("/showAllClients")
    public String showClientList(Model model,
                                 @RequestParam(required = false) String filter,
                                 @RequestParam(required = false) String search) {
        if (filter == null) {
            filter = "all";
        }
        model.addAttribute("clientList", clientService.getAllClients(filter, search));
        model.addAttribute("filter", filter);
        model.addAttribute("search", search);
        model.addAttribute("module", "showAllClient");
        return "invoice&clients/showAllClients";
    }

    @GetMapping ("/showClient")
    public String showClient(@RequestParam int clientId, Model model){
        model.addAttribute("client", clientService.getClientById(clientId));
        model.addAttribute("agreementList", agreementService.getAgreementsByClientId(clientId));
        model.addAttribute("totalAgreements",agreementService.getTotalAgreementsByClientId(clientId));

        model.addAttribute("module", "showClient");

        return "invoice&clients/showClient";
    }

}
