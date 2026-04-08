import java.util.*;
public class Checksortedornot {

    public static boolean check(int arr[])
    {
        for(int i=0;i<arr.length-1;i++)
        {
            if(arr[i] > arr[i+1]) return false;
        }
        return true;
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int arr[],n,i;
        n=sc.nextInt();
        arr=new int[n];
        for(i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        if(check(arr))
        {
            System.out.print("True");
        }
        else
        {
            System.out.print("False");
        }
    }
}
