import java.util.*;
class Employee
{
    Scanner sc = new Scanner(System.in);
    int empid;
    String name;
    Employee(int x)
    {
       System.out.println("enter empid " +x+ ":");
        empid=sc.nextInt();
        sc.nextLine();
       System.out.println("enter name of " +x+ ":");
       name=sc.nextLine();
    }
}
class Teacher extends Employee
{
    Scanner sc = new Scanner(System.in);
    String dept,sub[];
    int n;
    Teacher(int x)
    {
        super(x);
        System.out.println("enter dept of" +x +":");
        dept=sc.nextLine();
        System.out.println("enter no of subject of " +x+ ":");
        n=sc.nextInt();
        sub=new String[n];

        sc.nextLine();
        for(int i=0;i<n;i++)
        {
         System.out.println("enter subject " +(i+1)+ ":");
         sub[i]=sc.nextLine();
        }
    }
    void display(int x)
    {
        System.out.println("empid " + x + ":" + empid);
        System.out.println("name " + x + ":" + name);
        System.out.println("dept" + x + ":" + dept);
        for(int i=0;i<n;i++)
        {
         System.out.println("subject " + (i+1) + ":" + sub[i]);
        }
    }
}
class eleven
{
    
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Teacher t1[];
        System.out.println("number of teachers:");
        int n = sc.nextInt();
        t1=new Teacher[n];
        for(int i=0;i<n;i++)
        {
            t1[i]=new Teacher(i+1);
        }
        for(int i=0;i<n;i++)
        {
            t1[i].display(i+1);
        }
    }
}