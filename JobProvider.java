import java.util.*;

public class JobProvider{
    public void addjob(ArrayList<Job> jobs,Scanner sc){
       System.out.println("enter Job id");
       int id=sc.nextInt();
       sc.nextLine();
       System.out.println("enter job role");
       String role=sc.nextLine(); 
       System.out.println("enter salalry in LPA");
        int salary=sc.nextInt();
        sc.nextLine();
        System.out.println("enter job skill");
        String skill=sc.nextLine();
        System.out.println("enter Company");
        String Company=sc.nextLine();
        System.out.println("enter year");
        int year=sc.nextInt();

        jobs.add(new Job(id,role,salary,skill,Company,year));
        System.out.println("job added Successfully");
    }
    public void viewJobs(ArrayList<Job> jobs){
        if(jobs.isEmpty()){
            System.out.println("no jobs");
        }
        for(Job j:jobs){
            j.viewJob();
        }
    }
    public void viewApplicants(ArrayList<ApplicantDetails>applications){
        for(ApplicantDetails ap:applications){
            ap.viewApplicants();
        }
        if(applications.isEmpty()){
            System.out.println("no application found");
            System.out.println("----------------");
        }
        
        }
    }

    

