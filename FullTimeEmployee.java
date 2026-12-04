package com.codenova.payroll.model;
import java.math.BigDecimal;
public final class FullTimeEmployee extends Employee {
 private final BigDecimal monthlySalary;
 public FullTimeEmployee(String id,String name,String dept,String designation,BigDecimal salary,BigDecimal taxRate,int absentDays){super(id,name,dept,designation,taxRate,absentDays);if(salary==null||salary.signum()<0)throw new IllegalArgumentException("Salary cannot be negative");this.monthlySalary=salary;}
 @Override public BigDecimal calculateGrossPay(){return monthlySalary;}
 public BigDecimal getMonthlySalary(){return monthlySalary;}
}
