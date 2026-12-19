package in.main.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ThymleafController {

	@GetMapping("/hello")
	public String Webpage(Model m) {
		
		m.addAttribute("title", "...!WELCOME TO MCU WORLD!...");
		m.addAttribute("items", List.of("IRON MAN","THOR","CAPTAIN AMARICA","BLACK PANTHER","HULK"));
		
		return "thymeleaf";
}
}
