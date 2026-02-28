package com.lpu.springtest.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.springtest.Entity.Employee;
import com.lpu.springtest.service.EmployeeService;

@RestController
@RequestMapping("/api")
public class EmployeeController {
	
	@Autowired
	private EmployeeService eserv;
	
	@PostMapping("/employees")
	public Employee saveemp(@RequestBody Employee employee) {
		return eserv.saveemp(employee);
	}
	@GetMapping("/employees")
	public List<Employee> getemps(){
		return eserv.getallemp();
	}
	
	@GetMapping("/employee")
	public Employee getempbyid(@RequestParam int id) {
		return eserv.getempbyid(id);
	}
	@DeleteMapping("/employees")
	public void deleteemp(@RequestParam int id) {
		eserv.deleteemp(id);
	}
	@GetMapping("/employees/search/name")
	public List<Employee> getallbyname(@RequestParam String name){
		return eserv.findbyName(name);
	}
	
	@GetMapping("/employees/search/dept")
	public List<Employee> getallbydept(@RequestParam String dept){
		return eserv.findbyDept(dept);
	}
	
	@GetMapping("/employees/search/phone")
	public Employee getbyphone(@RequestParam long phone) {
		return eserv.findbyPhone(phone);
	}
	
	@GetMapping("/employees/search/email")
	public Employee getbyemail(@RequestParam String email) {
		return eserv.findbyEmail(email);
	}
    @PostMapping
    public Employee updateEmployee(@RequestParam int id,
                                   @RequestBody Employee emp) {
        return eserv.updateEmployee(id, emp);
    }
    @GetMapping("/search")
    public List<Employee> getEmployeesBySalaryRange(
            @RequestParam double minSalary,
            @RequestParam double maxSalary) {
        return eserv.getBySalaryRange(minSalary, maxSalary);
    }
    @GetMapping("/max-salary")
    public Employee getMaxSalaryEmployee() {
        return eserv.getMaxSalaryEmployee();
    }
    @GetMapping("/min-salary")
    public Employee getMinSalaryEmployee() {
        return eserv.getMinSalaryEmployee();
    }
    @GetMapping("/search-testing")
    public List<Employee> getTestingDeptEmployees(
            @RequestParam String dept,
            @RequestParam double sal) {
        return eserv.getTestingDeptEmployees(dept, sal);
    }
	
	
	

}
