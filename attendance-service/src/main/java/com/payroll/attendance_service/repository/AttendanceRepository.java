package com.payroll.attendance_service.repository;
import com.payroll.attendance_service.model.Attendance;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.sql.ResultSet; import java.sql.SQLException; import java.util.List;
@Repository
public class AttendanceRepository {
    private final JdbcTemplate jdbc;
    public AttendanceRepository(JdbcTemplate jdbc){ this.jdbc=jdbc; }
    private final RowMapper<Attendance> mapper = new RowMapper<Attendance>(){
        @Override public Attendance mapRow(ResultSet rs,int rowNum)throws SQLException{
            Attendance a=new Attendance();
            a.setId(rs.getLong("id"));
            a.setEmployeeId(rs.getString("employee_id"));
            a.setDate(rs.getString("date"));
            a.setStatus(rs.getString("status"));
            return a;
        }
    };
    public void add(Attendance a){ jdbc.update("INSERT INTO attendance (employee_id,date,status) VALUES (?,?,?)", a.getEmployeeId(), a.getDate(), a.getStatus()); }
    public java.util.List<Attendance> findByEmployee(String empId, String from, String to){
        String sql="SELECT id,employee_id,date,status FROM attendance WHERE employee_id=?";
        Object[] params = new Object[]{empId};
        if(from!=null && to!=null){
            sql += " AND date BETWEEN ? AND ?";
            params = new Object[]{empId, from, to};
        }
        return jdbc.query(sql, params, mapper);
    }
}
