/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week08Theory.Example09;

/**
 *
 * @author ali.nizam
 */
public class TestMultipleReference {
    public static void main(String[] args) {
        Employee[] employees=new Employee[3];
        Employee e=new Employee();
        e.salary=100;
        employees[0]=e;
        System.out.println(employees[0].salary);
        employees[0].salary=5000;
        System.out.println(e.salary);
        employees[0]=e;
        employees[1]=e;
        employees[2]=e;
        
        employees[2].salary=10000;
        for (Employee employee : employees) {
            System.out.println(employee.salary);
        }

    }
}
