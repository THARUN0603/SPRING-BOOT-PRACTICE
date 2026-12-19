package in.main.service;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class StudService {

	 @Cacheable("Stud")
	    public String getStud() {

	        System.out.println("Fetching student details...");

	        return "Student Name: IRON MAN";
	    }

}
