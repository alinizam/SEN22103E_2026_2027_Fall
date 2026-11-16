/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week08Theory.Example09;

/**
 *
 * @author ali.nizam
 */
public class Test {
    public static void main(String[] args) {
        Factory fsm=new Factory();
        Employee e=new Employee();
        e.salary=1;
        fsm.hireEmployee(e, 0); 
        System.out.println(fsm.getTotalSalary());
    }
    
}
