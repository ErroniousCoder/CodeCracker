/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Assignment4;

/**
 *
 * @Abhijit Sinha
 */
/***Create a Java class named Student to represent a student in a university.
Each Student object has the following attributes:
rollNo — int
name — String
program — String
year — int
Implement the following:
1. Create a parameterized constructor to initialize all the attributes.
2. Provide appropriate setter methods for all attributes.
3. Override toString() so that a Student object is represented in the following format:

Student[rollNo=101, name=Rahul, program=Computer Science, year=2]

4. Override equals() such that two Student objects are considered equal if and only if:
their rollNo is the same, and
their program is the same.
The name and year should not be considered when determining equality.
5. In the main() method, create the following objects:

Student s1 = new Student(101, "Rahul", "Computer Science", 2);
Student s2 = new Student(101, "Rahul Kumar", "Computer Science", 3);

Student s3 = new Student(102, "Rahul", "Computer Science", 2);
Student s4 = new Student(101, "Rahul", "Data Science", 2);

6. Display all four student objects using System.out.println() .
7. Compare the following pairs using equals() and display the results:
s1 and s2
s1 and s3
s1 and s4
s2 and s4***/


public class Student {
    int roll;
    String name;
    String program ;
    int year;
    
    public Student(int r,String n,String p,int y)
    {
        this.roll=r;
        this.name=n;
        this.program=p;
        this.year=y;
              
    }
    
    void setRoll(int r)
    {
        roll=r;
    }
    void setName(String n)
    {
        name=n;
    }
    void setProg(String p)
    {
        program=p;
    }
    void setYear(int y)
    {
        year=y;
    }
    int getRoll()
    {
        return roll;
    }
    String getName()
    {
        return name;
    }
    String getProg()
            {
                return program;
            }
    int getYear()
    {
        return year;
    }
    
    String toString()
    {
        
    }
    
    
}