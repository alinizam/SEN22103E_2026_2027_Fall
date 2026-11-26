/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week10Theory.Example01;

/**
 *
 * @author ali.nizam
 */
public class Animal {
    public int birthDate;
    String name;
    private int speed;
    protected boolean hasFourLags;
    void sayName(){
        System.out.println(name);
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getSpeed() {
        return speed;
    }
    
}
