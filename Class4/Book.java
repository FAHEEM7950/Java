public class Book {
    int bid,price,pages;
    String title,aurthor;
    Book()
    {
        bid=101;
        price=200;
        pages=30;
        title="Atomic Habits";
        aurthor="Dr.Abdul kalam";
    }
    Book(int id,int p,int pg,String t,String a)
    {
        bid=id;
        price=p;
        pages=pg;
        title=t;
        aurthor=a;
    }
    public void display()
    {
        System.out.println("Book id : "+bid);
        System.out.println("Book price : "+price);
        System.out.println("Book pages"+pages);
        System.out.println("Book Title : "+title);
        System.out.println("Book aurthor : "+aurthor);
    }
    public static void main(String[] args)
    {
        Book b1=new Book();
        b1.display();
        Book b2=new Book(110,500,50,"Free will","P.Ramash");
        b2.display();
        Book b3=new Book(220,300,20,"Hieght","R.praveen");
        b3.display();
    }
}
