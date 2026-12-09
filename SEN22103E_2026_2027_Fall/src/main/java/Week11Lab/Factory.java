/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week11Lab;

import java.util.ArrayList;

/**
 *
 * @author ali.nizam
 */
public class Factory {
    ArrayList<Employee> employees=new ArrayList<>();
    ArrayList<Manager> managers=new ArrayList<>();
    void addEmployee(String firstName, String lastName,Role role, String type){
        if (type.equals("Employee")){
            employees.add(new Employee(firstName,lastName,role));
        }else if (type.equals("Manager")){
            managers.add(new Manager(firstName,lastName,role));
        }
    
    } 
    void printEmployeeNumberInRole(){
        for (Role role : Role.roles) {
            int count=0;
            for (Employee employee : employees) {
                if(employee.role==role){
                    count++;
                }
            }
            System.out.println(role.roleName+" : "+count);
        }
        
    } 
}










