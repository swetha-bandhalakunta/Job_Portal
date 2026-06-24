import java.util.*;

public class Applicant{
    public void seekerApplicants(ArrayList<ApplicantDetails> applications,Scanner sc){
        sc.nextLine();
        System.out.println("enter name");
        String name=sc.nextLine();
        System.out.println("enter phno");
        long phno=sc.nextLong();
        sc.nextLine();
        System.out.println("email");
        String email=sc.nextLine();
        System.out.println("passedout");
        int passedout=sc.nextInt();
        sc.nextLine();
        System.out.println("cgpa");
        double cgpa=sc.nextDouble();
        sc.nextLine();
        System.out.println("jobid");
        int jobid=sc.nextInt();

        applications.add(new ApplicantDetails(name,phno,email,passedout,cgpa,jobid));
        System.out.println("job applied Successfully");
        System.out.println("----------------------");

    }
    public void filterByYear(ArrayList<Job> jobs,Scanner sc){
        System.out.println("enter year to filter");
        int year =sc.nextInt();
        boolean found =false;
        for(Job j:jobs){
            if(year==j.getYear()){
                j.viewJob();
                found=true;
            }
        }
        if (found==false){
            System.out.println("No jobs is found..");
            System.out.println("-------------------");
        }
    }
}