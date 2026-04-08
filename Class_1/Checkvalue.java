import java.util.*;

public class Checkvalue {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n;
        n = sc.nextInt();

        int arr[] = new int[n];
        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();
        check(arr, k);
    }

    public static void check(int arr[], int k)
    {
        boolean found = false;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == k)
            {
                found = true;
                break;
            }
        }
        if(found)
            System.out.println("Value is present");
        else
            System.out.println("Value is not present");
    }
}