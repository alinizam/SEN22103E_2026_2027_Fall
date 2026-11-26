/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week10Theory.Example08;

/**
 *
 * @author ali.nizam
 */
public class TestGalery {

    public static void main(String[] args) {
        Galery g = new Galery();
        g.cars[0] = new Mercedes();
        g.cars[1] = new Togg();
        g.cars[2] = new Mercedes();
        g.cars[3] = new Mercedes();
        g.cars[4] = new Togg();
        System.out.println(g.getTotalPrice());
    }
}
