/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week11Theory.Example07;

/**
 *
 * @author ali.nizam
 */
public class Employee {
    String name;
    private int salary;
    private int age;
    public void setSalary(int salary) {
        if (salary>30000){
            this.salary = salary;
        }
    }
    
    String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    
    
}
