/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week09Lab;

import java.util.Arrays;

/**
 *
 * @author ali.nizam
 */
public class Example01 {
    public static void main(String[] args) {
        int n=6;
        int numbers[]={1,6,6,7,6};
        boolean found=false;
        for (int i = 0; i < numbers.length; i++) {
            if(numbers[i]==n){
                found=true;
                break;
            } 
        }
        System.out.println("Is found :"+found); 
        System.out.println("Is found :"+foundKey(numbers, n));
        int[] foundIndices=foundIndices(numbers,n);
        for (int foundIndice : foundIndices) {
            System.out.print(foundIndice+" ");    
        } // Arrays.toString(args)
        System.out.println("");
    }
    static boolean foundKey(int[] numbers,int key){
        boolean found=false;
        for (int i = 0; i < numbers.length; i++) {
            if(numbers[i]==key){
                found=true;
                break;
            } 
        }
        return found;
    }
    static int[] foundIndices(int[] numbers,int key){
        int[] indices=new int[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i]==key) indices[i]=1;
        }
        return indices;
    }
}
