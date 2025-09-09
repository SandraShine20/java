
import java.util.PriorityQueue;
import java.util.Scanner;

public class queue 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        PriorityQueue<String> q=new PriorityQueue<String>();
        System.out.println("enter size:");
        int ch;
        int n = sc.nextInt();
        do{
            System.out.println("choose an option:");
            System.out.println("1.add:");
            System.out.println("2.remove:");
            System.out.println("3.peek:");
            System.out.println("4.display:");
            System.out.println("5.exit:");
            ch = sc.nextInt();

            switch(ch)
            {
                case 1:System.out.println("enter element to insert");
                q.add(sc.next());
                break;
                case 2:
                q.remove();
                break;
                case 3:
                System.out.println(q.peek());
                break;
                case 4:
                System.out.println(q.getClass());
                break;
                default:
                break;
            }

        }while(ch<5);

    }
}
