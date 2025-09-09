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

    void symm()
    {
        int trans[][]=new int[this.m][this.n];
        int flag=1;
        for(int i=0;i<m;i++)
        { 
            for(int j=0;j<n;j++)
            {
                trans[i][j]=this.mat[j][i];
            }
        }
        for(int i=0;i<n;i++)
        { 
            for(int j=0;j<m;j++)
            {
                if(this.mat[i][j]!=trans[i][j])
                {
                    System.out.println("not symmetric");
                    flag = 0;
                }
                if(flag==1)
                {
                    System.out.println("symmetric");
                }
            }
        }
    }
}

class second
{
    public static void main(String[] args)
    {
        addmatrix m1=new addmatrix();
         m2=new addmatrix();
        m1.add(m2);
    }
}