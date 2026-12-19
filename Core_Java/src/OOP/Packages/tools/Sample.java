package OOP.Packages.tools;

class Calc
{
    public int add(int a , int b)
    {
        return a + b;
    }
    public int sub(int a , int b)
    {
        return a-b;
    }
}
class AdvCalc extends Calc // single level inheritence
{
    public int multi(int a, int b)
    {
        return a*b;
    }
    public int div(int a, int b)
    {
        return a/b;
    }
}
class VeryAdvCalc extends AdvCalc // multilevel inheritance
{
    public double power(int a, int b)
    {
        return Math.pow(a,b);
    }
}
public class Sample {
    public static void main(String[] args) {

        AdvCalc ac = new AdvCalc();
        int r1 = ac.add(1,2);
        int r2 = ac.sub(1,2);
        int r3 = ac.div(1,2);
        int r4 = ac.multi(1,2);

        VeryAdvCalc vc = new VeryAdvCalc();
        double r5 = vc.power(2,5);

        System.out.println(r1 + " " + r2 + " " + r3 + " " + r4);
        System.out.println("\n " + r5);
    }
}
