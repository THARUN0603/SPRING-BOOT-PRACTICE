package in.main.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.main.model.Stud;

@RestController
public class StudController {
	
	@PostMapping("/stud")
	public String registerStudent(
			@RequestBody Stud studt) {
		
		return "Student registered successfully! "
                + "ID: " + studt.getId()
                + ", Name: " + studt.getName()
                + ", Course: " + studt.getCourse();
	}
}

