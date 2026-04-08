import java.util.*;
public class Findingmaxmin {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n,i;
        n=sc.nextInt();
        int arr[]=new int[n];
        for(i=0;i<n;i++)
        {
            arr[i] = sc.nextInt();
        }
        int min=findingmin(arr);
        int max=findingmax(arr);
        System.out.println(min);
        System.out.println(max);
    }

    public static int findingmin(int arr[])
    {
        int m=arr[0];
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i] < m)
            {
                m=arr[i];
            }
        }
        return m;
    }

    public static int findingmax(int arr[])
    {
        int m=arr[0];
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]>m)
            {
                m=arr[i];
            }
        }
        return m;
    }
}
