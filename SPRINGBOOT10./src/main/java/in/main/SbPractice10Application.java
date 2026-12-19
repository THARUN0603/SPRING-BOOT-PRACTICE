package in.main;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import in.main.dto.StudDTO;
import in.main.service.StudService;

@SpringBootApplication
public class SbPractice10Application {

	public static void main(String[] args) {
		SpringApplication.run(SbPractice10Application.class, args);
	}
	@Bean
    CommandLineRunner run(StudService service) {
        return args -> {
            StudDTO dto = service.getStudent();
            System.out.println("Student Name: " + dto.getName());
            System.out.println("Student Email: " + dto.getEmail());    
        };
	}
}
