package OOP;

class X
{
    public void show()
    {
        System.out.println("In A show");
    }
    public void config()
    {
        System.out.println("in A config");
    }
}
class Y extends X
{
    @Override
    public void show()
    {
        System.out.println("IN B show");
    }

    @Override
    public void config() {
        System.out.println("in B config");
    }
}


public class MethodOverriding {
    public static void main(String[] args) {

        X obj = new X();
        obj.show();
    }
}
