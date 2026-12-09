/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week11Theory.Example06.PackageA;

/**
 *
 * @author ali.nizam
 */
public class Factory {
    void addEmployee(){
        Employee e=new Employee();
        e.age=10;
    }
    
    void createEmployee(){
        Employee e=new Employee();
        //e.id=1000; is is not accessible because id is private
    
    }
}
