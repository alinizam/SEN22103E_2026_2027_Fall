/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week11Theory.Example02;

/**
 *
 * @author ali.nizam
 */
public class TestDownCast {

    public static void main(String[] args) {
        Employee e = new Employee();
        if (e instanceof AssitantManager){
            Manager m=(AssitantManager)e;
            m.commmission = 100000;
            System.out.println(m);
        }
       

    }
}
