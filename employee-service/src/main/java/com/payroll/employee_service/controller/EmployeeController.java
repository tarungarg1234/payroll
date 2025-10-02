package com.payroll.employee_service.controller;
import com.payroll.employee_service.model.Employee;
import com.payroll.employee_service.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeService service;
    public EmployeeController(EmployeeService service){ this.service = service; }
    @PostMapping
    public ResponseEntity<Employee> create(@RequestBody Employee e){
        Employee saved = service.save(e);
        return ResponseEntity.status(201).body(saved);
    }
    @GetMapping
    public List<Employee> list(){ return service.list(); }
    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable String id){
        try { return ResponseEntity.ok(service.get(id)); } catch(Exception ex){ return ResponseEntity.status(404).body("not found"); }
    }
    @PutMapping("/{id}")
    public ResponseEntity<Employee> update(@PathVariable String id, @RequestBody Employee e){
        e.setId(id);
        Employee saved = service.save(e);
        return ResponseEntity.ok(saved);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id){
        service.delete(id);
        return ResponseEntity.ok().build();
    }
}
