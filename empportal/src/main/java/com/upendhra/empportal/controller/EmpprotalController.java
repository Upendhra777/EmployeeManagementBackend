package com.upendhra.empportal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.upendhra.empportal.model.Employee;
import com.upendhra.empportal.repo.EmployeeRepo;

@CrossOrigin(origins = {
	    "http://localhost:5173",
	    "https://employeemanagementfrontendds.onrender.com/"
	})@RestController
public class EmpprotalController {
	
	@Autowired
	EmployeeRepo employeeRepo;
	
	@GetMapping("/getAllEmpDetails")
	List<Employee> getAllEmpDetails(){
		return employeeRepo.findAll();
	}
	
	@PostMapping("/createEmp")
	Employee CreateEmployee(@RequestBody Employee employee){
		return employeeRepo.save(employee);
	}
	
	@DeleteMapping("/deleteEmp/{eid}")
	String deleteEmployee(@PathVariable Integer eid) {
		employeeRepo.deleteById(eid);
		return "Employee has been deleted successfully id : " + eid;
	}
	
	
	@GetMapping("/getEmp/{eid}")
	Employee getEmployee(@PathVariable Integer eid) {
		return employeeRepo.findById(eid).orElseThrow();
	}
	
	
	@PutMapping("/updateEmp/{eid}")
	Employee updateEmployee(@RequestBody Employee employee, @PathVariable Integer eid) {

	    Employee empFromDB = getEmployee(eid);
	    
	    empFromDB.setEname(employee.getEname());
	    empFromDB.setAge(employee.getAge());
	    empFromDB.setCity(employee.getCity());
	    empFromDB.setSalary(employee.getSalary());
	    empFromDB.setState(employee.getState());

	    return employeeRepo.save(empFromDB);
	}
}
