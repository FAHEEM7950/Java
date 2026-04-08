package class8;
import java.util.*;
abstract class Shape
    {
        Scanner sc=new Scanner(System.in);
        double s1,s2;
        double area;
        public abstract void getInput();
        public abstract void cal_Area();
        public void show_Area()
        {
            // System.out.println("Area = "+area);
            System.out.printf("%.2f",area);
        }
    }
    class Rectangle extends Shape
    {
        public void getInput()
        {
            System.out.println("Enter Inputs");
            s1=sc.nextInt();
            s2=sc.nextInt();
        }
        public void cal_Area()
        {
            area=s1*s2;
        }
    }
    class Circle extends Shape
    {
        final double pi=3.142;
        public void getInput()
        {
            System.out.println("Enter radius of circle");
            s1=sc.nextDouble();
        }
        public void cal_Area()
        {
            area=pi*s1*s1;
        }
    }
public class Abstractclass {
        public static void main(String[] args)
        {
            Shape s;
            s=new Rectangle();
            System.out.println("Parent Class rference variable holds Rectangle Instance");
            s.getInput();
            s.cal_Area();
            s.show_Area();
            s=new Circle();
            System.out.println("Parent Class rference variable holds Circle Instance");
            s.getInput();
            s.cal_Area();
            s.show_Area();
            

    }
}
