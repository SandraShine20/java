import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

class copy
{
    public static void main(String[] args)  throws IOException
    {
        Scanner sc=new Scanner(System.in);
        FileInputStream fis=new FileInputStream("sandra");
        byte[] b=new byte[fis.available()];
        fis.read(b);
        fis.close();
        String str=new String(b);
        System.out.println("enter new file name:");
        String filename = sc.nextLine();
        FileOutputStream fos = new FileOutputStream(filename);
        fos.write(str.getBytes());
    }
}

