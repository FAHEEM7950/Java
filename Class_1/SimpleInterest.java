import java.util.*;
public class SimpleInterest {
    public static void main(String args[])
    {
       Scanner sc=new Scanner(System.in);
       float P=sc.nextFloat();
       int T=sc.nextInt();
       float R=sc.nextFloat();
       float SI=(P*T*R)/100;
       System.out.print("Simple Interse is: "+SI);
    }
}
