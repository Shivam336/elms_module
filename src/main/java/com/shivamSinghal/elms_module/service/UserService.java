package com.shivamSinghal.elms_module.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shivamSinghal.elms_module.dao.UserServiceDao;
import com.shivamSinghal.elms_module.dto.ElmsEmployeeLeaveDTO;
import com.shivamSinghal.elms_module.model.Elms_Employee;
import com.shivamSinghal.elms_module.model.Elms_Employee_Leave;
import com.shivamSinghal.elms_module.respository.ElmsEmployeeRepository;

@Service
public class UserService {
	
	@Autowired
	UserServiceDao userServiceDao;
	
	@Autowired
	ElmsEmployeeRepository elmsEmployeeRepository;

	public String applyLeaveService(ElmsEmployeeLeaveDTO elmsEmployeeLeaveDto) {
		Elms_Employee_Leave obj=new Elms_Employee_Leave();
		obj.setLeave_type(elmsEmployeeLeaveDto.getLeave_type());
		obj.setLeave_description(elmsEmployeeLeaveDto.getLeave_description());
		obj.setStart_date(elmsEmployeeLeaveDto.getStart_date());
		obj.setEnd_date(elmsEmployeeLeaveDto.getEnd_date());
		obj.setNo_of_days(elmsEmployeeLeaveDto.getNo_of_days());
		obj.setStatus(elmsEmployeeLeaveDto.getStatus());
		Elms_Employee ee=elmsEmployeeRepository.findByElmsEmployeeUsername(elmsEmployeeLeaveDto.getElms_employee_username());
		obj.setElms_employee(ee);
		
		String res=userServiceDao.applyLeaveDao(obj);
		
		return res;
	}

}
