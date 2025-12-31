package com.shivamSinghal.elms_module.dto;

import java.time.LocalDateTime;

public interface ElmsEmployeeLeaveView {
    Integer getLeave_id();
    String getLeave_type();
    String getLeave_description();
    LocalDateTime getStart_date();
    LocalDateTime getEnd_date();
    Integer getNo_of_days();
    String getStatus();
    String getElms_employee_username();
}
