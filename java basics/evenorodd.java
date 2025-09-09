
import java.io.*;
import java.util.Scanner;

public class evenorodd {

    public static void main(String[] args) throws IOException {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the filename: ");
            String filename = sc.nextLine();
            BufferedReader br = new BufferedReader(new FileReader(filename));

            System.out.println("Enter the evenfilename: ");
            String evenfile = sc.nextLine();
            BufferedWriter evbr = new BufferedWriter(new FileWriter(evenfile));

            System.out.println("Enter the oddfilename: ");
            String oddfile = sc.nextLine();
            BufferedWriter odbr = new BufferedWriter(new FileWriter(oddfile));

            String line;
            while ((line = br.readLine()) != null) {
                int num = Integer.parseInt(line);
                System.out.println(num);
                if (num % 2 == 0)
                {
                    evbr.write(line);
                    evbr.newLine();
                } else {
                    odbr.write(line);
                    odbr.newLine();
                }
            }
            br.close();
            odbr.close();
            evbr.close();
        }catch(IOException e){
               }
    }
}

// public class evenorodd {
//     public static void main(String[] args) {
//         try{
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the filename: ");
//         String filename = sc.next();
//         File file= new File(filename);
//         if(!file.exists()){
//             try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
//                 String str="";
//                 while(true){
//                     System.out.println("Enter a number: ");
//                     str=sc.next();
//                     if(str.equals("exit")) break;
//                     writer.write(str);
//                     writer.newLine();
//                 }
//             }
//         }
//         BufferedReader reader = new BufferedReader(new FileReader(filename));
//         System.out.println("Enter the filename: ");
//         String evenfile = sc.next();
//         String oddfile = "odd.txt";
//         BufferedWriter evenWriter = new BufferedWriter(new FileWriter(evenfile));
//         String line;
//         while ((line=reader.readLine()) != null){
//             int number = Integer.parseInt(line);
//             if(number%2 ==0){
//                 evenWriter.write(line);
//                 evenWriter.newLine();
//             }
//         }
//         reader.close();
//         evenWriter.close();
//         sc.close();
//     }
//     catch(IOException e){
//     }
// }

// }
