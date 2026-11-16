/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week05lab;

/**
 *
 * @author student
 */
public class Example03 {

    public static void main(String[] args) {
        int n = 150, counter = 0;
        while (n >> 1 > 0) {
            n = n >> 1;
            counter++;
        }
        System.out.println(1 << counter);

    }
}
