package ExceptionHandling;

public class PrintingException {
    public static void main(String[] args) {
        int[] nums = new int[5];
        int i = 2;
        int j = 0;
        String str = null;
        try{
            j = 18/i;
            System.out.println(str.length());
            System.out.println(nums[1]);
            System.out.println(nums[5]);
        }
        catch (ArithmeticException e)
        {
            System.out.println("Cannot Divide by 0...!");
        }
        catch (ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Array index out of bounds :) ");
        }
        catch (NullPointerException e)
        {
            System.out.println("String is null");
        }
        catch (Exception e)
        {
            System.out.println("SOmethign went wrong...!");
        }
    }
}
