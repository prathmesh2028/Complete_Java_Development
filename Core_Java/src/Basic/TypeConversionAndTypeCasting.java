package Basic;

public class TypeConversionAndTypeCasting {
    public static void main(String[] args)
    {
        float f = 5.6f;
        int x = (int)f;
        System.out.println(x);

//        byte b = 127;
//        int a = b;
//        System.out.println(a);

        int a = 12;
        byte k = (byte)a; //
        System.out.println(k);


        // type promotion
        byte p = 10;
        byte q = 30;
        int result = p*q;
        System.out.println(result);





    }
}
