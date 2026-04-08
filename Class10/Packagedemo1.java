import java.util.Scanner;
import java.lang.Math;
class Packagedemo1{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int x,y;
        x=sc.nextInt();
        y=sc.nextInt();
        System.out.println("Maximum = "+Math.max(x,y));
        System.out.println("Square value of "+y+" is : "+Math.sqrt(y));
    }
}