package in.main.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class TskService {

		@Scheduled(fixedRate = 3000)
	    public void reminder() {
	        System.out.println("Welcome To My JAVA World!");
	    }
      }
	
