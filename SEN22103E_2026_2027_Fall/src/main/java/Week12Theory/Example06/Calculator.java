/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week12Theory.Example06;

/**
 *
 * @author ali.nizam
 */
public class Calculator {
    void displayResult(IOperation o,int a, int b ){
        System.out.println(o.calculate(a, b));
    }
}
