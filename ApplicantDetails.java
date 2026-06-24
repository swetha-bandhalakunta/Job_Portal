public class ApplicantDetails{
    private String name;
    private long phno;
    private String email;
    private int password;
    private double cgpa;
    private int jobid;
    public ApplicantDetails(String name,long phno,String email,int password,double cgpa,int jobid){
        this.name=name;
        this.phno=phno;
        this.email=email;
        this.password=password;
        this.cgpa=cgpa;
        this.jobid=jobid;
    }
    public void viewApplicants(){
        System.out.println("name is"+name);
        System.out.println("phno is"+phno);
        System.out.println("email is"+email);
        System.out.println("password is"+password);
        System.out.println("cgpa is"+cgpa);
        System.out.println("jobid is"+jobid);
    }

}