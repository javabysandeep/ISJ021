package com.itshaala.ems.repository;

import com.itshaala.ems.model.Employee;
import lombok.AllArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@AllArgsConstructor
public class EmployeeRepository {
    private JdbcTemplate jdbcTemplate;

    public List<Employee> findAll() {
        return jdbcTemplate.query("select * from employee",
                (rs, n) ->
                        new Employee(
                                rs.getInt("id"),
                                rs.getString("name"),
                                rs.getDouble("salary"))
        );
    }
}
