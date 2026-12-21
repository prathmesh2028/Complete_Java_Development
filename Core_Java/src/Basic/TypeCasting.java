package Basic;

class P
{
    public void show1()
    {
        System.out.println("In P show");
    }
}
class C extends P
{
    public void show2()
    {
        System.out.println("In show Q");
    }
}
public class TypeCasting {
    public static void main(String[] args) {
//        double d = 4.5;
//        int i = (int)d;
//        System.out.println(d);
//        System.out.println(i);

        // upcasting
        P obj = (P)new C();
        obj.show1();

        // downcasting
        C obj1 = (C) obj;
        obj1.show2();
    }
}
