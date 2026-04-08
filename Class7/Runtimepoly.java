package Class7;
class A{
    public void show()
    {
        System.out.println("Show method from class A");
    }
}
class B extends A{
    @Override
    public void show()
    {
        System.out.println("Show method from class B");
    }
}
class C extends A{
    @Override
    public void show()
    {
        System.out.println("Show method from class C");
    }
}
public class Runtimepoly {
    public static void main(String[] args)
    {
        A a;
        a=new A();
        a.show();
        a=new B();
        a.show();
        a=new C();
        a.show();
    }
}
