package OOP;
class Calculator
{
    int a;

    public int add(int num1 , int num2)
    {
        return num1 + num2;
    }
}
public class Sample {
    public static void main(String[] args)
    {
        // JVM creates object through blueprint called as a class
        int n1 = 4 , n2 = 5;

        Calculator calc = new Calculator();

        int result = calc.add(n1,n2);

        System.out.println(result);

    }
}
