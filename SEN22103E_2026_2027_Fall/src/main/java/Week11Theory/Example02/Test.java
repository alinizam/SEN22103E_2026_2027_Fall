/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week11Theory.Example02;

import Week11Lab.*;

/**
 *
 * @author ali.nizam
 */
public class Test {

    public static void main(String[] args) {
        Factory f = new Factory();
        Role r1 = new Role("Clerk");
        Role r2 = new Role("Staff");
        f.addEmployee("Ahmet", "Ak", r1, "Employee");
        f.addEmployee("Mehmet", "Ak", r2, "Employee");
        f.addEmployee("Ayşe", "Ak", r2, "Employee");
        f.printEmployeeNumberInRole();
    }
}
