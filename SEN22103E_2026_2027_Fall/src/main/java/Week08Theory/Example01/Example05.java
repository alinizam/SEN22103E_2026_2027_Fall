/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week08Theory.Example01;

/**
 *
 * @author ali.nizam
 */
public class Example05 {

    public static void main(String[] args) {
        int[] numbers = new int[5];
        numbers[0] = 1;
        numbers[1] = 4;
        numbers[2] = 5;
        numbers[3] = 1;
        numbers[4] = 4;
        // sum of the odd numbers
        
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 1) {
                sum = sum + numbers[i];
                System.out.println(i + " : " + numbers[i] + " : " + sum);
            }
            
        }
        System.out.println("Sum = " + sum);
    }
}
