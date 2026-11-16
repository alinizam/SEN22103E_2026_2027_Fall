/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week08Theory.Example01;

/**
 *
 * @author ali.nizam
 */
public class Example08 {
    public static void main(String[] args) {
        Car[] cars=new Car[3];
        cars[0]= new Car();
        Car c=new Car();
        cars[1]=c;
        cars[2]=new Car();
        cars[0].price=5000;
        cars[1].price=6000;
        cars[2].price=4000;
        int sum=0;
        for (int i = 0; i < cars.length; i++) {
            sum+=cars[i].price;
        }
        System.out.println("Sum = "+sum);
        
    }
}
