class Animal
{
    public void eat()
    {
        System.out.println("Animal is eating...");
    }
    public void makesound()
    {
        System.out.println("Animal makes sound...");
    }
}
class Tiger extends Animal
{   @Override
    public void makesound()
    {
        System.out.println("Tiger is roaring...");
    }
}
public class Methodoverriding {
    public static void main(String[] args)
    {
        Animal a=new Animal();
        a.eat();
        a.makesound();
        Tiger t=new Tiger();
        t.eat();
        t.makesound();
    }
}
