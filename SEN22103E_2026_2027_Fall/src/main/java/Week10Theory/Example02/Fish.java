/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week10Theory.Example02;

import Week10Theory.Example01.Animal;

/**
 *
 * @author ali.nizam
 */
public class Fish extends Animal{
    void swim(){
        Animal a=new Animal();
        //a.hasFourLags  not related with inheritence so can not be accessed
        super.hasFourLags=false;
        
    }
    
}
