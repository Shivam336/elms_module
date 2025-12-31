package com.shivamSinghal.elms_module.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
@Entity
public class Elms_Employee_Leave {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer leave_id;
	private String leave_type;
	private String leave_description;
	private LocalDateTime start_date;
	private LocalDateTime end_date;
	private Integer no_of_days;
	private String status;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "elms_employee_username", referencedColumnName = "elms_employee_username")
	private Elms_Employee elms_employee;

	public Elms_Employee_Leave() {
		super();
	}

	public Elms_Employee_Leave(Integer leave_id, String leave_type, String leave_description, LocalDateTime start_date,
			LocalDateTime end_date, Integer no_of_days, String status) {
		super();
		this.leave_id = leave_id;
		this.leave_type = leave_type;
		this.leave_description = leave_description;
		this.start_date = start_date;
		this.end_date = end_date;
		this.no_of_days = no_of_days;
		this.status = status;
	}

	public Integer getLeave_id() {
		return leave_id;
	}

	public void setLeave_id(Integer leave_id) {
		this.leave_id = leave_id;
	}

	public String getLeave_type() {
		return leave_type;
	}

	public void setLeave_type(String leave_type) {
		this.leave_type = leave_type;
	}

	public String getLeave_description() {
		return leave_description;
	}

	public void setLeave_description(String leave_description) {
		this.leave_description = leave_description;
	}

	public LocalDateTime getStart_date() {
		return start_date;
	}

	public void setStart_date(LocalDateTime start_date) {
		this.start_date = start_date;
	}

	public LocalDateTime getEnd_date() {
		return end_date;
	}

	public void setEnd_date(LocalDateTime end_date) {
		this.end_date = end_date;
	}

	public Integer getNo_of_days() {
		return no_of_days;
	}

	public void setNo_of_days(Integer no_of_days) {
		this.no_of_days = no_of_days;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Elms_Employee getElms_employee() {
		return elms_employee;
	}

	public void setElms_employee(Elms_Employee elms_employee) {
		this.elms_employee = elms_employee;
	}

	@Override
	public String toString() {
		return "Elms_Employee_Leave [leave_id=" + leave_id + ", leave_type=" + leave_type + ", leave_description="
				+ leave_description + ", start_date=" + start_date + ", end_date=" + end_date + ", no_of_days="
				+ no_of_days + ", status=" + status + "]";
	}

	
	
	

	
}
