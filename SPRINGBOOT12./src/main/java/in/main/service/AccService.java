package in.main.service;

import org.springframework.stereotype.Service;

import in.main.model.Acc;
import in.main.repo.AccRepo;
import jakarta.transaction.Transactional;

@Service
public class AccService {

	 private final AccRepo repo;

	    public AccService(AccRepo repo) {
	        this.repo = repo;
	    }

	    @Transactional
	    public void transferMoney() {

	        Acc Sanjay = repo.findById(1).orElseThrow();
	        Acc Tharun = repo.findById(2).orElseThrow();

	       Sanjay.setBalance(Sanjay.getBalance() - 5000);
	       Tharun.setBalance(Tharun.getBalance() + 5000);

	        repo.save(Sanjay);
	        repo.save(Tharun);

	   }
}
