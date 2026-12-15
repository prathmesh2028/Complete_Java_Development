package OOP;

import java.util.Scanner;
class Student
{
    static Scanner sc = new Scanner(System.in);
    int rollNo;
    String name;
    int marks;
    Student()
    {
        rollNo = 0;
        name = null;
        marks = 0;
    }
    Student(String n , int m , int r)
    {
        name = n;
        marks = m;
        rollNo = r;

    }

    public void insertStudents(int n)
    {
        Student[] totalStudents = new Student[n];
        for(int i = 0 ; i < n ; i++)
        {
            System.out.print("Enter the name of student " + (i+1) + " : ");
            String name = sc.nextLine();

            System.out.print("Enter the marks of student : ");
            int marks = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter the roll no of student : ");
            int rollNo = sc.nextInt();
//            sc.nextLine();
            totalStudents[i] = new Student(name , marks , rollNo);
            System.out.println();
            System.out.println("Student inserted successfully...!");
        }
        displayStudents(totalStudents);
    }

    public void displayStudents(Student[] totalStudents)
    {
        System.out.println("\n----- STUDENT DETAILS -----");
        for(int i = 0 ; i < totalStudents.length ; i++)
        {
            System.out.println("Student " + (i + 1));
            System.out.println("Name: " + totalStudents[i].name);
            System.out.println("Marks: " + totalStudents[i].marks);
            System.out.println("Roll No: " + totalStudents[i].rollNo);
            System.out.println();
        }
        System.out.println("\n");
        for(Student stud: totalStudents)
        {
            System.out.println(stud.name + " : " + stud.rollNo);
        }
    }

}

public class StudentsClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student s = new Student();
        s.insertStudents(3);

    }
}