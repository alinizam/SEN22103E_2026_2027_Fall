/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week08Theory.Example01;

/**
 *
 * @author ali.nizam
 */
public class TestObject {
    public static void main(String[] args) {
        Car c=new Car();
        System.out.println(c.toString());
        Car c1=new Car();
        System.out.println(c1.toString());
        c=c1;
        System.out.println(c.toString());
        System.out.println(c1.toString());
        
        System.out.println(c==c1);
        System.out.println(c.equals(c1));

        System.out.println(c1.getClass());
        
    }
}
