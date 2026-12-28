package ExceptionHandling;

public class ThrowKeyword {
    public static void main(String[] args) {
        int i = 20;
        int j = 0;
        try
        {
            j = 18/i;
            if(j == 0)
            {
                throw new ArithmeticException("I don't want to print 0");
            }
        }
        catch (ArithmeticException e)
        {
            j = 18/1;
            System.out.println("That's the dfault output " + e);
        }
        catch (Exception e)
        {
            System.out.println("Somethig went wrong...!" + e);
        }
        System.out.println(j);
        System.out.println("Byee...!");
    }

}
