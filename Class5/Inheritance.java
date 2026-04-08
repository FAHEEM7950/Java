class Vehicle {
    public void start()
    {
        System.out.println("Vehicle started...");
    }
    public void stop()
    {
        System.out.println("Vehicle stopped...");
    }
}
class Car extends Vehicle
{
    public void playMusic()
    {
        System.out.println("Music played...");
    }
}
class Inheritance
{
    public static void main(String[] args)
    {
        Vehicle v1=new Vehicle();
        v1.start();
        v1.stop();

        Car c=new Car();
        c.start();
        c.playMusic();
        c.stop();
    }
}
