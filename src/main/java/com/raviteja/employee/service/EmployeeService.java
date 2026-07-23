package com.raviteja.employee.service;
import com.raviteja.employee.dao.EmployeeDAO;
import com.raviteja.employee.model.Employee;
import java.util.List;

public class EmployeeService {
    private EmployeeDAO dao = new EmployeeDAO();

    public void showAll() throws Exception {
        List<Employee> list = dao.getAllEmployees();
        System.out.println("\n==================================================================================");
        System.out.println("| ID   | Name            | Email                  | Department      | Salary   | Join Date  |");
        System.out.println("==================================================================================");
        for (Employee e : list) System.out.println(e);
        System.out.println("==================================================================================");
        System.out.println("Total Employees: " + list.size());
    }
    public void add(Employee e) throws Exception { dao.addEmployee(e); }
    public void update(Employee e) throws Exception { dao.updateEmployee(e); }
    public void delete(int id) throws Exception { dao.deleteEmployee(id); }
    public Employee search(int id) throws Exception { return dao.getById(id); }
}