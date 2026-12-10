/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week12Theory.Example01;

/**
 *
 * @author ali.nizam
 */
public class Triangle implements IShape{
    int a,b,c,h;

    public Triangle(int a, int b, int c, int h) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.h = h;
    }

    @Override
    public int getArea() {
        return (a*h)/2;
    }

    @Override
    public int getPerimeter() {
        return a+b+c;
    }
    
    
}
