import java.util.*;
class Product
{
    int pcode;
    String pname;
    int price;

    void details(int n)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter product code of " + n +":");
        pcode = sc.nextInt();
        sc.nextLine();
        System.out.println("enter product name of " + n +":");
        pname = sc.nextLine();
        System.out.println("enter product price of " + n +":");
        price = sc.nextInt();
    }
    void lowest(Product p2,Product p3)
    {
        if(this.price<p2.price && this.price<p3.price)
        {
            System.out.println(this.pname+"has the lowest price");
        }
        else if(p2.price<this.price && p2.price<p3.price)
        {
            System.out.println(p2.pname+"has the lowest price");
        }
        else
        {
            System.out.println(p3.pname+" has the lowest price");
        }
    }
}
class first
{
    public static void main(String[] args)
    {
        Product p1 = new Product();
        Product p2 = new Product();
        Product p3 = new Product();

        p1.details(1);
        p2.details(2);
        p3.details(3);

        p1.lowest(p2,p3);

    }
}