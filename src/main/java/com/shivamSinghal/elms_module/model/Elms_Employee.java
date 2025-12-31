package com.shivamSinghal.elms_module.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;


@Entity
public class Elms_Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer elms_employee_id;
	
	@Column(nullable = false)
	private String elms_employee_username;
	
	@Column(nullable = false)
	private String elms_employee_password;
	
	@Column(nullable = false)
	private String elms_elms_employee_role;
	
	
	@OneToMany(mappedBy = "elms_employee")
	private List<Elms_Employee_Leave> elms_employee_leave_list=new ArrayList<>();


	public Elms_Employee() {
		super();
	}


	public Elms_Employee(Integer elms_employee_id, String elms_employee_username, String elms_employee_password,
			String elms_elms_employee_role) {
		super();
		this.elms_employee_id = elms_employee_id;
		this.elms_employee_username = elms_employee_username;
		this.elms_employee_password = elms_employee_password;
		this.elms_elms_employee_role = elms_elms_employee_role;
	}


	public Integer getElms_employee_id() {
		return elms_employee_id;
	}


	public void setElms_employee_id(Integer elms_employee_id) {
		this.elms_employee_id = elms_employee_id;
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


	public List<Elms_Employee_Leave> getElms_employee_leave_list() {
		return elms_employee_leave_list;
	}


	public void setElms_employee_leave_list(List<Elms_Employee_Leave> elms_employee_leave_list) {
		this.elms_employee_leave_list = elms_employee_leave_list;
	}


	@Override
	public String toString() {
		return "Elms_Employee [elms_employee_id=" + elms_employee_id + ", elms_employee_username="
				+ elms_employee_username + ", elms_employee_password=" + elms_employee_password
				+ ", elms_elms_employee_role=" + elms_elms_employee_role + "]";
	}


	public Elms_Employee orElseThrow(Object object) {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	
	
		
}
