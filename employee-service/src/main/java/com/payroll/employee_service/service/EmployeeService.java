package com.payroll.employee_service.service;
import com.payroll.employee_service.model.Employee;
import com.payroll.employee_service.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class EmployeeService{
    private final EmployeeRepository repo;
    public EmployeeService(EmployeeRepository repo){this.repo=repo;}
    public Employee save(Employee e){ return repo.save(e); }
    public List<Employee> list(){ return repo.findAll(); }
    public Employee get(String id){ return repo.findById(id); }
    public void delete(String id){ repo.deleteById(id); }
}
