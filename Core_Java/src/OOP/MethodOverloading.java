package OOP;
class Calculatorr
{
    int a;

    // METHOD OVERLOADING

    public int add(int num1 , int num2)
    {
        return num1 + num2;
    }
    public int add(int num1 , int num2 , int num3)
    {
        return num1 + num2 + num3;
    }
    public double add(double num1 , int num2)
    {
        return num1 + num2;
    }
}
public class MethodOverloading {
    public static void main(String[] args)
    {
        // JVM creates object through blueprint called as a class
        int n1 = 4 , n2 = 5;
        Calculatorr calc = new Calculatorr();
        int result = calc.add(n1,n2);
        System.out.println(result);

        System.out.println(calc.add(1,2));
        System.out.println(calc.add(1,2,5));


    }
}
