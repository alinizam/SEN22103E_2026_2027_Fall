/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week11Theory.Example03;

/**
 *
 * @author ali.nizam
 */
public class ClassHolder {

    static class Person {

        public void WhoIam() {
            System.out.println("I am a person.");
        }
    }

    static class Employee extends Person {

        @Override
        public void WhoIam() {
            System.out.println("I am an employee.");
        }
    }

    static class Engineer extends Employee {

        @Override
        public void WhoIam() {
            System.out.println("I am an engineer.");
        }
    }

    public static void main(String[] args) {
        Person human1 = new Person();
        Employee human2 = new Employee();
        Engineer human3 = new Engineer();
        writeWhoIAm(human1);
        writeWhoIAm(human2);
        writeWhoIAm((Person) human3);
    }

    static void writeWhoIAm(Person p) {
        ((Person)p).WhoIam();
    }

}
