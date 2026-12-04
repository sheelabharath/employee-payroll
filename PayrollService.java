package com.codenova.payroll.service;
import com.codenova.payroll.model.*; import java.math.*; import java.util.*; import java.util.stream.Collectors;
public class PayrollService {
 private final BigDecimal dailyPenalty;
 public PayrollService(BigDecimal dailyPenalty){if(dailyPenalty==null||dailyPenalty.signum()<0)throw new IllegalArgumentException("Penalty cannot be negative");this.dailyPenalty=dailyPenalty;}
 public PayrollRecord calculate(Employee e){BigDecimal gross=e.calculateGrossPay().setScale(2,RoundingMode.HALF_UP);BigDecimal tax=gross.multiply(e.getTaxRate()).setScale(2,RoundingMode.HALF_UP);BigDecimal penalty=dailyPenalty.multiply(BigDecimal.valueOf(e.getAbsentDays())).setScale(2,RoundingMode.HALF_UP);BigDecimal net=gross.subtract(tax).subtract(penalty).max(BigDecimal.ZERO).setScale(2,RoundingMode.HALF_UP);return new PayrollRecord(e.getId(),e.getName(),gross,tax,penalty,net);}
 public List<Employee> filter(List<Employee> employees,String department,String designation,String type){return employees.stream().filter(e->department==null||department.isBlank()||e.getDepartment().equalsIgnoreCase(department)).filter(e->designation==null||designation.isBlank()||e.getDesignation().equalsIgnoreCase(designation)).filter(e->type==null||type.isBlank()||e.getEmploymentType().equalsIgnoreCase(type)).collect(Collectors.toList());}
 public List<PayrollRecord> calculateAll(List<Employee> employees){return employees.stream().map(this::calculate).toList();}
}
