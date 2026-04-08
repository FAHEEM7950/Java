class Animal
{
    public void sleep()
    {
        System.out.println("My Animal is Sleeping");
    }
    public void eat()
    {
        System.out.println("My Animal is eating");
    }
}
class Dog extends Animal
{
    public void guard()
    {
        System.out.println("Dog will protect our home");
    }
}
public class Singlelev {
    public static void main(String[] args)
    {
        Animal a=new Animal();
        a.sleep();
        a.eat();

        Dog d=new Dog();
        d.sleep();
        d.eat();
        d.guard();
    }
}
