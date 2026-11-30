package dk.ek.projekt3_gruppe_1.controller;

import dk.ek.projekt3_gruppe_1.service.ConditionReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@Controller
public class ConditionReportController {

    @Autowired
    ConditionReportService conditionReportService;


}
