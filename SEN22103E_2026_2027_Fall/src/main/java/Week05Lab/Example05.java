/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week05lab;

/**
 *
 * @author student
 */
public class Example05 {

    public static void main(String[] args) {
        char tempA = 'a';
        int f = 2;
        int multiplier = 3;
        for (int i = 0; i < 5; i++) {
            int temp = f;
            for (int j = 5; j > i; j--) {
                System.out.print(temp + " ");
                if (i % 2 == 0) {
                    temp++;
                } else {
                    temp--;
                }

            }
            f *= multiplier;
            multiplier++;

            System.out.println("");
        }

    }
}
