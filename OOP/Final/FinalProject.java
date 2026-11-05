
// Final Project by: Nolan Milligan
// COP3330

import java.util.ArrayList;

public class FinalProject {
    public static void main(String[] args) {    

        int max_personal = 100;
        ArrayList<Person> Personel = new ArrayList<>(max_personal);
        
        
    
    
        
    }
    
}

abstract class Person{
    private String Fullname, Id;

    public String getName(){return Fullname;}
    public void setName(String Fullname){this.Fullname = Fullname;}

    public String getId(){return Id;}
    public void setId(String Id){this.Id = Id;}
};


abstract class Employee extends Person{
    private String Department; 
    private String[] Departments = {"Mathematics", "Engineering", "English"};

    public String getDepartment(){return Department;}
    public void setDepartment(String Department){this.Department = Department;}
};

class Staff extends Employee{
    private String Status;
    String[] Statuses = {"Part_time", "Full_time"};

    public String getStatus(){return Status;}
    public void setStatus(String Status){this.Status = Status;}
};

class Faculty extends Employee{
    private String Rank;
    String[] Ranks = {"Professor", "Adjunct"};

    public String getRank(){return Rank;}
    public void setRank(String Rank){this.Rank = Rank;}

};

class Student extends Person{
    private double tuition_pch = 236.45, admin_fee = 52.00, discount = .25, GPA;

};