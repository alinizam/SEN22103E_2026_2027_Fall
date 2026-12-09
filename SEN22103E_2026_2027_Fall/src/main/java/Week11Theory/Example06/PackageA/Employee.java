/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week11Theory.Example06.PackageA;

/**
 *
 * @author ali.nizam
 */
public class Employee {
    public String firstName;
    int salary; 
    private int id;
    protected int age;

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
    void createEmployee(){
        Employee e=new Employee();
        e.id=1000;
    
    }
    
    
     
}
