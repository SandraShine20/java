import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class set 
{
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Set<Integer> s=new LinkedHashSet<Integer>();
        
        int ch;
        System.out.println("choose an option:");
        do{
            System.out.println("choose an option:");
            System.out.println("1.add:");
            System.out.println("2.remove:");
            System.out.println("3.display:");
            System.out.println("4.search:");
            System.out.println("5.exit:");
            ch = sc.nextInt();

            switch(ch)
            {
                case 1:System.out.println("enter element to insert");
                s.add(sc.nextInt());
                break;
                case 2:
                System.out.println("enter element to remove:");
                s.remove(sc.nextInt());
                break;
                case 3:
                System.out.println(s);
                break;
                case 4:
                System.out.println("enter element to search");
                if(s.contains(sc.nextInt()))
                {
                    System.out.println("element found");
                }
                else
                {
                    System.err.println("element not found");
                }
                break;
                default:
                break;
            }

        }while(ch<5);

    }
}
