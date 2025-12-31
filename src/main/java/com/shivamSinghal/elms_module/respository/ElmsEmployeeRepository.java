package com.shivamSinghal.elms_module.respository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.shivamSinghal.elms_module.model.Elms_Employee;

import jakarta.transaction.Transactional;



public interface ElmsEmployeeRepository extends JpaRepository<Elms_Employee, Integer>{

	@Query(value = "SELECT * FROM ELMS_EMPLOYEE WHERE ELMS_EMPLOYEE_USERNAME = :elms_employee_username", nativeQuery =true)
	Elms_Employee findByElmsEmployeeUsername(@Param(value = "elms_employee_username") String elms_employee_username);

	
	@Modifying
	@Transactional
	@Query(value = "UPDATE ELMS_EMPLOYEE SET ELMS_EMPLOYEE_PASSWORD = :elms_employee_password WHERE ELMS_EMPLOYEE_USERNAME = :elms_employee_username", nativeQuery = true)
	Integer updatePasswordOfEmployee(@Param(value = "elms_employee_password") String elms_employee_password,@Param(value = "elms_employee_username") String elms_employee_username);
}
