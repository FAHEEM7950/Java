class Parent
{
    int x=10;
    void show()
    {
        System.out.println("Parent class Method");
    }
    public Parent()
    {
        System.out.println("Parent class aonstructor");
    }
}
class Child extends Parent
{
    int x=20;
    public Child()
    {
        super();
        System.out.println("Child class constructor");
    }
    void show()
    {
        super.show();
        System.out.println(super.x);
    }
}
public class Superkeyword {
    public static void main(String args[])
    {
        Child obj=new Child();
        obj.show();
    }
}
