/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week12Lab.EmployeePackage;

import Week12Lab.JobPackage.Job;
import Week12Lab.JobPackage.Manager;
import Week12Lab.JobPackage.Officer;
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
    
    ArrayList<String>getJobMax(){
        int maxManagerSalary=0,maxOfficerSalary=0;
        for (Employee employee : employees) {
            for (Job job : employee.jobs) {
                if (job instanceof Manager && maxManagerSalary<job.salary)
                    maxManagerSalary=job.salary;
                else if (job instanceof Officer && maxOfficerSalary<job.salary)
                    maxManagerSalary=job.salary;
                    
            }
        }
        ArrayList<String> jobMaxSalaries=new ArrayList<>();
        jobMaxSalaries.add("Manager = "+maxManagerSalary);
        jobMaxSalaries.add("Officer ="+maxOfficerSalary);   
        return jobMaxSalaries;
    }
}
