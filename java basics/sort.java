
import java.util.Scanner;

class gett {

    Scanner sc = new Scanner(System.in);
    String s[];
    int n;

    gett(int size) {
        n = size;
        s = new String[n];
        System.out.println("enter Strings to sort:");
        for (int i = 0; i < n; i++) {
            s[i] = sc.next();
        }
    }

    void sort() {
        int arr[]=new int[n];
        System.out.println(n);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (s[j].compareTo(s[j + 1]) > 0) {
                    String temp = s[j];
                    s[j] = s[j + 1];
                    s[j + 1] = temp;
                }
            }
        }
        for (int i = 0; i < n; i++) {
            System.out.println(s[i]);
        }

    }
}

public class sort {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size:");
        int n = sc.nextInt();
        gett g = new gett(n);
        g.sort();
    }
}
