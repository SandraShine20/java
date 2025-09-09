import java.util.*;

class prime extends Thread
{
    int n;
    prime(int limit)
    {
        n=limit;
    }
    int isprime(int num)
    {
        for(int i=2;i*i<num;i++)
        {
            if(num%i==0)
            {
                return 0;
            }
        }
        return 1;
    }
    public void run()
    {
        for(int i=2;i<=n;i++)
        {
            if(isprime(i)==1)
            {
                System.out.println(i+" is prime");
            }
        }
    }
}

class fibb implements Runnable
{
    int n;
    fibb(int lim)
    {
        n=lim;
    }
    public void run()
    {
        int a = 0;
        int b = 1;
        for(int i=1;i<=n;i++)
        {
            System.out.println(a);
            int c=a+b;
            a=b;
            b=c;
        }
    }
}

public class threadrunn 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter limit:");
        int lim=sc.nextInt();
        prime p1=new prime(lim);
        p1.start();
        
        fibb f1=new fibb(lim);
        Thread t1=new Thread(f1);
        t1.start();
    }
}
