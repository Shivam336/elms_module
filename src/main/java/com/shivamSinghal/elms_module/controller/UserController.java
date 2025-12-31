package com.shivamSinghal.elms_module.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shivamSinghal.elms_module.dto.ElmsEmployeeLeaveDTO;
import com.shivamSinghal.elms_module.dto.ElmsEmployeeLeaveView;
import com.shivamSinghal.elms_module.respository.ElmsEmployeeLeaveRepository;
import com.shivamSinghal.elms_module.respository.ElmsEmployeeRepository;
import com.shivamSinghal.elms_module.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	UserService userService;
	
	@Autowired
	ElmsEmployeeLeaveRepository elmsEmployeeLeaveRepository;
	
	@Autowired
	ElmsEmployeeRepository elmsEmployeeRepository;
	
	@Autowired
    private PasswordEncoder passwordEncoder;
	
	@PreAuthorize("hasRole('USER')")
    @GetMapping("/profile")
    public String userProfile() {
        return "This is USER profile data";
    }
	
	@PreAuthorize("hasRole('USER')")
    @PostMapping("/applyLeave")
    public ResponseEntity<String> applyLeave(@RequestBody ElmsEmployeeLeaveDTO elmsEmployeeLeaveDto) {
		System.out.println(elmsEmployeeLeaveDto.toString());
		String res=userService.applyLeaveService(elmsEmployeeLeaveDto);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(res);
    }
	
	@PreAuthorize("hasRole('USER')")
    @PostMapping("/updatePassword")
    public ResponseEntity<Integer> updatePassword(@RequestBody Map<String,String> payload,Authentication authentication) {
//		System.out.println(elmsEmployeeLeaveDto.toString());
//		String res=userService.applyLeaveService(elmsEmployeeLeaveDto);
		String currentPassword = payload.get("currentPassword");
		String newPassword = passwordEncoder.encode(payload.get("newPassword"));
		int res=elmsEmployeeRepository.updatePasswordOfEmployee(newPassword,authentication.getName());
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(res);
    }
	
	@PreAuthorize("hasRole('USER')")
    @GetMapping("/fetchLeave")
    public ResponseEntity<List<ElmsEmployeeLeaveView>> fetchLeave(Authentication authentication) {
	
		 List<ElmsEmployeeLeaveView> res= elmsEmployeeLeaveRepository.getLeaveInfoDataByEmployeeUsername(authentication.getName());
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(res);
    }
	
	
	
	
}