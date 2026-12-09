/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week11Theory.Example04;

/**
 *
 * @author ali.nizam
 */
public class Test {
    public static void main(String[] args) {
        Car c=new Car();
        c.setModel("Honda");
        System.out.println(c.getModel());
        Togg t=new Togg();
        t.model="Togg T10X";
        c=t;
        System.out.println(c.getModel());
        c=new Car();
        System.out.println(c.getModel());
        
        
    }
}
