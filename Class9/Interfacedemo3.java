// package Class9;

public class Interfacedemo3 {
    public static void main(String[] args)
    {
        Vehicle v;
        v=new Bike();
        System.out.println(v.getNoOfWheels());
        System.out.println(v.getSeatingCapacity());
        v=new Auto();
        System.out.println(v.getNoOfWheels());
        System.out.println(v.getSeatingCapacity());
        v=new Car();
        System.out.println(v.getNoOfWheels());
        System.out.println(v.getSeatingCapacity());
    }
}
interface Vehicle
{
    int getNoOfWheels();
    int getSeatingCapacity();
}
class Bike implements Vehicle{
    public int getNoOfWheels()
    {
        return 2;
    }
    public int getSeatingCapacity()
    {
        return 2;
    }
}
class Auto implements Vehicle{
    public int getNoOfWheels()
    {
        return 3;
    }
    public int getSeatingCapacity()
    {
        return 4;
    }
}
class Car implements Vehicle
{
    public int getNoOfWheels()
    {
        return 4;
    }
    public int getSeatingCapacity()
    {
        return 5;
    }
}