// package Class9;

public class Interfacedemo2 {
    public static void main(String[] args)
    {
        I2 i=new Test();
        i.show();
        System.out.println(I2.x);
        // I2.x=20;
    }
}
interface I2
{
    int x=10;
    public void show();
}
class Test implements I2
{
    public void show()
    {
        System.out.println("Interface demo");
    }
}
