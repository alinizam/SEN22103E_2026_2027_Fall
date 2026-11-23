/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week09Theory.Example03;

import java.io.IOException;

/**
 *
 * @author ali.nizam
 */
public class Test {
    public static void main(String[] args) throws IOException {
        Employee e1=new Employee();
        System.out.println(e1.salary);
        Employee[] employees=new Employee[3];
        Employee e=new Employee();
        e.fistName="Ahmet";
        e.lastName="Ak";
        e.salary=10000000;
                
        employees[0]=e;
        employees[1]=new Employee("AYŞE","AK",20000);
        Employee e2=new Employee();
        e2=null;
        e1.readFile();
        
        int[] numbers=new int[5];
        for (int i = 0; i < 10; i++) {
            System.out.println(numbers[i]);
        }
    
    }
}
