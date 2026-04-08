import java.util.*;

public class Gross {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int id=sc.nextInt();
        // sc.nextLine();
        String name = sc.nextLine();
        float sal=sc.nextFloat();
        int da=sc.nextInt();
        int ta=sc.nextInt();
        int hra=sc.nextInt();
        float gross = sal+ta+da+hra;
        float pt=2000;
        float net=gross-pt;
        System.out.println("Employee id: "+id);
        System.out.println("Employee name: "+name);
        System.out.println("Gross Salary: "+gross);
        System.out.println("Net Salary: "+net);
    }
}
