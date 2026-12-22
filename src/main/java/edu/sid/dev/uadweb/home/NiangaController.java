package edu.sid.dev.uadweb.home ;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
/**
 * Notre controller qui nous permet de se deplacer aux vues dédiées !!!! 
 */
@Controller
public class NiangaController {

@GetMapping({"/", "/home"})
    public String home(Model model) {
        model.addAttribute("title", "Home Page");
        model.addAttribute("message", "Welcome to Spring MVC!");
        return "nianga"; // Resolves to src/main/resources/templates/nianga.html
    }
}