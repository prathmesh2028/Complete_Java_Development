package Basic;

class Laptop
{
    String model;
    int price;
    public String toString()
    {
        return model + " : " + price;
    }
    public boolean equals(Laptop that)
    {
        if(this.model.equals(that.model) && this.price == that.price)
        {
            return true;
        }
        return false;
    }
}

public class Obj {
    public static void main(String[] args) {
         Laptop obj1 = new Laptop();
         obj1.model = "HP Victus";
         obj1.price = 45000;

        Laptop obj2 = new Laptop();
        obj2.model = "HP Victus";
        obj2.price = 45000;

        boolean result = obj1.equals(obj2);
        System.out.println(result);
        System.out.println(obj1.toString());
        System.out.println(obj2.toString());
    }
}
