package com.shivamSinghal.elms_module.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.shivamSinghal.elms_module.dto.ElmsEmployeeLeaveView;
import com.shivamSinghal.elms_module.dto.RegisterRequestDTO;
import com.shivamSinghal.elms_module.model.Elms_Employee;
import com.shivamSinghal.elms_module.respository.ElmsEmployeeLeaveRepository;
import com.shivamSinghal.elms_module.respository.ElmsEmployeeRepository;
import com.shivamSinghal.elms_module.security.CustomUserDetailsService;
import com.shivamSinghal.elms_module.security.JwtUtil;

@RestController
@RequestMapping("/admin")
public class AdminController {
	
    @Autowired
    private ElmsEmployeeRepository elmsEmployeeRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
	ElmsEmployeeLeaveRepository elmsEmployeeLeaveRepository;
	
	@PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/dashboard")
    public String adminDashboard() {
        return "This is ADMIN dashboard data";
    }
	
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequestDTO registerRequest) {
        if (elmsEmployeeRepository.findByElmsEmployeeUsername(registerRequest.getElms_employee_username())!=null) {
            return ResponseEntity.badRequest().body("Username already exists");
        }

        Elms_Employee elms_employee = new Elms_Employee();
        elms_employee.setElms_employee_username(registerRequest.getElms_employee_username());
        elms_employee.setElms_employee_password(passwordEncoder.encode(registerRequest.getElms_employee_password()));
        elms_employee.setElms_elms_employee_role(registerRequest.getElms_elms_employee_role() != null ? registerRequest.getElms_elms_employee_role() : "ROLE_USER");

        elmsEmployeeRepository.save(elms_employee);

        return ResponseEntity.ok("User registered successfully");
    }
	
	@PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/fetchPendingLeave")
    public ResponseEntity<List<ElmsEmployeeLeaveView>> fetchLeave(Authentication authentication) {
	
		 List<ElmsEmployeeLeaveView> res= elmsEmployeeLeaveRepository.getLeaveInfoDataByPending();
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(res);
    }
	
	
	@PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/fetchCompletedRequestLeave")
    public ResponseEntity<List<ElmsEmployeeLeaveView>> fetchCompletedRequestLeave() {
	
		 List<ElmsEmployeeLeaveView> res= elmsEmployeeLeaveRepository.getLeaveInfoDataByCompleted();
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(res);
    }
	
	@PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/approveLeave/{currentLeaveId}")
    public ResponseEntity<Integer> approveLeave(@PathVariable String currentLeaveId) {
	
		int res=elmsEmployeeLeaveRepository.approveLeaveInfoDataByLeaveId(currentLeaveId);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(res);
    }
	
	@PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/rejectLeave/{currentLeaveId}")
    public ResponseEntity<Integer> rejectLeave(@PathVariable String currentLeaveId) {
	
		int res=elmsEmployeeLeaveRepository.rejectLeaveInfoDataByLeaveId(currentLeaveId);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(res);
    }
}

