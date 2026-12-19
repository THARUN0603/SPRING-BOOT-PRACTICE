package in.main.hello;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class practice {
	
	@GetMapping("/practice")
	public String hello() {
		return "Hello, Students...";
		
	}
	
}
