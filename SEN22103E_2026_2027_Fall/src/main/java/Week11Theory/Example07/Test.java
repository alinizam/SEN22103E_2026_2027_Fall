/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week11Theory.Example07;

/**
 *
 * @author ali.nizam
 */
public class Test {
    public static void main(String[] args) {
        Employee e=new Manager();
        e.getName();
        int salary=50000;
       /* if (salary>30000){
            e.salary=salary;
        }
        
        Employee e1=new Employee();
        if (salary>30000){
            e1.salary=salary;
        }*/
       e.setSalary(1000000);
    }
}
