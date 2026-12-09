/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week12Lab.EmployeePackage;

import Week12Lab.JobPackage.Job;

/**
 *
 * @author ali.nizam
 */
public class Test {
    public static void main(String[] args) {
        Employee e=new Employee();
        e.jobs=new Job[]{new Job(),new SpecialJob()};
        System.out.println(e.getEmployeeSalary());
    }
}
