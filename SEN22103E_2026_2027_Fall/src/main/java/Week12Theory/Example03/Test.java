/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week12Theory.Example03;

/**
 *
 * @author ali.nizam
 */
public class Test {
    public static void main(String[] args) {
        IRelatable l1=new Line(2,10); 
        IRelatable l2=new Line(4,9); 
        System.out.println(l1.isIntersected(l2));
    }
}
