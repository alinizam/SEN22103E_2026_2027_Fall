/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week09Theory.Example04;

/**
 *
 * @author ali.nizam
 */
public class Car {
    static String company;
    static int counter;
    final static String country="Turkey";
    int price;
    static int maxSpeed;
    final String name="FSMVÜ";
    public int getPrice(){
        System.out.println(company);
        return price;
    }
 
    
    static{
       // country="Turkey";
        maxSpeed=250;
    }
    public Car() {
        counter++;
    }
    static int getNumberOfCAr(){
       // System.out.println(price);
       //  getPrice();
        return counter;
    }
    
}
