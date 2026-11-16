/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week08Lab.Example01;

/**
 *
 * @author ali.nizam
 */
public class Test {
    public static void main(String[] args) {
        Employee e=new Employee();
        e.firstName="Ahmet";
        e.lastName="Ak";
        e.displayName();
        System.out.println(e.findName());
        e.lengthOfEmployement=5;
        e.calculateNetSalary();
        System.out.println(e.netSalary);
        System.out.println(e.calculateAndReturnNetSalary());
    }
   
}
