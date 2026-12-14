package dk.ek.projekt3_gruppe_1.controller;

import dk.ek.projekt3_gruppe_1.model.Car;
import dk.ek.projekt3_gruppe_1.model.Invoice;
import dk.ek.projekt3_gruppe_1.service.CarService;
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

    @GetMapping("/index")
    public String showHomepage() {
        return "index";
    }

    @GetMapping("/data")
    public String showDataPage() {
        return "data";
    }

}
