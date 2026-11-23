/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week09Theory.Example02;

/**
 *
 * @author ali.nizam
 */
public class Car {

    int speed;

    void increaseSpeed() {
        speed++;
    }

    void increaseSpeed(int increment) {
        speed += increment;
    }
    
    void increaseSpeed(int inc,int turbo) {
        speed = turbo*(speed+inc);
    }
    //Error, return type changes does not support method overloading
    /*int increaseSpeed(int inc,int turbo) {
        speed = turbo*(speed+inc);
    }*/
    void increaseSpeed(boolean increment) {
        if (increment) {
            speed++;
        } else {
            speed--;
        }
    }
}
