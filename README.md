

https://github.com/user-attachments/assets/abddfd66-e617-4113-afc1-067931bd6576

[README.md](https://github.com/user-attachments/files/35871801/README.md)
# Employee Payroll & Attendance System

A Java 17+ console application implementing CodeNova Batch 02 Task 1. It demonstrates inheritance, polymorphism, precise currency calculations, employee filtering, validation and CSV persistence.

## Features
- `Employee` base class with `FullTimeEmployee` and `HourlyEmployee` subclasses.
- Polymorphic gross-pay calculation.
- Tax deductions and attendance penalties.
- Search/filter by department, designation and employment type.
- CSV employee storage using UTF-8 and `BigDecimal` for money.
- Input validation for negative salary, hours and attendance values.

## Requirements
- JDK 17 or newer
- No external libraries

## Run
```bash
javac -d out $(find src -name "*.java")
java -cp out com.codenova.payroll.ui.Main
```
On Windows PowerShell, compile with:
```powershell
Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName } | Set-Content sources.txt
javac -d out @sources.txt
java -cp out com.codenova.payroll.ui.Main
```

The application loads `data/employees.csv`, prints payroll, supports filters and writes updates back to the CSV file. Run from the project root so the relative data path resolves.

## Payroll rules used in this sample
- Full-time gross pay = monthly base salary.
- Hourly gross pay = hourly rate × hours worked.
- Tax = gross pay × employee tax rate.
- Attendance penalty = absent days × fixed daily penalty.
- Net pay = gross pay − tax − attendance penalty.

These are configurable sample rules for demonstration, not statutory payroll/tax advice.

## Project structure
```text
src/com/codenova/payroll/
  model/       Employee, FullTimeEmployee, HourlyEmployee, PayrollRecord
  service/     PayrollService
  repository/  EmployeeRepository
  ui/          Main
 data/          employees.csv
```

## Demo
See `demo/` for a sample terminal run and the accompanying project walkthrough video supplied with this project package.


https://github.com/user-attachments/assets/cf472a1f-58af-4af7-a8dc-d4889e9c9602



https://github.com/user-attachments/assets/edb25718-37f0-44a7-aa67-599312723147



