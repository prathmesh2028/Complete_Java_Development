package OOP;

class Mobile
{

    // instance variable


    String brand;

    // static
    // making something as a class member and not a object member
    // static belongs to a class and not to any object
    static String name;
    int price;

    public void show()
    {
        System.out.println(name + " " + brand  + " " + price);
    }
}

public class StaticKeyword {
    public static void main(String[] args)
    {
        Mobile obj1 = new Mobile();
        obj1.brand = "apple";
        obj1.price = 1500;
        obj1.name = "Iphone 18";

        Mobile obj2 = new Mobile();
        obj2.brand = "Samsung";
        obj2.name = "Samsung Galazy F70";
        obj2.price = 25000;

        Mobile.name = "Smartphone";

        obj1.show();
        obj2.show();



    }
}
