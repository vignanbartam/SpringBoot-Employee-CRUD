package com.lpu.springtest.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.lpu.springtest.Entity.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Integer>{
	
	//custom method
	
	List<Employee> findByName(String name);
	List<Employee> findByDept(String dept);
	
	Employee findByPhone(long phone);
	Employee findByEmail(String email);
	
	@Query(value = "SELECT * FROM employee WHERE sal BETWEEN :min AND :max",nativeQuery = true)
    List<Employee> findBySalaryBetween(double min, double max);
	
	@Query(nativeQuery=true, value="select * from employee where sal =(select MIN(sal) from employee)")
	Employee findmax();
	
	@Query(nativeQuery=true, value="select * from employee where sal =(select MAX(sal) from employee)")
	Employee findmin();
	
	@Query(value = "SELECT * FROM employee WHERE dept = :dept AND sal > :sal", nativeQuery = true)
	List<Employee> findBySalaryAndDept(String dept,double sal);
	
}
