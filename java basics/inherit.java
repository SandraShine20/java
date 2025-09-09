
import java.util.Scanner;

class Person
{
    String name;
    int age;

    Scanner sc=new Scanner(System.in);
    public Person(int x) 
    {
        System.out.println("enter details....");
        System.out.println("enter nama of " + x);
        name=sc.next();
        System.out.println("enter age of " + x);
        age=sc.nextInt();
    }
}
class Student extends Person
{
    int id;
    int n;
    String courses[];

    Scanner sc=new Scanner(System.in);
    public Student(int x) 
    {
        super(x);
        System.out.println("enter id of " + x);
        id=sc.nextInt();
        System.out.println("enter no of courses selected " + x);
        n=sc.nextInt();
        courses=new String[n];
        sc.nextLine();
        for(int i=0;i<n;i++)
        {
            System.out.println("enter course " + (i+1));
            courses[i]=sc.nextLine();
        }
    }

    void display()
    {
        System.out.println("Displayingg");
        System.out.println(" nama of " + this.name);
        System.out.println(" age of " + this.age);
        System.out.println(" id of " + this.id);
        System.out.println(" no of courses selected " + this.n);
        for(int i=0;i<n;i++)
        {
            System.out.println(" courses " + (i+1) +":"+this.courses[i]);
            
        }
    }
}

public class inherit {
    
    
    public static void main(String[] args) 
    {
      Scanner sc=new Scanner(System.in);
      int n;
      System.out.println("Enter number of students:");
      n=sc.nextInt();
      Student s1[]=new Student[n]; 
      for(int i=0;i<n;i++) 
      {
        s1[i]=new Student(i+1);
      } 
      for(int i=0;i<n;i++) 
      {
        s1[i].display();
      } 

    }
}
