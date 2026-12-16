package OOP;
class Mobilee
{

    public Mobilee()
    {
        brand = "";
        price = 200;
        name = "Phone";
        System.out.println("In constructor");
    }

    // instance variable


    String brand;

    // static
    // making something as a class member and not a object member
    // static belongs to a class and not to any object
    static String name;
    int price;

    static
    {
        name = "Phone";
        System.out.println("In static block");
    }

    public void show()
    {
        System.out.println(name + " " + brand  + " " + price);
    }

    public static void show1()
    {
        System.out.println("In static method of Mobilee");
    }
}
public class StaticMethod {
    public static void main(String[] args) throws ClassNotFoundException {


//        Mobilee obj1 = new Mobilee();
//        obj1.brand = "apple";
//        obj1.price = 1500;
//        obj1.name = "Iphone 18";
//
//        Mobilee obj2 = new Mobilee();
//        obj2.brand = "Samsung";
//        obj2.name = "Samsung Galazy F70";
//        obj2.price = 25000;
//
//        Mobile.name = "Smartphone";
//
//        obj1.show();
//        obj2.show();
//
//        Mobilee.show1();

        // loding static block in code without creating class
        Class.forName("OOP.Mobilee");


    }
}
