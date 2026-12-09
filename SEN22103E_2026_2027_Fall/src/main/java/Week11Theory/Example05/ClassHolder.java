/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week11Theory.Example05;

/**
 *
 * @author ali.nizam
 */
public class ClassHolder {

    public static class Animal {

        public static void testClassMethod() {
            System.out.println("The class" + " method in Animal.");
        }

        public  void testInstanceMethod() {
            System.out.println("The instance " + " method in Animal.");
        }
    }

    public static class Cat extends Animal {

        public static void testClassMethod() {
            System.out.println("The class method" + " in Cat.");
        }

        public void testInstanceMethod() {
            System.out.println("The instance method" + " in Cat.");
        }

       
    }
    
     public static void main(String[] args) {
            Cat myCat = new Cat();
            Animal myAnimal = myCat;
            myAnimal.testClassMethod(); 
            myAnimal.testInstanceMethod();
        }

}
