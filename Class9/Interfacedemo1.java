public class Interfacedemo1 {
    public static void main(String[] args)
    {
        I1 i=new Sample();
        i.show();
        // I1 i=new I1();
        // Sample s=new Sample();
        // s.show();
    }
}
interface I1
{
    void show();
}
class Sample implements I1
{
    public void show()
    {
        System.out.println("Show Method");
    }
}
