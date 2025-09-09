
import java.util.Scanner;
import hai.*;

public class interf
{
 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int ch=0;
    while(ch<3)
    {
      System.out.println("1.Area of triangle");
      System.out.println("2.Area of circle");
      System.out.println("3.exit");
      ch=sc.nextInt();
      switch (ch) {
          case 1:
            System.out.println("enter base :");
            int b = sc.nextInt();
            System.out.println("enter height :");
            int h = sc.nextInt();
            hai.triangle t1=new hai.triangle(b,h);
            t1.area();
            break;
          case 2:
            System.out.println("enter radius:");
            int r=sc.nextInt();
            hai.circle c1=new circle(r);
            c1.area();
          case 3:
            System.exit(0);
          default:
              throw new AssertionError();
      }
    }
 }   
}
