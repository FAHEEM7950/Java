import java.util.*;
public class Betweenoddnumber {

    public static int check(int arr[])
    {
        int count=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]%2 != 0 && arr[i+2]%2 !=0)
            {
                if(arr[i+1]%2 == 0)
                {
                    count++;
                }
            }
        }
        return count;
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
        int count=check(arr);
        System.out.print(count);
    }
}