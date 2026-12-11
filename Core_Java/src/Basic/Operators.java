package Basic;

public class Operators {
    public static void main(String[] args)
    {
        // Arithematic operators
//        int num1 = 7;
//        int num2 = 5;
//        int result = num1 + num2;
//        System.out.println(result);
//        result = num1 * num2;
//        System.out.println(result);
//        num1 += 8;
//        System.out.println(num1);
//        num1++; // post increment
//        System.out.println(num1);
//        num1--;
//        System.out.println(num1);
//        ++num1; // pre increment
//        System.out.println(num1);
//        result = num1 % num2;
//        System.out.println(result);


        // Relational operators (boolean value)
        int x = 6 , y = 5;
        boolean result = x < y;
//        boolean result = x >= y;
//        boolean result = x <= y;
//        boolean result = x > y;
//        System.out.println(result);


        //LOGICAL OPERATORS (AND OR NOT)
        // && , || , !

        int a = 5 , b = 9;
        int p = 7 , q = 5;
//        boolean r = p > q || a < b;
        boolean r = p < q || a < b;
        System.out.println(r);

    }

}
