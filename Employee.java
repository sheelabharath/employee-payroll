package com.codenova.payroll.model;
import java.math.BigDecimal;
import java.util.Objects;
public abstract class Employee {
 private final String id, name, department, designation;
 private final BigDecimal taxRate;
 private final int absentDays;
 protected Employee(String id,String name,String department,String designation,BigDecimal taxRate,int absentDays){
  this.id=required(id,"id"); this.name=required(name,"name"); this.department=required(department,"department"); this.designation=required(designation,"designation");
  if(taxRate==null||taxRate.signum()<0||taxRate.compareTo(BigDecimal.ONE)>0) throw new IllegalArgumentException("Tax rate must be between 0 and 1");
  if(absentDays<0) throw new IllegalArgumentException("Absent days cannot be negative");
  this.taxRate=taxRate; this.absentDays=absentDays;
 }
 private static String required(String v,String field){if(v==null||v.isBlank())throw new IllegalArgumentException(field+" is required");return v.trim();}
 public abstract BigDecimal calculateGrossPay();
 public String getId(){return id;} public String getName(){return name;} public String getDepartment(){return department;} public String getDesignation(){return designation;} public BigDecimal getTaxRate(){return taxRate;} public int getAbsentDays(){return absentDays;}
 public String getEmploymentType(){return getClass().getSimpleName();}
 @Override public boolean equals(Object o){return o instanceof Employee e&&id.equals(e.id);}
 @Override public int hashCode(){return Objects.hash(id);}
}
