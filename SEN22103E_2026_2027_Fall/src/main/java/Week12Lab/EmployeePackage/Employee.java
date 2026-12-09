/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week12Lab.EmployeePackage;

import Week12Lab.JobPackage.Job;
import Week12Lab.JobPackage.Manager;
import Week12Lab.JobPackage.Officer;
import java.util.ArrayList;

/**
 *
 * @author ali.nizam
 */
public class Employee {
    Job[] jobs;
    ArrayList<String> addresses=new ArrayList<>();
    int getEmployeeSalary(){
        int totalSalary=0;
        for (Job job : jobs) {
            totalSalary+=job.salary;
        }
        return totalSalary;
    }
    
    void setJobSalary(Job j,int inc){
        for (Job job : jobs) {
            if (job==j){
                job.salary=job.salary+inc;
            }
        }
    }
    void setJobSalarywithName(String jobName,int inc){
        for (Job job : jobs) {
            if (job.getJobName().equals(jobName)){
                job.salary=job.salary+inc;
            }
        }
    }
    
    boolean isOfficer(){
        boolean hasOfficerJob=false;
        for (Job job : jobs) {
            if (job instanceof Officer){
                hasOfficerJob=true;
                break;
            }
        }
        return hasOfficerJob; 
    }
    
    void writeJobCount(){
        int officerJobCount=0, managerJobCount=0;
        for (Job job : jobs) {
            if (job instanceof Manager)
                managerJobCount++;
            else if (job instanceof Officer){
                officerJobCount++;
            }
        }
        System.out.println("The number of manager job ="+managerJobCount);
        System.out.println("The number of officer job ="+officerJobCount);
        
    
    }
}
