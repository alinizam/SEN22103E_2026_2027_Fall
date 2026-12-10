/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week12Theory.Example01;

/**
 *
 * @author ali.nizam
 */
public class Square implements IShape{
    int edge;

    public Square(int edge) {
        this.edge = edge;
    }
    
    public int getArea() {
        return edge*edge;
    }

    @Override
    public int getPerimeter() {
        return 4*edge;
    }
   
}
