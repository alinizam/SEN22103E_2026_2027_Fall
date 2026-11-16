/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Week05lab;

/**
 *
 * @author student
 */
public class Example02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int n = 132156444;
        int key=7;
        int temp = n;
        boolean isContain=false;
        int currentDigit;
        do {
            currentDigit=n % 10;
            System.out.print(currentDigit + " ");
            if(currentDigit==key){
                isContain=true;
            }
            n /= 10;
        } while (n > 0);
        System.out.println("");
        System.out.println("Is contain key "+key+" : "+isContain);
    }

}
