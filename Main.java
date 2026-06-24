import java.util.ArrayList;
import java.util.Scanner;

public class Main{
    public static void main(String [] args){
    ArrayList <Job>jobs =new ArrayList();
    ArrayList<ApplicantDetails> applications =new ArrayList();
    Scanner sc=new Scanner(System.in);
    JobProvider jobProvider=new JobProvider();
    Applicant applicant=new Applicant();
    while(true){
        System.out.println("welcome to job portal");
        System.out.println("Enter an option");
        System.out.println("1==> Job provider");
        System.out.println("2==> Job Seeker");
        System.out.println("3==> Exit");
        int choice=sc.nextInt();
        int option;
        switch(choice){
            case 1:
            
                do { 
                    System.out.println("Enter an option");
                    System.out.println("1==> Add Job");
                    System.out.println("2==> View Job");
                    System.out.println("3==> Applications");
                    System.out.println("4==>Back");
                    option =sc.nextInt();  
                 switch(option){
                    case 1:
                        jobProvider.addjob(jobs,sc);
                        break;
                    case 2:
                        jobProvider.viewJobs(jobs);
                        break;
                    case 3:
                        jobProvider.viewApplicants(applications);
                        break;    
                    default:
                        System.out.println("enter valid option");
                        break;    
                    }
                    } while(option!=4);
                    break;
                    
            case 2:
                do { 
                    System.out.println("1==> View jobs");
                    System.out.println("2==> filter by year");
                    System.out.println("3==> Apply job");
                    System.out.println("4==>Back");
                    option=sc.nextInt();
                    switch(option){
                        case 1:
                            jobProvider.viewJobs(jobs);
                            break;
                        case 2:
                            applicant.filterByYear(jobs,sc);
                            break;
                        case 3:
                           applicant.seekerApplicants(applications,sc);
                            break;
                            case 4:
                                break;
                        default:
                            System.out.println("enter valid choice");
                            break;        
                    }
                }  while(option!=4);
                break;
            case 3:
                System.out.println("Thank you");
                return;
            default:
                System.out.println("enter valid option");
                break;
        }
    }

    }
}