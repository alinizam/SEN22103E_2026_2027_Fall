/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week09Theory.Example03;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

/**
 *
 * @author ali.nizam
 */
public class Employee {
   
    String fistName,lastName;
    int salary;
    Employee(int s){
        salary=s;
        System.out.println("Initialized");
    }
     Employee( ){
        salary=30000;
        System.out.println("Initialized");
    }

    public Employee(String fistName, String lastName,int salary) {
        this.salary = salary;
        this.fistName = fistName;
        this.lastName = lastName;
    }
    FileReader fr;
    void readFile() throws FileNotFoundException, IOException{
        fr=new FileReader("c:\\f\\hello.txt");
        System.out.println((char)(fr.read())+" "+(char)(fr.read())+" "+(char)(fr.read()));
        fr.close();
    }

    @Override
    protected void finalize() throws Throwable {
        fr.close();
        super.finalize(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
}
