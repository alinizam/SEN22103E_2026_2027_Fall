/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week09Lab;

/**
 *
 * @author ali.nizam
 */
public class Factory {
    Employee[] employees;
    
    Factory(){
        employees = new Employee[]{
            new Employee("Samet","Kasikci","HR", 50000),
            new Employee("Yusuf","Ozaydin","Developer",90000),
            new Employee("Name","Surname","Principle",150000)  
        };
    }
}
