/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week10Theory.Example03;

/**
 *
 * @author ali.nizam
 */
public class Manager extends Employee{

    @Override
    public void setSalary(int salary) {
        System.out.println("Employee base salary="+super.salary);
        this.salary=salary;
    }

    public int getSalary() {
        System.out.println("Employee base salary="+super.salary);
        return salary;
    }
    
}
