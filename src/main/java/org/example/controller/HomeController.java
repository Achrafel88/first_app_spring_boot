package org.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index() {
        return "index"; // src/main/resources/templates/index.html
    }

    @GetMapping("/about")
    public String about() {
        return "about"; // src/main/resources/templates/about.html
    }
    @GetMapping("/contact")
    public String contact() {
        return "contact"; // src/main/resources/templates/contact.html
    }
}
