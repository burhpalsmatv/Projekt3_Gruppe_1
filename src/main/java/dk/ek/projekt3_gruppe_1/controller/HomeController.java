package dk.ek.projekt3_gruppe_1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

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
