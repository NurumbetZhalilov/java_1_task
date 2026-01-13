package pl.edu.vistula.first_project_java_spring.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.ui.Model;
@Controller


public class HelloController {
    @GetMapping(value = "/")
    public String hello() {
        return "Hello Vistula, in my first Spring Controller!";
    }
    @GetMapping("/greeting")
    public String greeting(@RequestParam(value = "name", defaultValue = "Vistula", required = false)
                               String name, Model model) {
        model.addAttribute("name", name);
        return "greeting";
    }
}
