package com.payroll.employee_service.repository;
import com.payroll.employee_service.model.Employee;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.sql.ResultSet; import java.sql.SQLException; import java.util.List;
@Repository
public class EmployeeRepository {
    private final JdbcTemplate jdbc;
    public EmployeeRepository(JdbcTemplate jdbc){this.jdbc=jdbc;}
    private final RowMapper<Employee> mapper = new RowMapper<>(){
        @Override public Employee mapRow(ResultSet rs,int rowNum)throws SQLException{
            return new Employee(rs.getString("id"), rs.getString("name"), rs.getString("contact"), rs.getDouble("salary"));
        }
    };
    public Employee save(Employee e){
        // try insert; if exists update
        int updated = jdbc.update("UPDATE employees SET name=?, contact=?, salary=? WHERE id=?", e.getName(), e.getContact(), e.getSalary(), e.getId());
        if(updated==0){
            jdbc.update("INSERT INTO employees (id,name,contact,salary) VALUES (?,?,?,?)", e.getId(), e.getName(), e.getContact(), e.getSalary());
        }
        return e;
    }
    public List<Employee> findAll(){ return jdbc.query("SELECT id,name,contact,salary FROM employees", mapper); }
    public Employee findById(String id){ return jdbc.queryForObject("SELECT id,name,contact,salary FROM employees WHERE id=?", new Object[]{id}, mapper); }
    public void deleteById(String id){ jdbc.update("DELETE FROM employees WHERE id=?", id); }
}
