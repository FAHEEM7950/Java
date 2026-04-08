package class8;
import java.util.*;
abstract class Sample()
{
    public Sample()
    {
        System.out.println("Abstract class constructor");
    }
    public abstract void show();
}
class Test extends Sample{
    public Test()
    {
        System.out.println("Test class constructor");
    }
    public void show()
    {
        System.out.println("This is abstract method");
    }
}
public class Abstractconstructor {
    public static void main(String[] args)
    {
        Sample s;
        s=new Test();
        s.show();
    }
}
