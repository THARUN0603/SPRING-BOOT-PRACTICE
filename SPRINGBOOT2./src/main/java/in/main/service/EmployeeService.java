package in.main.service;

import in.main.model.Employee;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

	public Employee getEmployee() {
		return new Employee(300,"BOSS");
	}

}
