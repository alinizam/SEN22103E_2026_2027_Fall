/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week12Lab.JobPackage;

/**
 *
 * @author ali.nizam
 */
public class Job {
    public int salary;
    private String jobName;

    public Job() {
         salary=1000;
    }

    public Job(int salary, String jobName) {
        this.salary = salary;
        this.jobName = jobName;
    }
    
    public String getJobName() {
        return jobName;
    }

    public void setJobName(String jobName) {
        this.jobName = jobName;
    }
    
}
