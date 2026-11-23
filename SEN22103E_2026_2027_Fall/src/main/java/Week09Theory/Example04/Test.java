/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week09Theory.Example04;

/**
 *
 * @author ali.nizam
 */
public class Test {
    public static void main(String[] args) {
        Car c=new Car();
        Car c1=new Car();
        Car.company="Togg";
        System.out.println(Car.company);  
        System.out.println(c.company);
        System.out.println(c1.company);
        c1.company="Toyota";
        System.out.println(Car.company);  
        System.out.println(c.company);
        System.out.println(c1.company);
        new Car();
        new Car();
        System.out.println(Car.counter);
        createCar();
        createCar();
        System.out.println(Car.counter);
        System.out.println(Math.abs(-1));
      //x"x""  Car.country="Germany";
    }
    static void createCar(){
        new Car();
    }
}
