/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week09Theory;

/**
 *
 * @author ali.nizam
 */
public class Employee {
    String FirstName;
    String LastName;
    String Title;
    int Salary;
    Employee manager;
    Department deparment;
    Employee(String FirsName,String LastName, String Title, int Salary){
        this.FirstName = FirsName;
        this.LastName = LastName;
        this.Title = Title;
        this.Salary = Salary;
    }
}
