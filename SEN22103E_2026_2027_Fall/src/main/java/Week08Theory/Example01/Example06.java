/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week08Theory.Example01;

/**
 *
 * @author ali.nizam
 */
public class Example06 {

    public static void main(String[] args) {
        int[] numbers = new int[5];
        numbers[2] = 5;
        numbers[0] = 1;
        numbers[1] = 3;
        numbers[3] = 6;
        numbers[4] = 12;
        
        //int number[]={1,3,5,6,12};
        // the count of number divided by 3
        int count = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 3 == 0) {
                count++;
            }
        } 
        System.out.println("Count = " + count);
    }
}
