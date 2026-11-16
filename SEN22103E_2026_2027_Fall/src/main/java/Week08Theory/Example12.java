/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week08Theory;

import Week08Theory.Example09.Employee;
import java.util.ArrayList;

/**
 *
 * @author ali.nizam
 */
public class Example12 {

    public static void main(String[] args) {
       ArrayList cities=new ArrayList();
       cities.add("İstanbul");
       cities.add("Ankara");
       cities.add("İzmir");
       cities.add(1000);
       cities.add(new Employee());
        for (Object city : cities) {
           System.out.println(city);  
        }
       
       
       
    } 
     
}
