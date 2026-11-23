/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week09Theory.Example02;

/**
 *
 * @author ali.nizam
 */
public class Test {
    public static void main(String[] args) {
        Car c=new Car();
        c.increaseSpeed();
        c.increaseSpeed();
        System.out.println(c.speed);
        c.increaseSpeed(false);
        System.out.println(c.speed);
        System.out.println();
    }
}
