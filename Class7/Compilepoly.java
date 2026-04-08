package Class7;

public class Compilepoly {
    public int add(int x,int y)
    {
        return x+y;
    }
    public float add(float x,float y)
    {
        return x+y;
    }
    public static void main(String[] args)
    {
        Compilepoly c=new Compilepoly();
        System.out.println(c.add(10,20));
        System.out.println(c.add(3.4f,4.2f));
    }
}
