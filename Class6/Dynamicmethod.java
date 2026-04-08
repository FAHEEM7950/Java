
class Animal
{
    public void eat()
    {
        System.out.println("Animal is eating...");
    }
    public void sleep()
    {
        System.out.println("Animal is sleeping...");
    }
    public void makesound()
    {
        System.out.println("Animal makes sound...");
    }
}
class Dog extends Animal
{
    public void makesound()
    {
        System.out.println("Barking...");
    }
}
class Tiger extends Animal
{
    public void makesound()
    {
        System.out.println("Roraring...");
    }
}
class Cat extends Animal
{
    public void makesound()
    {
        System.out.println("Meowing...");
    }
}
public class Dynamicmethod {
    public static void main(String[] args)
    {
        Animal a=new Animal();
        a.makesound();
        a=new Dog();
        a.makesound();
        a=new Tiger();
        a.makesound();
        a=new Cat();
        a.makesound();
        
    }
}
