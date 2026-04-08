import java.util.*;
public class DiagonalandAntidiagonal {

    public static int findAntidiagonal(int arr[][])
    {
        int sum=0;
        for(int i=0;i<arr.length;i++)
        {
            int j=arr.length-i-1;
            sum += arr[i][j];
        }
        return sum;
    }

    public static int findDiagoalsum(int arr[][])
    {
        int sum=0;
        for(int i=0;i<arr.length;i++)
        {
            sum += arr[i][i];
        }
        return sum;
    }

    public static void display(int arr[][])
    {
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int arr[][],i,j,row,col;
        row=sc.nextInt();
        col=sc.nextInt();
        arr=new int[row][col];
        for(i=0;i<row;i++)
        {
            for(j=0;j<col;j++)
            {
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("Given 2D-array is: ");
        display(arr);
        int d1=findDiagoalsum(arr);
        System.out.println("Diagonal sum = "+d1);
        int d2=findAntidiagonal(arr);
        System.out.println("Anti-Diagonal sum = "+d2);
    }
}
