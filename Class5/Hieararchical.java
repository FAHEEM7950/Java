class Animal
{
    public void eat()
    {
        System.out.println("Animal is eating...");
    }
    public void sleep()
    {
        System.out.println("Animal is Sleeping...");
    }
}
class Dog extends Animal
{
    public void guard()
    {
        System.out.println("Dog will protect your home...");
    }
}
class Tiger extends Animal
{
    public void attack()
    {
        System.out.println("Tiger is attacking...");
    }
}
public class Hieararchical {
    public static void main(String[] args)
    {
        Animal a=new Animal();
        a.eat();
        a.sleep();
        Dog d=new Dog();
        d.eat();
        d.sleep();
        d.guard();
        Tiger t=new Tiger();
        t.eat();
        t.sleep();
        t.attack();
    }
}
