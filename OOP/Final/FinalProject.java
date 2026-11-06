
// Final Project by: Nolan Milligan
// COP3330

import java.util.ArrayList;
import java.util.Scanner;

public class FinalProject {

    public static int search_person(ArrayList<Person> Personel, int num_people, String person_type){
        System.out.println("Enter the Id of the " + person_type);
        String temp_Id = new Scanner(System.in).nextLine();

        for(int i = 0; i < num_people; i++){
            if(Personel.get(i).getId().equals(temp_Id)){
                return i;
            }
        }
        System.out.println("This Id does not match an existing person");
        return -1;
    }
    public static void main(String[] args) {    

        int max_personal = 100, user_option, num_people = 0;
        boolean run = true;
        ArrayList<Person> Personel = new ArrayList<>(max_personal);
        
        while(run){
            System.out.println("Choose one of the options:\n" + //
                                "1- Add a faculty\n" + //
                                "2- Add a student\n" + //
                                "3- Print tuition invoice for a student\n" + //
                                "4- Print faculty information by id\n" + //
                                "5- Add a staff member\n" + //
                                "6- Print the information of a staff member\n" + //
                                "7- Delete a person\n" + //
                                "8- Exit Program\n");

            user_option = (new Scanner(System.in).nextInt());

            switch(user_option){
                case 1:
                    num_people++;
                    Personel.add(new Faculty());
                    break;
                case 2:
                    num_people++;
                    Personel.add(new Student());
                    break;
                case 3:
                    int stu_idx = search_person(Personel, num_people, "Student");
                    System.out.println(Personel.get(stu_idx).toString());
                    break;
                case 4:
                    int fac_idx = search_person(Personel, num_people, "Faculty");
                    System.out.println(Personel.get(fac_idx).toString());   
                    break;
                case 5:
                
                case 6:
                
                case 7:
                    num_people--;
                    int rem_idx = search_person(Personel, num_people, "Person");
                    if(rem_idx != -1){
                        System.out.println(Personel.get(rem_idx).getName() + " has been removed.");
                        Personel.remove(rem_idx);
                    }
                    break;

                case 8:
                    run = false;
                    break;
                
                default:
                    System.out.println("Invalid option please enter a option number 1-8");
                
            }
        }
    
        
    }
    
}

abstract class Person{
    private String Fullname, Id;

    public void print_error(String error){
        System.out.println("Error: " + error);
    }
    
    public boolean checkId(String ex_Id){
        //if Id is valid return true and set the id to the string passed 
        //else return false and ask for Id again
        String error = "Invalid ID format. Must be LetterLetterDigitDigitDigitDigit";
        int Id_len = 6;
        if(!(ex_Id.length() == Id_len)){
            print_error(error);
            return false;
        }
        if(!(Character.isAlphabetic(ex_Id.charAt(0)) && Character.isAlphabetic(ex_Id.charAt(1)))){
            print_error(error);
            return false;
        }
        for(int i = 2; i<Id_len; i++){
            if(!(Character.isDigit(ex_Id.charAt(i)))){
                print_error(error);
                return false;
            }
        }
        setId(ex_Id);
        return true;
        
    }

    public String line_str(){
        return("\n" + "-".repeat(15) + "\n" );
    }

    public String getName(){return Fullname;}
    public void setName(String Fullname){this.Fullname = Fullname;}

    public String getId(){return Id;}
    public void setId(String Id){this.Id = Id;}

    @Override 
    public String toString(){
        return(line_str() + (getName()) + "\t\t" + (getId()) + "\n");
    }
};


abstract class Employee extends Person{
    private String Department; 
    private String[] Departments = {"Mathematics", "Engineering", "English"};

    public boolean checkDepartment(String ex_Department){
        for(int i = 0; i<3; i++){
            if(ex_Department.equals(Departments[i])){
                setDepartment(ex_Department);
                return true;
            }
        }
        print_error("Invalid Department");
        System.out.println("Departments: \n");
        for(int i=0; i<3; i++){
            System.out.println(Departments[i]);
        }
        return false;
    }

    public String getDepartment(){return Department;}
    public void setDepartment(String Department){this.Department = Department;}
};

class Staff extends Employee{
    private String Status;
    String[] Statuses = {"Part_time", "Full_time"};

