package ExceptionHandling;

class PrathmeshException extends Exception
{
    public PrathmeshException(String str)
    {
        super(str);
    }
}

public class UserDefinedException {
    public static void main(String[] args) {
        int i = 20;
        int j = 0;
        try
        {
            j = 18/i;
            if(j == 0)
            {
                throw new PrathmeshException("I don't want to print 0");
            }
        }
        catch (ArithmeticException e)
        {
            j = 18/1;
            System.out.println("That's the dfault output " + e);
        }
        catch (PrathmeshException e)
        {
            System.out.println(e.getMessage());
            System.out.println(e);
        }
        catch (Exception e)
        {
            System.out.println("Somethig went wrong...!" + e);
        }
        System.out.println(j);
        System.out.println("Byee...!");
    }
}
