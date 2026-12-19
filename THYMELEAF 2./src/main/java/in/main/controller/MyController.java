package in.main.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MyController {
	
	@GetMapping("/profile")
	public String ProfilePage(Model m) {
		String name="hello";
		m.addAttribute("modelName", name);
		return "Profile";	
	}
	
	@GetMapping("/conditional")
	public String Conditional(Model m) {
		int no1=30;
		int no2=50;
		m.addAttribute("number1",no1);
		m.addAttribute("number2",no2);
		return "Conditional";
	}
	
	@GetMapping("/looping")
	public String Looping(Model m) {
		List <Integer> numbers = Arrays.asList(1,2,3,4,5);
		m.addAttribute("modelNumbers", numbers);
		return "Looping";
	}
	
	@GetMapping("/index")
	public String index() {
		return "index";
	}
}
