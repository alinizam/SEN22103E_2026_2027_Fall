/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week10Theory.Example08;

/**
 *
 * @author ali.nizam
 */
public class Galery {
    /*Car c[]=new Car[5];
    Porsche p[]=new Porsche[5];
    Togg t[]=new Togg[5];
    ...*/
    Car cars[]=new Car[5]; 
    int getTotalPrice(){
        int total=0;
        for (Car car : cars) {
            if (car!=null) total+=car.getPrice();
        }
        return total;
    }
}
