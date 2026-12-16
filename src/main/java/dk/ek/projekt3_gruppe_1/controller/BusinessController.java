package dk.ek.projekt3_gruppe_1.controller;

import dk.ek.projekt3_gruppe_1.model.Agreement;
import dk.ek.projekt3_gruppe_1.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@Controller
public class BusinessController {

    @Autowired
    private CarService carService;

    @Autowired
    private AgreementService agreementService;

    @Autowired
    private InvoiceService invoiceService;

    @Autowired
    private ConditionReportService conditionReportService;

    @Autowired
    private DamageService damageService;

    @Autowired
    private CarDamageService carDamageService;


    // Create


    // Read
    @GetMapping("/business")
    public String showBusiness(Model model) {
        model.addAttribute("carListAll", carService.getCars("all"));
        model.addAttribute("carListAvailable", carService.getCars("available"));
        model.addAttribute("carListUnavailable", carService.getCars("unavailable"));
        model.addAttribute("carListDamaged", carService.getCars("damaged"));
        model.addAttribute("agreementListActive", agreementService.getAgreements("active"));
        model.addAttribute("agreementListNotActive", agreementService.getAgreements("notactive"));
        model.addAttribute("invoiceList", invoiceService.getAllInvoices());
        model.addAttribute("reportList", conditionReportService.getAllConditionReports());
        return "business/business";
    }

    @GetMapping("/business/invoices")
    public String showBusinessInvoices(Model model) {
        model.addAttribute("invoices", invoiceService.getAllInvoices());
        return "business/businessInvoice";
    }

    @GetMapping("/business/cars")
    public String showBusinessCars(
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate returnDate,
            Model model) {

        List<Agreement> activeAgreements = agreementService.getAgreements("active");
        Map<LocalDate, Integer> returnsByDate = new TreeMap<>();
        List<Agreement> agreementsOnReturnDate = new ArrayList<>();

        for (Agreement agreement : activeAgreements) {
            LocalDate endDate = agreement.getLoanPeriodEnd();

            if (endDate == null) {
                continue;
            }

            int currentCount = returnsByDate.getOrDefault(endDate, 0);
            returnsByDate.put(endDate, currentCount + 1);

            if (endDate.equals(returnDate)) {
                agreementsOnReturnDate.add(agreement);
            }
        }

        model.addAttribute("carListAll", carService.getCars("all"));
        model.addAttribute("carListAvailable", carService.getCars("available"));
        model.addAttribute("carListUnavailable", carService.getCars("unavailable"));
        model.addAttribute("carListDamaged", carService.getCars("damaged"));
        model.addAttribute("returnsByDate", returnsByDate);
        model.addAttribute("returnDate", returnDate);
        model.addAttribute("agreementsOnReturnDate", agreementsOnReturnDate);
        model.addAttribute("returnCount", agreementsOnReturnDate.size());
        return "business/businessCar";
    }

    @GetMapping("/business/condition-reports")
    public String showBusinessConditionReports(Model model) {
        model.addAttribute("reports", conditionReportService.getAllConditionReports());
        return "business/businessConditionReport";
    }

    @GetMapping("/business/agreements")
    public String showBusinessAgreements(Model model) {
        model.addAttribute("agreements", agreementService.getAllAgreements());
        model.addAttribute("agreementListActive", agreementService.getAgreements("active"));
        model.addAttribute("agreementListNotActive", agreementService.getAgreements("notactive"));
        return "business/businessAgreement";
    }

    @GetMapping("/business/damages")
    public String showBusinessDamages(Model model) {
        model.addAttribute("damages", damageService.getDamages());
        model.addAttribute("customDamageTitle", damageService.getDamageById(1).getTitle());
        model.addAttribute("commentsOnDamages", carDamageService.getCommentsOnDamages(1));
        return "business/businessDamage";
    }

    // Update


    // Delete
}
