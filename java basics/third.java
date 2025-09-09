import java.util.*;
class complex
{
    int real;
    int imag;
    complex(int x)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter real part of "+x+" :" );
        this.real = sc.nextInt();
        System.out.println("enter number of cols: "+x+" :");
        this.imag = sc.nextInt();
    }

    void add(complex c2)
    {
        int r,i;
        r=this.real+c2.real;
        i=this.imag+c2.imag;
        System.out.println(r + "i + " + i);
        
    }
}

class third
{
    public static void main(String[] args)
    {
        complex c1=new complex(1);
        complex c2=new complex(2);
        c1.add(c2);
    }
}