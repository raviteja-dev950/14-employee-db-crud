package com.raviteja.employee.dao;
import com.raviteja.employee.model.Employee;
import com.raviteja.employee.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    public List<Employee> getAllEmployees() throws Exception {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM employees ORDER BY id";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Employee(rs.getInt("id"), rs.getString("name"), rs.getString("email"),
                        rs.getString("department"), rs.getDouble("salary"), rs.getDate("join_date")));
            }
        }
        return list;
    }

    public void addEmployee(Employee emp) throws Exception {
        String sql = "INSERT INTO employees (id, name, email, department, salary) VALUES (emp_seq.NEXTVAL, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, emp.getName());
            ps.setString(2, emp.getEmail());
            ps.setString(3, emp.getDepartment());
            ps.setDouble(4, emp.getSalary());
            ps.executeUpdate();
            System.out.println("✅ Employee Added Successfully!");
        }
    }

    public void updateEmployee(Employee emp) throws Exception {
        String sql = "UPDATE employees SET name=?, email=?, department=?, salary=? WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, emp.getName());
            ps.setString(2, emp.getEmail());
            ps.setString(3, emp.getDepartment());
            ps.setDouble(4, emp.getSalary());
            ps.setInt(5, emp.getId());
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("✅ Employee Updated!");
            else System.out.println("❌ Employee ID Not Found!");
        }
    }

    public void deleteEmployee(int id) throws Exception {
        String sql = "DELETE FROM employees WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("✅ Employee Deleted!");
            else System.out.println("❌ Employee ID Not Found!");
        }
    }

    public Employee getById(int id) throws Exception {
        String sql = "SELECT * FROM employees WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Employee(rs.getInt("id"), rs.getString("name"), rs.getString("email"),
                        rs.getString("department"), rs.getDouble("salary"), rs.getDate("join_date"));
            }
        }
        return null;
    }
}