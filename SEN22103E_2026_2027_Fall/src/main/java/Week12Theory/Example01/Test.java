/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week12Theory.Example01;

/**
 *
 * @author ali.nizam
 */
public class Test {
    public static void main(String[] args) {
        IShape shape=new Square(5);
        System.out.println(shape.getArea());
        System.out.println(shape.getPerimeter());
        shape=new Rectangle(5, 4);
        System.out.println(shape.getArea());
        System.out.println(shape.getPerimeter());
        shape=new Triangle(2, 3, 4, 2);
        System.out.println(shape.getArea());
        System.out.println(shape.getPerimeter());
        
        
    }
}
