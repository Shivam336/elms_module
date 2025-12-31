package com.shivamSinghal.elms_module.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.shivamSinghal.elms_module.model.Elms_Employee_Leave;
import com.shivamSinghal.elms_module.respository.ElmsEmployeeLeaveRepository;

@Repository
public class UserServiceDao {

	
	@Autowired
	ElmsEmployeeLeaveRepository elmsEmployeeLeaveRepository;
	
	public String applyLeaveDao(Elms_Employee_Leave obj) {
		Elms_Employee_Leave res = elmsEmployeeLeaveRepository.save(obj);
		System.out.println(res.toString());
		return "Leave applied";
	}

}
