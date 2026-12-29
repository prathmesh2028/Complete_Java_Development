package ExceptionHandling;

public class TryWithResources {
    public static void main(String[] args) {
        int i = 7 ;
        int j =0 ;
        try {
            j = 18/i;
        }
        catch (Exception e)
        {
            System.out.println("Somethign went wrong...!");
            System.out.println("Byeee/!");
        }
        finally {
            System.out.println("Okay....!");
        }
    }
}
