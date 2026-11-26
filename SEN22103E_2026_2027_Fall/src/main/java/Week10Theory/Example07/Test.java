/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week10Theory.Example07;

/**
 *
 * @author ali.nizam
 */
public class Test {
    public static void main(String[] args) {
        CEStudent s=new CEStudent();
        s.enterExam();
        System.out.println(s.toString());
        Student s1=new Student(1, "Ahmet", "Ak");
        System.out.println(s1.toString());
        
        Student s2=null;
        System.out.println(s1.equals(s2));
    }
}
