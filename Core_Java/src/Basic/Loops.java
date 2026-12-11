package Basic;

public class Loops {
    public static void main(String[] args)
    {
        // loops , reiterate the same thing
        // for , while , do while

//        int i = 1;
//        while(i <= 10)
//        {
//            System.out.println("Hi " + i);
//            int j = 1;
//            while(j <= 3)
//            {
//                System.out.println("Hello");
//                j++;
//            }
//            i++;
//        }
//        System.out.println(i);




        // do While



//        int i = 100;
//        do{
//            System.out.println("hi " + i);
//            i++;
//        }while(i <= 5);




        // for loop


//        for(int i = 1 ; i <= 10 ; i++)
//        {
//            System.out.println("hello");
//        }
//        for(int i = 0 ; i < 10 ; i++) System.out.println("Hello World");

        for(int i = 1 ; i <= 5 ; i++)
        {
            System.out.println("DAY " + i);
            for(int j = 1 ; j <= 9 ; j++)
            {
                System.out.println(" " + (j+8) + " - " + (j + 9));
            }
        }



    }
}
