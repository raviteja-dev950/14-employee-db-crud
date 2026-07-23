package com.raviteja.employee;

import com.raviteja.employee.model.Employee;
import com.raviteja.employee.service.EmployeeService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EmployeeService service = new EmployeeService();
        Scanner sc = new Scanner(System.in);
        System.out.println("Employee DB CRUD - Oracle 11g | Project 14");
        while (true) {
            System.out.println("\n1. Show All Employees");
            System.out.println("2. Add Employee");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Search by ID");
            System.out.println("6. Exit");
            System.out.print("Choose: ");
            int ch = sc.nextInt();
            sc.nextLine();
            try {
                switch (ch) {
                    case 1:
                        service.showAll();
                        break;
                    case 2:
                        System.out.print("Name: ");
                        String name = sc.nextLine();
                        System.out.print("Email: ");
                        String email = sc.nextLine();
                        System.out.print("Department: ");
                        String dept = sc.nextLine();
                        System.out.print("Salary: ");
                        double sal = sc.nextDouble();
                        service.add(new Employee(name, email, dept, sal));
                        break;
                    case 3:
                        System.out.print("ID to Update: ");
                        int uid = sc.nextInt();
                        sc.nextLine();
                        System.out.print("New Name: ");
                        String uname = sc.nextLine();
                        System.out.print("New Email: ");
                        String uemail = sc.nextLine();
                        System.out.print("New Dept: ");
                        String udept = sc.nextLine();
                        System.out.print("New Salary: ");
                        double usal = sc.nextDouble();
                        Employee e = new Employee(uname, uemail, udept, usal);
                        e.setId(uid);
                        service.update(e);
                        break;
                    case 4:
                        System.out.print("ID to Delete: ");
                        int did = sc.nextInt();
                        service.delete(did);
                        break;
                    case 5:
                        System.out.print("ID to Search: ");
                        int sid = sc.nextInt();
                        Employee se = service.search(sid);
                        if (se != null) {
                            System.out.println(se);
                        } else {
                            System.out.println("Not Found");
                        }
                        break;
                    case 6:
                        System.out.println("Bye! Project 14 Completed!");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid Choice!");
                        break;
                }
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
                ex.printStackTrace();
            }
        }
    }
}