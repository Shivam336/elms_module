package com.shivamSinghal.elms_module.respository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.shivamSinghal.elms_module.dto.ElmsEmployeeLeaveView;
import com.shivamSinghal.elms_module.model.Elms_Employee_Leave;

import jakarta.transaction.Transactional;

@Repository
public interface ElmsEmployeeLeaveRepository extends JpaRepository<Elms_Employee_Leave, Integer>{
	
	@Query(value = "SELECT * FROM ELMS_EMPLOYEE_LEAVE WHERE ELMS_EMPLOYEE_USERNAME = :elms_employee_username", nativeQuery = true)
	List<ElmsEmployeeLeaveView> getLeaveInfoDataByEmployeeUsername(@Param(value = "elms_employee_username") String elms_employee_username);

	@Query(value = "SELECT * FROM ELMS_EMPLOYEE_LEAVE WHERE STATUS = 'PENDING'", nativeQuery = true)
	List<ElmsEmployeeLeaveView> getLeaveInfoDataByPending();

	@Modifying
	@Transactional
	@Query(value = "UPDATE ELMS_EMPLOYEE_LEAVE SET STATUS = 'APPROVED' WHERE LEAVE_ID = :leave_id", nativeQuery = true)
	Integer approveLeaveInfoDataByLeaveId(@Param(value="leave_id")String leave_id);

	@Modifying
	@Transactional
	@Query(value = "UPDATE ELMS_EMPLOYEE_LEAVE SET STATUS = 'REJECTED' WHERE LEAVE_ID = :leave_id", nativeQuery = true)
	Integer rejectLeaveInfoDataByLeaveId(@Param(value="leave_id")String leave_id);

	@Query(value = "SELECT * FROM ELMS_EMPLOYEE_LEAVE WHERE STATUS IN ('APPROVED','REJECTED')", nativeQuery = true)
	List<ElmsEmployeeLeaveView> getLeaveInfoDataByCompleted();

}
