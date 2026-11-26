/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week10Theory.Example04;

/**
 *
 * @author ali.nizam
 */
public class Worker extends Employee{
    int comm=10000; 
    int getSalary(){ 
       salary=super.getSalary()+5000;
       return this.salary;
    }
}
