package com.crud.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.crud.model.Employee;

@Repository
public class EmployeeDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // Insert
    public int save(Employee emp) {

        String sql =
        "insert into employee(name,email,salary) values(?,?,?)";

        return jdbcTemplate.update(
                sql,
                emp.getName(),
                emp.getEmail(),
                emp.getSalary()
                );
    }

    // Update
    public int update(Employee emp) {

        String sql =
        "update employee set name=?,email=?,salary=? where id=?";

        return jdbcTemplate.update(
                sql,
                emp.getName(),
                emp.getEmail(),
                emp.getSalary(),
                emp.getId()
                );
    }

    // Delete
    public int delete(int id) {

        String sql =
        "delete from employee where id=?";

        return jdbcTemplate.update(sql, id);
    }

    // Get By Id
    public Employee getEmployeeById(int id) {

        String sql =
        "select * from employee where id=?";

        return jdbcTemplate.queryForObject(
                sql,
                new Object[]{id},
                new RowMapper<Employee>() {

                    @Override
                    public Employee mapRow(
                            ResultSet rs,
                            int rowNum)
                            throws SQLException {

                        Employee e = new Employee();

                        e.setId(rs.getInt("id"));
                        e.setName(rs.getString("name"));
                        e.setEmail(rs.getString("email"));
                        e.setSalary(rs.getDouble("salary"));

                        return e;
                    }
                });
    }

    // Get All
    public List<Employee> getAllEmployees() {

        String sql = "select * from employee";

        return jdbcTemplate.query(
                sql,
                new RowMapper<Employee>() {

                    @Override
                    public Employee mapRow(
                            ResultSet rs,
                            int rowNum)
                            throws SQLException {

                        Employee e = new Employee();

                        e.setId(rs.getInt("id"));
                        e.setName(rs.getString("name"));
                        e.setEmail(rs.getString("email"));
                        e.setSalary(rs.getDouble("salary"));

                        return e;
                    }
                });
    }
}