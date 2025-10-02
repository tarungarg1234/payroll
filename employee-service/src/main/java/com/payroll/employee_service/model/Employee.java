package com.payroll.employee_service.model;
public class Employee {
    private String id;
    private String name;
    private String contact;
    private double salary;
    public Employee(){}
    public Employee(String id,String name,String contact,double salary){this.id=id;this.name=name;this.contact=contact;this.salary=salary;}
    public String getId(){return id;} public void setId(String id){this.id=id;}
    public String getName(){return name;} public void setName(String name){this.name=name;}
    public String getContact(){return contact;} public void setContact(String contact){this.contact=contact;}
    public double getSalary(){return salary;} public void setSalary(double salary){this.salary=salary;}
    @Override public String toString(){ return "Employee[id="+id+", name="+name+", contact="+contact+", salary="+salary+"]";}
}
