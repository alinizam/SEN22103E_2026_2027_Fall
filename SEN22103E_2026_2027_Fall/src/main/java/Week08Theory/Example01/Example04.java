/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week08Theory.Example01;

/**
 *
 * @author ali.nizam
 */
public class Example04 {
    public static void main(String[] args) {
        int[] numbers=new int[5];
        numbers[0]=1;
        numbers[1]=3;
        numbers[2]=5;
        numbers[3]=1;
        numbers[4]=4;
        // sum of the numbers
        int sum=0;
        for (int i = 0; i < numbers.length; i++) {
            sum=sum+numbers[i]; 
            System.out.println(i+" : "+numbers[i]+" : "+sum);
        }
        System.out.println("Sum = "+sum);
    }
}
