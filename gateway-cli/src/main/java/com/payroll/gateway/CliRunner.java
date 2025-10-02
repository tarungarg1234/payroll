package com.payroll.gateway;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import java.util.*;
@Component
public class CliRunner implements CommandLineRunner {
    private final RestTemplate rest;
    private final Scanner sc = new Scanner(System.in);
    public CliRunner(RestTemplate rest){ this.rest = rest; }
    @Override public void run(String... args) throws Exception {
        String empBase = System.getenv().getOrDefault("EMP_URL","http://localhost:8081");
        String attBase = System.getenv().getOrDefault("ATT_URL","http://localhost:8082");
        while(true){
            System.out.println("\n=== Payroll CLI Menu ===");
            System.out.println("1. Employee Management");
            System.out.println("2. Attendance Management");
            System.out.println("3. Payroll");
            System.out.println("4. Exit");
            System.out.print("Choose an option: "); String opt=sc.nextLine().trim();
            if(opt.equals("1")) employeeMenu(empBase);
            else if(opt.equals("2")) attendanceMenu(attBase);
            else if(opt.equals("3")) payrollMenu(empBase, attBase);
            else if(opt.equals("4")) { System.out.println("Exiting. Bye!"); break; }
            else System.out.println("Invalid");
        }
    }
    private void employeeMenu(String empBase){
        while(true){
            System.out.println("\n--- Employee Management ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Back");
            System.out.print("Choose: "); String c=sc.nextLine().trim();
            try{
                if(c.equals("1")){
                    System.out.print("Enter Employee ID: "); String id=sc.nextLine().trim();
                    System.out.print("Enter Name: "); String name=sc.nextLine().trim();
                    System.out.print("Enter Contact Number: "); String contact=sc.nextLine().trim();
                    System.out.print("Enter Salary: "); String salary=sc.nextLine().trim();
                    Employee emp=new Employee(id,name,contact,Double.parseDouble(salary));
                    Employee saved = rest.postForObject(empBase + "/employees", emp, Employee.class);
                    System.out.println("Created: " + saved);
                } else if(c.equals("2")){
                    ResponseEntity<Employee[]> r = rest.getForEntity(empBase + "/employees", Employee[].class);
                    Employee[] arr = r.getBody(); if(arr==null||arr.length==0) System.out.println("(no employees)"); else for(Employee e: arr) System.out.println("ID: "+e.getId()+" | Name: "+e.getName()+" | Contact: "+e.getContact()+" | Salary: "+String.format("%.2f",e.getSalary()));
                } else if(c.equals("3")){
                    System.out.print("Enter Employee ID: "); String id=sc.nextLine().trim();
                    System.out.print("Enter Name: "); String name=sc.nextLine().trim();
                    System.out.print("Enter Contact Number: "); String contact=sc.nextLine().trim();
                    System.out.print("Enter Salary: "); String salary=sc.nextLine().trim();
                    Employee emp=new Employee(id,name,contact,Double.parseDouble(salary));
                    rest.put(empBase + "/employees/" + id, emp); System.out.println("Updated.");
                } else if(c.equals("4")){
                    System.out.print("Enter Employee ID: "); String id=sc.nextLine().trim();
                    rest.delete(empBase + "/employees/" + id); System.out.println("Deleted.");
                } else if(c.equals("5")) return; else System.out.println("Invalid");
            }catch(Exception ex){ System.out.println("Error: " + ex.getMessage()); }
        }
    }
    private void attendanceMenu(String attBase){
        while(true){
            System.out.println("\n--- Attendance Management ---");
            System.out.println("1. Mark Attendance");
            System.out.println("2. View Attendance");
            System.out.println("3. Back");
            System.out.print("Choose: "); String c=sc.nextLine().trim();
            try{
                if(c.equals("1")){
                    System.out.print("Enter Employee ID: "); String id=sc.nextLine().trim();
                    System.out.print("Enter Date (YYYY-MM-DD): "); String date=sc.nextLine().trim();
                    System.out.print("Mark (P/A): "); String status=sc.nextLine().trim().toUpperCase();
                    Attendance a=new Attendance(); a.setEmployeeId(id); a.setDate(date); a.setStatus(status);
                    rest.postForEntity(attBase + "/attendance", a, Void.class); System.out.println("Marked.");
                } else if(c.equals("2")){
                    System.out.print("Enter Employee ID: "); String id=sc.nextLine().trim();
                    ResponseEntity<Attendance[]> r = rest.getForEntity(attBase + "/attendance/" + id, Attendance[].class);
                    Attendance[] arr = r.getBody(); if(arr==null||arr.length==0) System.out.println("(no attendance)"); else for(Attendance a: arr) System.out.println(a);
                } else if(c.equals("3")) return; else System.out.println("Invalid");
            }catch(Exception ex){ System.out.println("Error: " + ex.getMessage()); }
        }
    }
    private void payrollMenu(String empBase, String attBase){
        try{
            System.out.print("Enter Employee ID: "); String id=sc.nextLine().trim();
            System.out.print("Enter Month (YYYY-MM): "); String month=sc.nextLine().trim();
            Employee emp = rest.getForObject(empBase + "/employees/" + id, Employee.class);
            double salary = emp.getSalary();
            String from = month + "-01", to = month + "-31";
            Attendance[] attendance = rest.getForObject(attBase + "/attendance/" + id + "?from=" + from + "&to=" + to, Attendance[].class);
            int present=0; if(attendance!=null){ for(Attendance a: attendance) if("P".equals(a.getStatus())) present++; }
            double days=30.0; double deductions = ((days - present)/days)*salary; double net = salary - deductions;
            System.out.println("Payslip: Gross="+String.format("%.2f",salary)+" Deductions="+String.format("%.2f",deductions)+" Net="+String.format("%.2f",net));
            Map<String,Object> p = new HashMap<>(); p.put("employeeId", id); p.put("month", month); p.put("gross", salary); p.put("deductions", deductions); p.put("net", net);
            rest.postForEntity(empBase + "/payslips", p, Void.class); System.out.println("Stored payslip."); 
        }catch(Exception ex){ System.out.println("Error generating payslip: " + ex.getMessage()); }
    }
}
