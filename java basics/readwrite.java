import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class readwrite {

    public static void main(String[] args) throws IOException {
        try {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter file name:");
        String filen = sc.next();
        File file = new File(filen);
        if (!file.isFile()) {
            try {
                file.createNewFile();
            } catch (IOException ex) {
            }
        }
        BufferedWriter brw = new BufferedWriter(new FileWriter(filen,true));
        String str="";
        System.out.println("enter file content:type exit to stop");
        while (true) {
           str = sc.nextLine();
            if (str.equals("exit"))
            {
                break;
            }
            else{
                brw.write(str + System.lineSeparator());
                // brw.write(str);
                brw.newLine();
                brw.flush();
            }
        }


        BufferedReader brr=new BufferedReader(new FileReader(filen));
        String line;
        while((line=brr.readLine())!=null)
        {
            System.out.println(line);
        }
    }
    catch (IOException e) {
    }
} 
}
