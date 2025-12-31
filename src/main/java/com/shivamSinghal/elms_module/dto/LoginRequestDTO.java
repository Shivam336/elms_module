package com.shivamSinghal.elms_module.dto;

public class LoginRequestDTO {
    private String elms_employee_username;
    private String elms_employee_password;
    // getters & setters
	public LoginRequestDTO() {
		super();
	}
	public LoginRequestDTO(String elms_employee_username, String elms_employee_password) {
		super();
		this.elms_employee_username = elms_employee_username;
		this.elms_employee_password = elms_employee_password;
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
	@Override
	public String toString() {
		return "LoginRequestDTO [elms_employee_username=" + elms_employee_username + ", elms_employee_password="
				+ elms_employee_password + "]";
	}
	
	
}

