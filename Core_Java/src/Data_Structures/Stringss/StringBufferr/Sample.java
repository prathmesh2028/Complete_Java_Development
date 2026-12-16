package Data_Structures.Stringss.StringBufferr;

public class Sample {
    public static void main(String[] args)
    {
        StringBuffer sb = new StringBuffer("Prathmesh");

        // String buffer gives you a buffer size
        System.out.println(sb.capacity());
        System.out.println(sb.length());
        sb.append(" Reddy");
        System.out.println(sb);
        String str = sb.toString();

        sb.deleteCharAt(0);
        System.out.println(sb);
        sb.insert(0 , " JAWA ");
        System.out.println(sb);

        sb.ensureCapacity(100);
        System.out.println(sb.capacity());
    }
}