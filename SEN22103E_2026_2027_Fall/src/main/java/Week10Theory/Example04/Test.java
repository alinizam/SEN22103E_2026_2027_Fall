/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week10Theory.Example04;

/**
 *
 * @author ali.nizam
 */
public class Test {
    public static void main(String[] args) {
        Employee e=new Employee();
        e.hireDate=1999;
        System.out.println(e.getSalary());
        Manager m=new Manager();
        m.hireDate=1999;
        System.out.println(m.getSalary());
        Worker w=new Worker();
        w.hireDate=1999;
        System.out.println(w.getSalary());
        
    }
}
