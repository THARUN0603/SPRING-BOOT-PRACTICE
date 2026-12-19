package in.main.controller;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.main.model.Emp;
@RestController
public class EmpController {

	 private final Map<Integer, Emp> employees =
	            new ConcurrentHashMap<>();

	    public EmpController() {
	        Emp employee = new Emp();
	        employee.setId(101);
	        employee.setName("Kavin");
	        employee.setDepartment("CADD");

	        employees.put(101, employee);
	    }

	    @PutMapping("/emp/{id}")
	    public ResponseEntity<?> updateEmployee(
	            @PathVariable int id,
	            @RequestBody Emp updatedEmployee) {

	        if (!employees.containsKey(id)) {
	            return ResponseEntity.notFound().build();
	        }

	        updatedEmployee.setId(id);
	        employees.put(id, updatedEmployee);

	        return ResponseEntity.ok(updatedEmployee);
	    }

	    @GetMapping("/emp/{id}")
	    public ResponseEntity<?> getEmployee(
	            @PathVariable int id) {

	        Emp employee = employees.get(id);

	        if (employee == null) {
	            return ResponseEntity.notFound().build();
	        }

	        return ResponseEntity.ok(employee);
	    }
}
