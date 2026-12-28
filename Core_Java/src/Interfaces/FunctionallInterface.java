package Interfaces;

@FunctionalInterface
interface A
{
    void show();
}

public class FunctionallInterface {
    public static void main(String[] args) {

        A obj = () -> System.out.println("In obj Show");
        obj.show();

        A obj2 = () ->
        {
            System.out.println("in A obj2 show");
        };
        obj2.show();
    }
}
