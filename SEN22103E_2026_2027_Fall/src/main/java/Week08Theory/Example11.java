/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week08Theory;

/**
 *
 * @author ali.nizam
 */
public class Example11 {

    public static void main(String[] args) {
        System.out.println(sum(5));
        System.out.println(sum(5,1,4));
        System.out.println(sum());
        int[] decimals={10,10,20};
        System.out.println(sum(decimals));
    }

    static int sum(int... numbers) {
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return sum;
    }
    static int sum(String s, int... numbers) {
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return sum;
    }
    /*static int sum(int[] numbers) {
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return sum;
    }*/
}
