package com.shivamSinghal.elms_module.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shivamSinghal.elms_module.dto.AuthResponseDTO;
import com.shivamSinghal.elms_module.dto.LoginRequestDTO;
import com.shivamSinghal.elms_module.dto.RegisterRequestDTO;
import com.shivamSinghal.elms_module.model.Elms_Employee;
import com.shivamSinghal.elms_module.respository.ElmsEmployeeRepository;
import com.shivamSinghal.elms_module.security.CustomUserDetailsService;
import com.shivamSinghal.elms_module.security.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private CustomUserDetailsService userDetailsService;
    @Autowired
    private ElmsEmployeeRepository elmsEmployeeRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody LoginRequestDTO loginRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getElms_employee_username(), loginRequest.getElms_employee_password())
        );

        final UserDetails userDetails = userDetailsService.loadUserByUsername(loginRequest.getElms_employee_username());
        final String jwt = jwtUtil.generateToken(userDetails);
        System.out.println("JWT: "+jwt);
        return ResponseEntity.ok(new AuthResponseDTO(jwt, 900));
    }

    
}
