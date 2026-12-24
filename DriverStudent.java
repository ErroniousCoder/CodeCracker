/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Administrator
 */

class Student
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
public class DriverStudent {
   
    public static void main(String[] a)
    {
        Student r=new Student();
        r.setRoll(10);
        r.setName("Abhijit");
        r.setDepartment("CSE");
        r.setCgpa(7.0);
        
        System.out.println("Roll :"+r.getRoll());
        System.out.println("Name :"+r.getName());
        System.out.println("Department :"+r.getDepartment());
        System.out.println("CGPA :"+r.getCgpa());
        
        r.display();
   
    }
   
}
