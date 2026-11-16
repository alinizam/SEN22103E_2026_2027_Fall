/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week08Theory;

/**
 *
 * @author ali.nizam
 */
public class Example10 {
    public static void main(String[] args) {
        int[][] matrix=new int[3][3];
        matrix[0][0]=3;
        matrix[0][1]=5;
        matrix[0][2]=3;
        matrix[1][0]=8;
        matrix[1][1]=3;
        matrix[1][2]=1;
        matrix[2][0]=3;
        matrix[2][1]=2;
        matrix[2][2]=4;
        int[] secondRow=matrix[1];
        matrix[1]=new int[]{1,2,6,8,6};
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j]+" "); 
            }
            System.out.println("");
        }
    }
}
