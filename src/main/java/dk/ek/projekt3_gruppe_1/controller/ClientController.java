package dk.ek.projekt3_gruppe_1.controller;

import dk.ek.projekt3_gruppe_1.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ClientController {

    @Autowired
    ClientService clientService;

    @GetMapping("/showAllClients")
    public String showClientList(Model model,
                                 @RequestParam(required = false) String filter) {
        if (filter == null) {
            filter = "all";
        }
        model.addAttribute("clientList", clientService.getClients(filter));
        model.addAttribute("filter", filter);
        model.addAttribute("module", "showAllClient");
        return "invoice&clients/showAllClients";
    }

}
