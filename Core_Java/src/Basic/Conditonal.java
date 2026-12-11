package Basic;

public class Conditonal {
    public static void main(String[] args)
    {
//        int x = 8;

//        if(x > 10 && x <= 20)
//            System.out.println("Hello");
//        else
//            System.out.println("byeee");



        // max of a and b
        int a = 5;
        int b = 7;
//        if(a > b) System.out.println(a);
//        else System.out.println(b);



        int x = 8 , y = 7 , z = 6;
        if(x > y && x > z)
        {
            System.out.println(x + " x is the greater");
        }
        else if (y > x && y > z) System.out.println(y + " y is greater");
        else
            System.out.println(z + "z is the greater");

    }
}
