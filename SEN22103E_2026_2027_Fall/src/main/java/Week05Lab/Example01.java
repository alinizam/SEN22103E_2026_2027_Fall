/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Week05lab;

/**
 *
 * @author student
 */
public class Example01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int n = 132156444;
        int temp = n;
        do {
            System.out.print(n % 10 + " ");
            n /= 10;
        } while (n > 0);
        System.out.println("");
    }

}
