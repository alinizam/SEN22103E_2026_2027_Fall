/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week11Theory.Example06.PackageB;

import Week11Theory.Example06.PackageA.Employee; 
import Week11Theory.Example06.PackageA.Factory;

import Week11Theory.Example06.PackageA.*;

/**
 *
 * @author ali.nizam
 */
public class Car {
    //Week11Theory.Example06.PackageA.Employee driver;
    Employee driver;
    //Department d; it has all-empty modifier, so you can not access
    void getDriver(){
        Factory f;
        driver.firstName="Ahmet Ak";
        
    }
}
