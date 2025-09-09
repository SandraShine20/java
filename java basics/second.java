import java.util.*;
class addmatrix
{
    int n,m;
    int mat[][];
    addmatrix()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number of rows:");
        this.n = sc.nextInt();
        System.out.println("enter number of cols:");
        this.m = sc.nextInt();
        mat=new int[n][m];

        System.out.println("enter elements:");
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                mat[i][j]=sc.nextInt();
            }
        }
    }

    void add(addmatrix m2)
    {
        int sum[][]=new int[this.n][this.m];
        if(this.n==m2.n && this.m==m2.m)
        {
            for(int i=0;i<n;i++)
            { 
                System.out.println("\n");
                for(int j=0;j<m;j++)
                {
                    sum[i][j]=this.mat[i][j]+m2.mat[i][j];
                }
            }
            for(int i=0;i<n;i++)
            { 
                System.out.print("\n");
                for(int j=0;j<m;j++)
                {
                    System.out.print(sum[i][j]+" ");
                }
            }
        }
        else
        {
            System.out.println("size not match");
        }
    }
}

class second
{
    public static void main(String[] args)
    {
        addmatrix m1=new addmatrix();
        addmatrix m2=new addmatrix();
        m1.add(m2);
    }
}