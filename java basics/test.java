import java.util.*;
class person
{
    Scanner sc = new Scanner(System.in);
    String name;
    int age;
    person(int x)
    {
        System.out.println("enter detailes of"+x+" teacher:");
        System.out.println("enter name:");
        name = sc.nextLine();
        System.out.println("enter age:");
        age = sc.nextInt();
    }
}
class Employee extends person
{
 int empid;
 int salary;
 Scanner sc = new Scanner(System.in);
 Employee(int x)
 {
    
    super(x);
    System.out.println("enter empid:");
    empid = sc.nextInt();
    System.out.println("enter salary:");
    salary = sc.nextInt();  
 }   
}
class Teacher extends Employee
{
    Scanner sc = new Scanner(System.in);
    String dept,sub;
    Teacher(int x)
    {
        super(x);
        System.out.println("enter dept :");
        dept=sc.nextLine();
        System.out.println("enter sub :");
        sub=sc.nextLine();
    }
    void display()
    {
        System.out.println("name:"+name);
        System.out.println("age:"+age);
        System.out.println("empid:"+empid);
        System.out.println("salary:"+salary);
        System.out.println("dept:"+dept);
        System.out.println("subject:"+sub);
        
    }
}
class test
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no of teachers:");
        int n = sc.nextInt();
        Teacher t1[];
        t1=new Teacher[n];
        for(int i=0;i<n;i++)
        {
          t1[i]=new Teacher(i+1);
        }
        for(int i=0;i<n;i++){
        t1[i].display();
        }
    }
}




