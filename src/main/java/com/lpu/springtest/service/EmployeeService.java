package com.lpu.springtest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lpu.springtest.Entity.Employee;
import com.lpu.springtest.repository.EmployeeRepo;

@Service
public class EmployeeService {
	@Autowired
	private EmployeeRepo erepo;

	public Employee saveemp(Employee employee) {
		return erepo.save(employee);
	}

	public List<Employee> getallemp() {
		return erepo.findAll();
	}

	public Employee getempbyid(int id) {
		return erepo.findById(id).orElse(null);
	}

	public void deleteemp(int id) {
		erepo.deleteById(id);
	}

	public List<Employee> findbyName(String name) {
		return erepo.findByName(name);

	}

	public List<Employee> findbyDept(String dept) {
		return erepo.findByDept(dept);

	}

	public Employee findbyPhone(long phone) {
		return erepo.findByPhone(phone);
	}

	public Employee findbyEmail(String email) {
		return erepo.findByEmail(email);

	}

	public Employee updateEmployee(int id, Employee emp) {
		emp.setId(id); // ensure correct ID
		return erepo.save(emp);
	}

	public List<Employee> getBySalaryRange(double min, double max) {
		return erepo.findBySalaryBetween(min, max);
	}

	public Employee getMaxSalaryEmployee() {
		return erepo.findmax();
	}

	public Employee getMinSalaryEmployee() {
		return erepo.findmin();
	}

	public List<Employee> getTestingDeptEmployees(String dept, double sal) {
		return erepo.findBySalaryAndDept( dept,sal);
	}

}
