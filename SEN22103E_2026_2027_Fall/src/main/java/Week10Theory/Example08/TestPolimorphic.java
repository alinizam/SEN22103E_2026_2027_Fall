/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week10Theory.Example08;

/**
 *
 * @author ali.nizam
 */
public class TestPolimorphic {
    public static void main(String[] args) {
        Car c=new Porsche();
        System.out.println(c.getPrice());
        c=new Mercedes();
        System.out.println(c.getPrice());
    }
}
