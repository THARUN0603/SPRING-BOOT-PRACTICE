package in.main.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {
	
	@GetMapping("/done")
    public String hi(
            @RequestParam(defaultValue = "Student") String name) {

        return "Hello, " + name
                + "...! WELCOME TO MCU WORLD !...";
    }

}
