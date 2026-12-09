/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week12Lab.EmployeePackage;

import java.util.ArrayList;

/**
 *
 * @author ali.nizam
 */
public class Department {
    ArrayList<Employee> employees=new ArrayList<>();
    void displayOfficerAddress(){
            for (Employee employee : employees) {
                if (employee.isOfficer()){
                    for (String address : employee.addresses) {
                        System.out.println(address);
                    }
                }
            }

    }
    
    Employee getMaxSalaryEmployee(){
        Employee maxEmployee=employees.get(0);
        for (Employee employee : employees) {
            if (employee.getEmployeeSalary()>maxEmployee.getEmployeeSalary()){
                maxEmployee=employee;
            }
        }
        return maxEmployee;
    }
}
