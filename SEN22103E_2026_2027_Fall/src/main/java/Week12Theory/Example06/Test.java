/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week12Theory.Example06;

/**
 *
 * @author ali.nizam
 */
public class Test {
    public static void main(String[] args) {
        IOperation sum=new IOperation() {
            @Override
            public int calculate(int a, int b) {
                return a+b;
            }
        };
        Calculator c=new Calculator();
        c.displayResult(sum, 2, 3);
         IOperation divide=new IOperation() {
            @Override
            public int calculate(int a, int b) {
                return a/b;
            }
        };
        c.displayResult(divide, 6, 3);
        
        IOperation extract=(a,b)->{return a-b;};
        
        c.displayResult(extract, 6, 3);
        
        c.displayResult((a,b)->{return a-b;}, 6, 3);
        
        IOperation multiply=(a,b)->a*b;
        
        c.displayResult(multiply, 9, 2); 
                
    }
}
