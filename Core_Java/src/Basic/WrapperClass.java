package Basic;

public class WrapperClass {
    public static void main(String[] args) {
        int num = 7;
//        Integer num1 = new Integer(88); // boxing
        Integer num1 = 88; // autoboxing

        int num2 = num1.intValue(); // auto-unboxing
        System.out.println(num1);
        System.out.println(num2);


        String str = "123";
        int num3 = Integer.parseInt(str);
        System.out.println(num3);
    }
}
