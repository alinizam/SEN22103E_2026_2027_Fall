/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week08Theory.Example01;

/**
 *
 * @author ali.nizam
 */
public class Test {
    public static void main(String[] args) {
        Car c=new Car();
        System.out.println(c.speed);
        increaseCarSpeed(c);
        System.out.println(c.speed);
        int i=0;
        incresePrimitive(i);
        System.out.println("calling environment "+i);
    }
    static void increaseCarSpeed(Car car){
        car.speed++;
    }
    static void incresePrimitive(int i){
        i++;
        System.out.println("inside "+i);
    }
    
}
