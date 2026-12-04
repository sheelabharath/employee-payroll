package com.codenova.payroll.model;
import java.math.BigDecimal;
public final class HourlyEmployee extends Employee {
 private final BigDecimal hourlyRate; private final BigDecimal hoursWorked;
 public HourlyEmployee(String id,String name,String dept,String designation,BigDecimal rate,BigDecimal hours,BigDecimal taxRate,int absentDays){super(id,name,dept,designation,taxRate,absentDays);if(rate==null||rate.signum()<0||hours==null||hours.signum()<0||hours.compareTo(new BigDecimal("744"))>0)throw new IllegalArgumentException("Rate and hours must be valid (0–744 hours)");hourlyRate=rate;hoursWorked=hours;}
 @Override public BigDecimal calculateGrossPay(){return hourlyRate.multiply(hoursWorked);}
 public BigDecimal getHourlyRate(){return hourlyRate;} public BigDecimal getHoursWorked(){return hoursWorked;}
}
