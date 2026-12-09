/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week11Theory.Example02;

/**
 *
 * @author ali.nizam
 */
public class TestCommissionDownCast {

    public static void main(String[] args) {
        Factory f = new Factory();
        f.addEmployee("A", "B", null, "Manager");
        f.addEmployee("A", "B", null, "Employee");
        f.addEmployee("A", "B", null, "Employee");
        f.addEmployee("A", "B", null, "Employee");
        f.addEmployee("A", "B", null, "Employee");

        System.out.println(f.getTotalCommission());
        f.displayEmployeeTypeNumbers();
    }
}
