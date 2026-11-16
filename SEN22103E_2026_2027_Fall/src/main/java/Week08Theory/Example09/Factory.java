/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week08Theory.Example09;

/**
 *
 * @author ali.nizam
 */
public class Factory {

    Employee[] employees = new Employee[3];

    int getTotalSalary() {
        int sum = 0;
        for (Employee employee : employees) {
            if (employee != null) {
                sum += employee.salary;
            }
        }
        return sum;
    }

    void hireEmployee(Employee employee, int i) {
        employees[i] = employee;
    }
}
