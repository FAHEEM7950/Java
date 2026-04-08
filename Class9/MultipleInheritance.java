// package Class9;

public class MultipleInheritance {
    public static void main(String[] args)
    {
        Inf1 i1=new Test();
        System.out.println(Inf1.x);
        i1.show();
        i1.message();
        Inf2 i=new Test();
        System.out.println(Inf2.y);
        i.display();
        i.message();
    }
}
interface Inf1
{
    int x=100;
    void show();
    void message();
}
interface Inf2{
    int y=200;
    void display();
    void message();
}
class Test implements Inf1,Inf2
{
    public void show()
    {
        System.out.println("This is Show Method");
    }
    public void display()
    {
        System.out.println("This is Display Method");
    }
    public void message()
    {
        System.out.println("This is Message Method");
    }
}