/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week05lab;

/**
 *
 * @author student
 */
public class Example04 {
    public static void main(String[] args) {
        char tempA= 'a';
        int number = 1;
        for(int i = 0; i<5; i++){
            for(int j =0; j<=i ;j++){
                if(i % 2 == 0){
                    System.out.print(number+" ");
                    number *= 2;
                }else{
                    System.out.print(tempA+" ");
                    tempA++;
                }  
            }
            System.out.println("");
        }
        
    }
}
