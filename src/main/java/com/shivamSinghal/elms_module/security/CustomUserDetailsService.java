package com.shivamSinghal.elms_module.security;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.shivamSinghal.elms_module.model.Elms_Employee;
import com.shivamSinghal.elms_module.respository.ElmsEmployeeRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private ElmsEmployeeRepository elmsEmployeeRepository;

    @Override
    public UserDetails loadUserByUsername(String elms_employee_username) throws UsernameNotFoundException {
    	Elms_Employee elms_employee = elmsEmployeeRepository.findByElmsEmployeeUsername(elms_employee_username);
       
        
    	if(elms_employee==null) throw new UsernameNotFoundException("User not found: " + elms_employee_username);
    	
        System.out.println(elms_employee.getElms_elms_employee_role());
        
        List<GrantedAuthority> authorities = Arrays.stream(elms_employee.getElms_elms_employee_role().split(",")) .map(SimpleGrantedAuthority::new) .collect(Collectors.toList());

        System.out.println(authorities.toString());
        return new org.springframework.security.core.userdetails.User(
        		elms_employee.getElms_employee_username(),
        		elms_employee.getElms_employee_password(),
                authorities //Collections.singleton(new SimpleGrantedAuthority(user.getRole()))
        );
    }
}
