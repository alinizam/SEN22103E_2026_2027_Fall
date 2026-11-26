/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week10Theory.Example04;

/**
 *
 * @author ali.nizam
 */
public class Employee {
    int hireDate,salary;
    int getSalary(){
        if (hireDate<2000){
            this.salary=100000;
        }else{
            this.salary=50000;
        }
        return this.salary;
    }
}
