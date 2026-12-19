package in.main;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
import org.springframework.context.annotation.Bean;

import in.main.service.StudService;

@SpringBootApplication
@EnableCaching
public class SbPractice11Application {

	public static void main(String[] args) {
		SpringApplication.run(SbPractice11Application.class, args);
	}
	@Bean
    public CacheManager cacheManager() {
        return new ConcurrentMapCacheManager("Stud");
    }
	
	@Bean
	CommandLineRunner testCache(StudService service) {
	    return args -> {
	        System.out.println("First Call:");
	        System.out.println(service.getStud());
	        System.out.println("Second Call:");
	        System.out.println(service.getStud());
	    };
	}

}
