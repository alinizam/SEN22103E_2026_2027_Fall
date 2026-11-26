/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week10Lab;

/**
 *
 * @author ali.nizam
 */
public class Test {
    public static void main(String[] args) {
        Factory f=new Factory();
        f.addProduct(new Product("Togg TX1",1000), 0);
        f.addProduct(new Product("Togg TX2",1000), 2);
        f.removeProduct("Togg TX2");
    }
   
}
