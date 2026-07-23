package com.ems.test;

import com.ems.dao.EmployeeDAO;
import com.ems.model.Address;
import com.ems.model.Department;
import com.ems.model.Employee;
import com.ems.model.FullTimeEmployee;

public class InsertTest {

    public static void main(String[] args) {

        Employee emp =
                new FullTimeEmployee(
                        100,
                        "Ramesh",
                        Department.ADMIN,
                        new Address(
                                "Erode",
                                "TN",
                                "638052"),
                        50000);

        EmployeeDAO dao =
                new EmployeeDAO();

        dao.saveEmployee(emp);
    }
}