package com.payroll.employee_service.payslip;
public class Payslip {
    private Long id; private String employeeId; private String month; private double gross; private double deductions; private double net;
    public Payslip(){} public Long getId(){return id;} public void setId(Long id){this.id=id;} public String getEmployeeId(){return employeeId;} public void setEmployeeId(String employeeId){this.employeeId=employeeId;} public String getMonth(){return month;} public void setMonth(String month){this.month=month;} public double getGross(){return gross;} public void setGross(double gross){this.gross=gross;} public double getDeductions(){return deductions;} public void setDeductions(double deductions){this.deductions=deductions;} public double getNet(){return net;} public void setNet(double net){this.net=net;}
}
