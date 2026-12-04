package com.codenova.payroll.model;
import java.math.BigDecimal;
public record PayrollRecord(String employeeId,String employeeName,BigDecimal grossPay,BigDecimal tax,BigDecimal attendancePenalty,BigDecimal netPay) {}
