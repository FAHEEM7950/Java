
public class MethodOverloading1 {
    public int max(int a,int b)
    {
        if(a>b)
            return a;
        else
            return b;
    }
    public int max(int a,int b,int c)
    {
        if(a>b && a>c)
            return a;
        else if(b>c)
            return b;
        else
            return c;
    }
    public double max(double a,double b)
    {
        if(a>b)
            return a;
        else
            return b;
    }
    public static void main(String[] args)
    {
        MethodOverloading1 o1=new MethodOverloading1();
        System.out.println(o1.max(10,20));
        System.out.println(o1.max(10,20,30));
        System.out.println(o1.max(3.9,5.8));
    }
}
