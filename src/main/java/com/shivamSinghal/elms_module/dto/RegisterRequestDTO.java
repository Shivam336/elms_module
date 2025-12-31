package com.shivamSinghal.elms_module.dto;

public class RegisterRequestDTO {
    private String elms_employee_username;
    private String elms_employee_password;
    private String elms_elms_employee_role; // optional, default ROLE_USER
    // getters & setters
	public RegisterRequestDTO() {
		super();
	}
	public RegisterRequestDTO(String elms_employee_username, String elms_employee_password,
			String elms_elms_employee_role) {
		super();
		this.elms_employee_username = elms_employee_username;
		this.elms_employee_password = elms_employee_password;
		this.elms_elms_employee_role = elms_elms_employee_role;
	}
	public String getElms_employee_username() {
		return elms_employee_username;
	}
	public void setElms_employee_username(String elms_employee_username) {
		this.elms_employee_username = elms_employee_username;
	}
	public String getElms_employee_password() {
		return elms_employee_password;
	}
	public void setElms_employee_password(String elms_employee_password) {
		this.elms_employee_password = elms_employee_password;
	}
	public String getElms_elms_employee_role() {
		return elms_elms_employee_role;
	}
	public void setElms_elms_employee_role(String elms_elms_employee_role) {
		this.elms_elms_employee_role = elms_elms_employee_role;
	}
	@Override
	public String toString() {
		return "RegisterRequestDTO [elms_employee_username=" + elms_employee_username + ", elms_employee_password="
				+ elms_employee_password + ", elms_elms_employee_role=" + elms_elms_employee_role + "]";
	}
	
    
    
}
