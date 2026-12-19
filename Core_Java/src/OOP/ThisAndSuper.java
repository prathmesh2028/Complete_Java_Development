package OOP;

class P
{
    public P()
    {
        super();
        System.out.println("In P");
    }
    public P(int n)
    {
        super();
        System.out.println("In int P");
    }
}
class Q extends P
{
    public Q()
    {
        super();
        System.out.println("in Q");
    }
    public Q(int n)
    {
        this();
        System.out.println("In Q int");
    }
}

public class ThisAndSuper {
    public static void main(String[] args) {

//        Q obj = new Q(2);
        Q obj1 = new Q(1);
    }
}
