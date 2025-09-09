
import java.io.File;
import java.util.Scanner;
public class dir 
{
    static void listfile(File dir)
    {
        File[] filelist=dir.listFiles();
        if(filelist != null)
        {
            for(File file : filelist)
            {
                System.out.println(file.getName());
                if(file.isDirectory())
                {
                    listfile(file);
                }
            }
        }
        else
        System.out.println("no files found");
    }
    static void search(File dir,String filename)
    {
        File[] filelist=dir.listFiles();
        if(filelist != null)
        {
            for(File file : filelist)
            {
                if(file.isFile() && file.getName().equals(filename))
                {
                    System.out.println("Search file found at:"+file.getAbsolutePath());
                }
                else if(file.isDirectory())
                {
                    search(file,filename);
                }
            }
        }
        else
        {
            System.out.println("file not found");
        }
    }
    public static void main(String[] args) 
    {
       Scanner sc = new Scanner(System.in);
       System.out.println("enter directory name:"); 
       String directory=sc.nextLine();
       File f1=new File(directory);
       if(f1.isDirectory())
       {
            listfile(f1);
            System.out.println("enter file name to search:");
            String srch = sc.nextLine();
            search(f1,srch); 
       }
       else
       {
        System.out.println("no such directory");
       }
    }
}