    public boolean checkStatus(String ex_Status){
        for(int i = 0; i<2; i++){
            if(ex_Status.equals(Statuses[i])){
                setStatus(ex_Status);
                return true;
            }
        }
        print_error("Invalid Status");
        System.out.println("Statuses: \n");
        for(int i = 0; i<2; i++){
            System.out.println(Statuses[i]);
        }
        return false;
    }

    public void Staff(){
        while(true){
            System.out.println("Enter Staff member Info");

            System.out.println("Name: ");
            setName((new Scanner(System.in).nextLine()));

            while(true){
                System.out.println("ID: ");
                if(checkId((new Scanner(System.in).nextLine()))){break;}
            }
            while(true){
                System.out.println("Department: ");
                if(checkDepartment((new Scanner(System.in).nextLine()))){break;}
            }
            while(true){
                System.out.println("Status: ");
                if(checkStatus((new Scanner(System.in).nextLine()))){break;}
            }
            System.out.println("Staff Member added!");
            break;
        }
    }

    public String getStatus(){return Status;}
    public void setStatus(String Status){this.Status = Status;}

    public String Staff_info(){
        String dept_info = ("Department: " + getDepartment() + "\n");
        String stat_info = ("Status: " + getStatus() + "\n");
        return (dept_info + stat_info);
    } 

    @Override 
    public String toString(){
        return(super.toString() + Staff_info() + line_str());
    }
};

class Faculty extends Employee{
    private String Rank;
    String[] Ranks = {"Professor", "Adjunct"};

    public boolean checkRank(String ex_Rank){
        for(int i = 0; i<2; i++){
            if(ex_Rank.equals(Ranks[i])){
                setRank(ex_Rank);
                return true;
            }
        }
        print_error("Invalid Rank");
        System.out.println("Ranks: \n");
        for(int i = 0; i<2; i++){
            System.out.println(Ranks[i]);
        }
        return false;
    }
    
    public Faculty(){
        boolean input_valid = true;
        while(true){
            System.out.println("Enter Faculty member Info");

            System.out.println("Name: ");
            setName((new Scanner(System.in).nextLine()));

            while(true){
                System.out.println("ID: ");
                if(checkId((new Scanner(System.in).nextLine()))){break;}
            }
            while(true){
                System.out.println("Department: ");
                if(checkDepartment((new Scanner(System.in).nextLine()))){break;}
            }
            while(true){
                System.out.println("Rank: ");
                if(checkRank((new Scanner(System.in).nextLine()))){break;}
            }
            System.out.println("Faculty Member added!");
            break;
        }
    }

    public String getRank(){return Rank;}
    public void setRank(String Rank){this.Rank = Rank;}

    public String Faculty_info(){
        String dept_info = ("Department: " + getDepartment() + "\n");
        String rank_info = ("Rank: " + getRank() + "\n");
        return (dept_info + rank_info);
    } 

    @Override 
    public String toString(){
        return(super.toString() + Faculty_info() + line_str());
    }
};

class Student extends Person{
    private double tuition_pch = 236.45, admin_fee = 52.00, discount = 0, GPA, total;
    private int credit_hrs;

    public Student(){
        while(true){
            while(true){
                System.out.println("Enter student info:\n");

                System.out.println("Name: ");
                setName((new Scanner(System.in).nextLine()));

                System.out.println("ID: ");
                if(checkId((new Scanner(System.in).nextLine()))){
                    break;
                }
            }
            System.out.println("GPA: ");
            GPA = (new Scanner(System.in).nextDouble());
            if(GPA >= 3.85){
                discount = .25;
            }
            System.out.println("Credit Hours: ");
            credit_hrs = (new Scanner(System.in).nextInt());
            total = ((credit_hrs * tuition_pch) + admin_fee) * (1-discount);

            System.out.println("Student Added!");
            break;
        }
    }
    public String payment_info(){
        String credit_info = ("Credit Hours: " + credit_hrs + "($" + tuition_pch + "/credit hour)\n");
        String fee_info = ("Fees: " + admin_fee + "\n");
        String total_info = ("Total Payment (after discount): $" + total + "\n");

        return(credit_info + fee_info + total_info);
    }
    
    @Override 
    public String toString(){
        return(super.toString() + payment_info() + line_str());
    }

};