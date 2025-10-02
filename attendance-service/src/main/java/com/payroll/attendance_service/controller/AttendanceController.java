package com.payroll.attendance_service.controller;
import com.payroll.attendance_service.model.Attendance;
import com.payroll.attendance_service.service.AttendanceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/attendance")
public class AttendanceController {
    private final AttendanceService service;
    public AttendanceController(AttendanceService service){ this.service = service; }
    @PostMapping public ResponseEntity<?> mark(@RequestBody Attendance a){
        try{ service.markAttendance(a); return ResponseEntity.status(201).build(); } catch(Exception ex){ return ResponseEntity.status(400).body(ex.getMessage()); }
    }
    @GetMapping("/{employeeId}") public List<Attendance> list(@PathVariable String employeeId, @RequestParam(required=false) String from, @RequestParam(required=false) String to){
        return service.findByEmployee(employeeId, from, to);
    }
}
