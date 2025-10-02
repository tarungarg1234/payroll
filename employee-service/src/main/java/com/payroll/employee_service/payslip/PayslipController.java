package com.payroll.employee_service.payslip;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/payslips")
public class PayslipController {
    private final JdbcTemplate jdbc;
    public PayslipController(JdbcTemplate jdbc){ this.jdbc = jdbc; }
    @PostMapping
    public ResponseEntity<?> create(@RequestBody Payslip p){
        jdbc.update("INSERT INTO payslips (employee_id, month, gross, deductions, net) VALUES (?,?,?,?,?)", p.getEmployeeId(), p.getMonth(), p.getGross(), p.getDeductions(), p.getNet());
        return ResponseEntity.status(201).build();
    }
}
