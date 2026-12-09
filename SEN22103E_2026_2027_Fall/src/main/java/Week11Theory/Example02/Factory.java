/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week11Theory.Example02;

import Week11Lab.*;
import java.util.ArrayList;

/**
 *
 * @author ali.nizam
 */
public class Factory {

    ArrayList<Employee> employees = new ArrayList<>();

    void addEmployee(String firstName, String lastName, Role role, String type) {
        if (type.equals("Employee")) {
            employees.add(new Employee(firstName, lastName, role));
        } else if (type.equals("Manager")) {
            employees.add(new Manager(firstName, lastName, role));
        }

    }

    int getTotalCommission() {
        int total = 0;
        for (Employee employee : employees) {
            if (employee instanceof Manager) {
                total += ((Manager) employee).commmission;
            }
        }
        return total;
    }
    void displayEmployeeTypeNumbers(){
        int managerNumber=0;
        int employeeNumber=0;
        for (Employee employee : employees) {
            if (employee instanceof Manager){
                managerNumber++;
            }
            if (employee instanceof Employee) {
                employeeNumber++;
            }
            
        }
        System.out.println("Employee Number = "+employeeNumber);
        System.out.println("Manager Number = "+managerNumber);
    
    }

    void printEmployeeNumberInRole() {
        for (Role role : Role.roles) {
            int count = 0;
            for (Employee employee : employees) {
                if (employee.role == role) {
                    count++;
                }
            }
            System.out.println(role.roleName + " : " + count);
        }

    }
}
