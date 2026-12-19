package in.main;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import in.main.service.StudService;

@SpringBootApplication
public class SbPractice8Application {

	public static void main(String[] args) {
		SpringApplication.run(SbPractice8Application.class, args);
	}
	@Bean
    CommandLineRunner run(StudService service) {
      return args -> service.showStudent();
    }

}
