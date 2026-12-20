package Basic;
class Calc
{
    public final void  show()
    {
        System.out.println("in calc show");
    }
    public void add(int a , int b)
    {
        System.out.println(a+b);
    }
}
class AdvCalc extends Calc
{
//    public show()
//    {
//        System.out.println("by Jhon");
//    }
}
public class FinalKeyword {
    public static void main(String[] args) {
        final int n = 8;
         //n = 9; // not possible

        AdvCalc obj = new AdvCalc();
        obj.show();
        obj.add(1,2);

    }
}
