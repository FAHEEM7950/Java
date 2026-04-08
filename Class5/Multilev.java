class vehicle
{
    public void start()
    {
        System.out.println("Vehicle Started...");
    }
    public void stop()
    {
        System.out.println("Vehicle Stopped...");
    }
}
class car extends vehicle
{
    public void playmusic()
    {
        System.out.println("Music playing...");
    }
}
class electriccar extends car
{
    public void charge()
    {
        System.out.println("Car Charging...");
    }
}
public class Multilev {
    public static void main(String[] args)
    {
        electriccar ec=new electriccar();
        ec.start();
        ec.playmusic();
        ec.charge();
        ec.stop();
    }
}
