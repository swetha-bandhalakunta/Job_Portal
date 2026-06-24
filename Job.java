public class Job{
    private int id;
    private String role;
    private int salary;
    private String skill;
    private String Company;
    private int year;
    public Job(int id,String role,int salary,String skill,String Company,int year){
        this.id=id;
        this.role=role;
        this.salary=salary;
        this.skill=skill;
        this.Company=Company;
        this.year=year; 
    }
    public void viewJob(){
        System.out.println("Job id is"+this.id);
        System.out.println("Job role is"+this.role);
        System.out.println("Job salary(LPA) is"+this.salary);
        System.out.println("Skill required is"+this.skill);
        System.out.println("Company name is"+this.Company);
        System.out.println("Year is"+this.year);
        System.out.println("---------------------");
    }
    public int getYear(){
        return year;
    }
}