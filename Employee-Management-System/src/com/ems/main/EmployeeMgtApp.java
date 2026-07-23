package com.ems.main;

import java.util.Scanner;

import com.ems.dao.EmployeeDAO;
import com.ems.model.Address;
import com.ems.model.Department;
import com.ems.model.Employee;
import com.ems.model.FullTimeEmployee;
import com.ems.service.EmployeeService;

public class EmployeeMgtApp {

    public static void main(String[] args) {

        EmployeeService service = new EmployeeService();
        EmployeeDAO dao = new EmployeeDAO();

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Number of Employees:");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {

            System.out.println("\n===== Employee " + i + " =====");

            System.out.println("Enter Employee ID:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Employee Name:");
            String name = sc.nextLine();

            System.out.println("Choose Department");
            System.out.println("1. IT");
            System.out.println("2. ADMIN");
            System.out.println("3. HR");
            System.out.println("4. SALES");

            int deptChoice = sc.nextInt();
            sc.nextLine();

            Department department = null;

            switch (deptChoice) {

                case 1:
                    department = Department.IT;
                    break;

                case 2:
                    department = Department.ADMIN;
                    break;

                case 3:
                    department = Department.HR;
                    break;

                case 4:
                    department = Department.SALES;
                    break;

                default:
                    System.out.println("Invalid Department");
                    i--;
                    continue;
            }

            System.out.println("Enter City:");
            String city = sc.nextLine();

            System.out.println("Enter State:");
            String state = sc.nextLine();

            System.out.println("Enter Pincode:");
            String pincode = sc.nextLine();

            System.out.println("Enter Salary:");
            double salary = sc.nextDouble();
            sc.nextLine();

            Address address = new Address(
                    city,
                    state,
                    pincode);

            Employee emp = new FullTimeEmployee(
                    id,
                    name,
                    department,
                    address,
                    salary);

            service.addEmployee(emp);

            // Save to MySQL
            dao.saveEmployee(emp);
        }

        System.out.println("\n===== ALL EMPLOYEES =====");
        service.displayEmployees();

        System.out.println();
        service.totalSalaryExpense();

        sc.close();
    }
}