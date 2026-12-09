/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week12Lab.EmployeePackage;

import Week12Lab.JobPackage.Job;

/**
 *
 * @author ali.nizam
 */
public class SpecialJob extends Job {
    
    public SpecialJob() {
        salary=2000;
    }
    
    public SpecialJob(int salary, String jobName) {
        //super(salary,jobName);
        this.salary = salary;
        setJobName(jobName);
    }
    
}
