/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Administrator
 */

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Administrator
 */
import java.util.Scanner;

class Student1
{
    private String name;
    private int rollNo;
    private String department;
    private double cgpa;
    
    public void setName(String n)
    {
     name=n;   
    }    
     public void setDepartment(String d)      
     {
         department=d;
     }
     public void setRoll(int  r)
     {
         rollNo=r;
     }
     
     public void setCgpa(double c)
     {
         cgpa=c;
     }
    
     public String getName()
     {
         return name;
     }
     public String getDepartment()
     {
         return department;
     }
     
     public int getRoll()
     {
         return rollNo;
     }
     public double getCgpa()
     {
         return cgpa;
     }
     public void display()
     {
         System.out.println("Roll : "+rollNo+" Name : "+name+" Department: "+ department+" CGPA : "+cgpa);
     }
}

   
    
   




public class DriverStudentCLA {
    public static void main(String[] args)
    {
        Student1 r=new Student1();
        r.setRoll(10);
        r.setName("Abhijit");
        r.setDepartment("CSE");
        r.setCgpa(7.0);
        
        System.out.println("Roll :"+r.getRoll());
        System.out.println("Name :"+r.getName());
        System.out.println("Department :"+r.getDepartment());
        System.out.println("CGPA :"+r.getCgpa());
        
        r.display();
        
        Student1 s=new Student1();
        Scanner sc=new Scanner(System.in);
        
        String name=args[1];
        int roll=Integer.parseInt(args[2]);
         System.out.println("Enter Department :");
         String dept=sc.nextLine();
          System.out.println("Enter CGPA : ");
        double c=sc.nextDouble();
        
        s.setRoll(roll);
        s.setName(name);
        s.setDepartment(dept);
        s.setCgpa(c);
        
        System.out.println("Students Details...");
        System.out.println("Roll :"+s.getRoll());
        System.out.println("Name :"+s.getName());
        System.out.println("Department :"+s.getDepartment());
        System.out.println("CGPA :"+s.getCgpa());
        
        s.display();
        
    }
    
}
