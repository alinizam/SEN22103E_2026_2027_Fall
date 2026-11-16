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
public class Example13 {

    public static void main(String[] args) {
        ArrayList numbers = new ArrayList();
        numbers.add(1000);
        numbers.add(5000);
        numbers.add("5000"); // runtime error

        int sum = 0;
        for (Object number : numbers) {
            sum = sum + (int) number;
        }
        System.out.println(sum);

    }

}
