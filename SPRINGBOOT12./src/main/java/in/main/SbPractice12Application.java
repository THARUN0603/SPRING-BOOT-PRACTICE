
package in.main;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import in.main.model.Acc;
import in.main.repo.AccRepo;
import in.main.service.AccService;

@SpringBootApplication
public class SbPractice12Application {

	public static void main(String[] args) {
		SpringApplication.run(SbPractice12Application.class, args);
	}
	 @Bean
	    CommandLineRunner setup(AccRepo repo,AccService serv) {
	        return args -> {

	            repo.save(new Acc(1, "Sanjay", 5000));
	            repo.save(new Acc(2, "Tharun", 10000));

	            serv.transferMoney();

	            System.out.println("Sanjay Balance: "+ repo.findById(1).orElseThrow().getBalance());
	            System.out.println("Tharun Balance: "+ repo.findById(2).orElseThrow().getBalance());
	            System.out.println("Money Transferred Successfully!");

	        };
	 }
}
