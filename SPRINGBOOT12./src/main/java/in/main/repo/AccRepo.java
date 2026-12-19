package in.main.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.main.model.Acc;

public interface AccRepo extends JpaRepository<Acc, Integer> {

}
