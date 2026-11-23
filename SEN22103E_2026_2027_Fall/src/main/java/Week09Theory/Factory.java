/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week09Theory;

import Week09Lab.*;

/**
 *
 * @author ali.nizam
 */
public class Factory {
    Employee[] employees;
    int salaries[]={1000,2000,3000,1500};
    Factory(){
        employees = new Employee[]{
            new Employee("Samet","Kasikci","HR", 500000),
            new Employee("Yusuf","Ozaydin","Developer",90000),
            new Employee("Ahmet","AK","Developer",150000)  
        };
    }
    int getMaxSalary(){
        int maxSalary=0;
        for (int salary : salaries) {
             if (salary>maxSalary){
                 maxSalary=salary;
             }
        }
        return maxSalary;
    }
    
     Employee getMaxSalaryEmployee(String title){
        Employee maxEmployee=null;
        int maxSalary=0;
        for (Employee employee : employees) {
            if (employee.Title==title && employee.Salary>maxSalary){
                maxEmployee=employee;
            }
        }
        return maxEmployee;
    }
    Employee getMaxSalaryEmployee1(String title){
        Employee maxEmployee=null;
        int maxSalary=0;
        for (Employee employee : employees) {
            if (employee.Title==title && employee.Salary>maxSalary){
                maxEmployee=employee;
            }
        }
        return maxEmployee;
    }
    //employee's manger's name with employee parameter
    String getManagerName(Employee e){
        return e.manager.FirstName+" "+e.manager.LastName;
    }
    //employee's manager's departmentname with employee parameter
    String getManagerDepartmentName(Employee e){
        return e.manager.deparment.departmentName;
    }
     
    
}
