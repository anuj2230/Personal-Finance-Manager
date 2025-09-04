package finance_manager.controller;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RedirectController {

    @GetMapping("/")
    @Hidden
    public String redirectToSwagger() {
        return "redirect:/swagger-ui/index.html";
    }
}
