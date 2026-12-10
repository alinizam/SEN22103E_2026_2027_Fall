/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week12Theory.Example03;

/**
 *
 * @author ali.nizam
 */
public class Line implements IRelatable{
    int start,end;

    public Line(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public int getStart() {
        return this.start;
    }

    @Override
    public int getEnd() {
        return this.end;
    }

    @Override
    public boolean isIntersected(IRelatable l) {
        return  (this.getStart()<=l.getEnd() 
             && this.getEnd()>=l.getStart());
    }
    
    
}
