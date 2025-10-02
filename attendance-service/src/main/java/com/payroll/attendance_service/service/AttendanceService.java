package com.payroll.attendance_service.service;
import com.payroll.attendance_service.model.Attendance;
import com.payroll.attendance_service.repository.AttendanceRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.List;
@Service
public class AttendanceService {
    private final AttendanceRepository repo;
    private final RestTemplate rest;
    public AttendanceService(AttendanceRepository repo, RestTemplate rest){ this.repo=repo; this.rest=rest; }
    private boolean employeeExists(String empId){
        try{
            rest.getForObject("http://localhost:8081/employees/"+empId, String.class);
            return true;
        }catch(Exception ex){ return false; }
    }
    public void markAttendance(Attendance a){
        if(!employeeExists(a.getEmployeeId())) throw new RuntimeException("Employee not found: " + a.getEmployeeId());
        repo.add(a);
    }
    public List<Attendance> findByEmployee(String empId, String from, String to){ return repo.findByEmployee(empId, from, to); }
}
