/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week08Lab.Example01;

/**
 *
 * @author ali.nizam
 */
public class Employee {
    String firstName, lastName;
    int lengthOfEmployement,netSalary;
    void displayName(){
        System.out.println(firstName+" "+lastName);
    }
    String findName(){
        return firstName+" "+lastName;
    }
    void calculateNetSalary(){
        if (lengthOfEmployement<10  )
            netSalary=3000;
        else if (lengthOfEmployement>=10  )
            netSalary=4000;
    }
     int calculateAndReturnNetSalary(){
        if (lengthOfEmployement<10  )
            netSalary=3000;
        else if (lengthOfEmployement>=10  )
            netSalary=4000;
        return netSalary;
    }
}
