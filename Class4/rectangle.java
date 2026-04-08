
 public class rectangle{
    int length,breadth;
    String colour="black";
    int area;
    public rectangle()
    {
        length=10;
        breadth=10;
    }
    public rectangle(int l)
    {
        length=l;
        breadth=l;
        colour="red";
    }
    public rectangle(int l,int b)
    {
        length=l;
        breadth=b;
        colour="blue";
    }
    public rectangle(int l,int b,String c)
    {
        int length=l;
        int breadth=b;
        colour=c;
    }
    public void calculate(){
        area=length*breadth;
    }

    public static void main(String[] args)
    {
        rectangle r1=new rectangle();
    rectangle r2=new rectangle(10);
    rectangle r3=new rectangle(10,20);
    rectangle r4=new rectangle(10,20,"yellow");
    System.out.println("Length = "+r1.length+"Breadth = "+r1.breadth+"Colour = "+r1.colour);
    System.out.println("Length = "+r2.length+"Breadth = "+r2.breadth+"Colour = "+r2.colour);
    System.out.println("Length = "+r3.length+"Breadth = "+r3.breadth+"Colour = "+r3.colour);
    System.out.println("Length = "+r4.length+"Breadth = "+r4.breadth+"Colour = "+r4.colour);
    }
}
