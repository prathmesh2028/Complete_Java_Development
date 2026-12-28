package ExceptionHandling;

class A
{
   public void show() throws ClassNotFoundException
   {
       Class.forName("java.util.Calenda");
   }
}

public class ThrowsKeyword {
    public static void main(String[] args) throws ClassNotFoundException {

        A obj = new A();
        obj.show();
    }
}
