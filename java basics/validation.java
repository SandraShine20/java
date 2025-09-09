
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
class nameexcept extends RuntimeException
{

    public nameexcept(String s) {
        super(s);    
    }
}
class passexcept extends RuntimeException
{

    public passexcept(String s) {
        super(s);    
    }
}
class user
{
    String name;
    String paswd;
    user(String n,String p)
    {
        name=n;
        paswd=p;
    }

    void login(String n,String p)
    {
        try
        {
            if(name.equals(n)&&paswd.equals(p))
            {
                System.out.println("Login succesfull...");
            }
            else
            {
                throw new nameexcept("Incorrect password or username");
            }
        }
        catch(nameexcept l)
        {
            System.out.println(l.getMessage());
        }
    }

}

public class validation 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Register");
        System.out.println("enter Name:");
        String name=sc.next();
        try
        {
            for(int i=0;i<name.length();i++)
            {
                char ch = name.charAt(i);
                if((ch>=65&&ch<=90)||(ch>=97&&ch<=122))
                {
                    continue;
                }
                else
                {
                    throw new nameexcept("Name must have only characters");
                }
            }
        }
        catch(nameexcept e)
        {
            System.out.println(e.getMessage());
            System.exit(0);
        }
        System.out.println("enter password:");
        String pass=sc.next();

        try{
            int p=0;
            if(pass.length()<8)
            {
                throw new passexcept("password must have more than 8 characters");
            }
            Pattern pt = Pattern.compile(".*\\d.*");
            Matcher matcher=pt.matcher(pass);
            if(matcher.matches())
            {
                p=1;
            }
            if(p==0)
            {
                throw new nameexcept("Password must have a number");
            }
        }
        catch(passexcept pe)
        {
            System.out.println(pe.getMessage());
            System.exit(0);
        }
        catch(nameexcept ne)
        {
            System.out.println(ne.getMessage());
            System.exit(0);
        }
        user u1 = new user(name,pass);
        System.out.println(u1.name);
        System.out.println(u1.paswd);

        System.out.println("login");
        System.out.println("enter userName:");
        String n=sc.next();
        System.out.println("enter password:");
        String p=sc.next();
        u1.login(n, p);
    }
}
