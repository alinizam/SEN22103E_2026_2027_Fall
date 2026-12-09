/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week11Theory.Example02;

/**
 *
 * @author ali.nizam
 */
public class TestPolimorphism {
    public static void main(String[] args) {
        Employee e=new Manager("Ahmet", "AK", new Role("IT"));
        System.out.println(e);
        e=new Employee("Ahmet", "AK", new Role("IT"));
        System.out.println(e);
        Object o=new Employee("Ahmet", "AK", new Role("IT"));
        
    }
}
