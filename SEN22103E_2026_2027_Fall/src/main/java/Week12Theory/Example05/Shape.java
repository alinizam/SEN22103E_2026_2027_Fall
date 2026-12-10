/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week12Theory.Example05;

/**
 *
 * @author ali.nizam
 */
public class Shape {
    int edge1,edge2;
    class Calculation implements ICalculate{
        public int getArea(){
            return edge1*edge2;
        }
    }
}
