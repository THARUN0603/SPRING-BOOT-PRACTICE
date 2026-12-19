package in.main.controller;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.main.model.Stud;
import jakarta.validation.Valid;

@RestController
public class StudController {

	@PostMapping("/stud")
    public String registerStudent(@Valid @RequestBody Stud student) {
        return "Student registered successfully!";
    }
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	 public String handleValidationError(MethodArgumentNotValidException ex) {
	 
		 return ex.getBindingResult().getFieldError().getDefaultMessage();
	 }
}
