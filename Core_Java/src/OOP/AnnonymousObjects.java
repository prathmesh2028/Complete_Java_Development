package OOP;

class A
{
    public A()
    {
        System.out.println("Object created");
    }
    public void show()
    {
        System.out.println("In A show");
    }
}

public class AnnonymousObjects {
    public static void main(String[] args) {
        new A(); // annonymous objects
//         we cannot reuse them

        new A().show();
    }
}
