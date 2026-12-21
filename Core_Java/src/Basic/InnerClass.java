package Basic;

class A
{
    int age;
    public void show()
    {
        System.out.println("IN show");
    }
    static class B
    {
        public void config()
        {
            System.out.println("In config");
        }
    }
}

public class InnerClass {
    public static void main(String[] args) {
//        A obj = new A();
//        A.B obj1 = obj.new B();
//        A.B obj = new A.B(); // if B is a static class
//        obj.config();



        // annonymous class
        A obj = new A()
        {
            public void show()
            {
                System.out.println("In new show");
            }
        };
        obj.show();

    }
}
