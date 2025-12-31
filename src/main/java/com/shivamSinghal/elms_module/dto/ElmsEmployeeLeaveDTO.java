package com.shivamSinghal.elms_module.dto;

import java.time.LocalDateTime;

public class ElmsEmployeeLeaveDTO {
	private String leave_type;
	private String leave_description;
	private LocalDateTime start_date;
	private LocalDateTime end_date;
	private Integer no_of_days;
	private String status;
	private String elms_employee_username;
	public ElmsEmployeeLeaveDTO() {
		super();
	}
	public ElmsEmployeeLeaveDTO(String leave_type, String leave_description, LocalDateTime start_date,
			LocalDateTime end_date, Integer no_of_days, String status, String elms_employee_username) {
		super();
		this.leave_type = leave_type;
		this.leave_description = leave_description;
		this.start_date = start_date;
		this.end_date = end_date;
		this.no_of_days = no_of_days;
		this.status = status;
		this.elms_employee_username = elms_employee_username;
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
	public String getElms_employee_username() {
		return elms_employee_username;
	}
	public void setElms_employee_username(String elms_employee_username) {
		this.elms_employee_username = elms_employee_username;
	}
	@Override
	public String toString() {
		return "ElmsEmployeeLeaveDTO [leave_type=" + leave_type + ", leave_description=" + leave_description
				+ ", start_date=" + start_date + ", end_date=" + end_date + ", no_of_days=" + no_of_days + ", status="
				+ status + ", elms_employee_username=" + elms_employee_username + "]";
	}
	
	
}
