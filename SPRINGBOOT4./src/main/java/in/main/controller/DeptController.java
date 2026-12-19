 package in.main.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import in.main.repository.DeptRepository;

@Controller
public class DeptController {
	
	private DeptRepository dp;

	public DeptController(DeptRepository dp) {
 		this.dp = dp;
	}
	
	
	@GetMapping("/dropdown")
	public String ShowPage(Model m) {
		
		m.addAttribute("dept", dp.findAll());
		return "dropdown";
	}
}
	
