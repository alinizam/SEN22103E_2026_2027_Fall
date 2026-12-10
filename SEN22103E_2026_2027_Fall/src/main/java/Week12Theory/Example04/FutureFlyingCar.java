/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week12Theory.Example04;

/**
 *
 * @author ali.nizam
 */
public class FutureFlyingCar extends FutureCar{

    @Override
    void increaseSpeed() {
        speed=speed*10;
    }

    @Override
    public void changeLocation() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
